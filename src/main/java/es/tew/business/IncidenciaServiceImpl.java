package es.tew.business;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import es.tew.infraestructure.PersistenceFactory;
import es.tew.model.HistorialEstado; 
import es.tew.model.Incidencia;
import es.tew.model.Usuario;
import es.tew.persistence.HistorialEstadoDAO; 
import es.tew.persistence.IncidenciaDAO;
import es.tew.persistence.UsuarioDAO;


public class IncidenciaServiceImpl implements IncidenciaService {

    private IncidenciaDAO incidenciaDAO = PersistenceFactory.getIncidenciaDAO();
    private UsuarioDAO usuarioDAO = PersistenceFactory.getUsuarioDAO();
    private HistorialEstadoDAO historialDAO = PersistenceFactory.getHistorialEstadosDAO(); // Nuevo

    @Override
    public Optional<Incidencia> findById(Long id) { // Firma sin "throws Exception"
        
        if (id == null || id <= 0) {
            System.err.println("ID de incidencia no válido: " + id);
            return Optional.empty(); // Devuelve vacío si la entrada es mala
        }
        
        try {
            Incidencia inc = incidenciaDAO.findById(id);
            
            if (inc != null) {
                hydrateIncidencia(inc); // Llama al helper (que ahora es 'void')
                return Optional.of(inc);
            }
            return Optional.empty();
        } catch (Exception e) {
            System.err.println("Error grave al buscar incidencia por ID " + id + ": " + e.getMessage());
            e.printStackTrace(); // Imprime el error en la consola del servidor
            return Optional.empty(); // Devuelve vacío en caso de fallo
        }
    }

    @Override
    public List<Incidencia> listarIncidenciasPorUsuario(Usuario usuario) throws Exception {
        if (usuario == null || usuario.getDni() == null || usuario.getRol() == null) {
            throw new Exception("Usuario no válido para listar incidencias");
        }

        List<Incidencia> incidenciasPlanas;

        try {
            switch (usuario.getRol()) {
                case "Administrador":
                    incidenciasPlanas = incidenciaDAO.findAll(); 
                    break;
                case "Tecnico":
                    incidenciasPlanas = incidenciaDAO.findByTecnicoDni(usuario.getDni()); 
                    break;
                case "Usuario":
                default:
                    incidenciasPlanas = incidenciaDAO.findBySolicitanteDni(usuario.getDni()); 
                    break;
            }
            
            for (Incidencia inc : incidenciasPlanas) {
                hydrateIncidencia(inc);
            }
            
            return incidenciasPlanas;
        } catch (Exception e) {
            throw new Exception("Error al listar incidencias: " + e.getMessage());
        }
    }

 
    @Override
    public Incidencia crearNuevaIncidencia(Incidencia incidencia, Usuario solicitante) throws Exception {
        
        if (incidencia == null) {
            throw new Exception("La incidencia no puede ser nula");
        }
        if (solicitante == null) {
            throw new Exception("El solicitante no puede ser nulo");
        }
        if (incidencia.getTitulo() == null || incidencia.getTitulo().trim().isEmpty()) {
            throw new Exception("El título no puede estar vacío");
        }
        if (incidencia.getCategoria() == null || incidencia.getCategoria().trim().isEmpty()) {
            throw new Exception("La categoría no puede estar vacía");
        }
        if (incidencia.getDescripcion() == null || incidencia.getDescripcion().trim().isEmpty()) {
            throw new Exception("La descripción no puede estar vacía");
        }

        try {
            incidencia.setFechaCreacion(LocalDateTime.now());
            incidencia.setSolicitante(solicitante);

            Usuario tecnicoAsignado = usuarioDAO.findTecnicoConMenosIncidencias(); 
            if (tecnicoAsignado == null) {
                
                throw new Exception("No hay técnicos disponibles para asignar la incidencia.");
            }
            incidencia.setTecnico(tecnicoAsignado);
            
            Incidencia incidenciaGuardada = incidenciaDAO.saveIncidencia(incidencia);
            
           
            if (incidenciaGuardada == null || incidenciaGuardada.getId() <= 0) {
                 throw new Exception("La incidencia no se pudo guardar correctamente en la base de datos.");
            }
            
            HistorialEstado historial = new HistorialEstado();
            historial.setIncidenciaId(incidenciaGuardada.getId());
            historial.setFecha(incidenciaGuardada.getFechaCreacion()); 
            historial.setEstadoAnterior(null); 
            historial.setEstadoNuevo("Abierta"); 
            
            historialDAO.save(historial); 
            
            incidenciaGuardada.setEstado("Abierta");
            
            return incidenciaGuardada;
        } catch (Exception e) {
             
            throw new Exception("Error al crear la incidencia: " + e.getMessage());
        }
    }
    
    @Override
    public void updateIncidencia(Incidencia incidencia) throws Exception {

        if (incidencia == null) {
            throw new Exception("La incidencia no puede ser nula");
        }
        
        
        if (incidencia.getId() <= 0) {
            throw new Exception("ID de incidencia no válido para actualizar");
        }

        try {
            incidenciaDAO.update(incidencia);
        } catch (Exception e) {
            throw new Exception("Error al actualizar la incidencia: " + e.getMessage());
        }
    }

   
    private void hydrateIncidencia(Incidencia inc) { // Firma sin "throws Exception"
        
        if (inc == null) {
            return;
        }
        
        try {
            if (inc.getSolicitanteDni() != null) {
                Usuario solicitante = usuarioDAO.findByDni(inc.getSolicitanteDni());
                inc.setSolicitante(solicitante);
            }
            
            if (inc.getTecnicoDni() != null) {
                Usuario tecnico = usuarioDAO.findByDni(inc.getTecnicoDni());
                inc.setTecnico(tecnico);
            }
           
            String estadoActual = historialDAO.findLatestEstadoByIncidenciaId(inc.getId());
            inc.setEstado(estadoActual);
            
        } catch (Exception e) {
       
            throw new RuntimeException("Error al cargar datos adicionales para la incidencia " + inc.getId() + ": " + e.getMessage(), e);
        }
    }

    @Override
    public List<Incidencia> findFiltered(String dniEmpleado, String estado) throws Exception {
        List<Incidencia> incidenciasPlanas = incidenciaDAO.findFiltered(dniEmpleado, estado);
        
        for (Incidencia inc : incidenciasPlanas) {
            hydrateIncidencia(inc);
        }
        
        return incidenciasPlanas;
    }

    @Override
    public List<Incidencia> findAll() throws Exception {
        // TODO Auto-generated method stub
        List<Incidencia> incidenciasPlanas = incidenciaDAO.findAll();
        for (Incidencia inc : incidenciasPlanas) {
            hydrateIncidencia(inc); // Importante: Hidratamos el estado y los usuarios
        }
        return incidenciasPlanas;
    }
}