
package es.tew.persistence;
import java.util.List;
import java.util.Optional;

import es.tew.model.Usuario;

public interface UsuarioDAO {
int saveUsuario(Usuario usuario);
List<Usuario> getAllUsuarios();
Optional<Usuario> getUsuarioLogin(Usuario loginUsuario);
Usuario findTecnicoConMenosIncidencias();
Usuario findByDni(String dni);
}