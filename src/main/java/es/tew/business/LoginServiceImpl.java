package es.tew.business;

import es.tew.model.Usuario;
import es.tew.persistence.PersistenceFactory;
import es.tew.persistence.UsuarioDao;

public class LoginServiceImpl implements LoginService {

    @Override
    public Usuario verifyUser(String dni, String password) {
        
        
        UsuarioDao dao = PersistenceFactory.getUsuarioDao();
        
        
        return dao.findByDniAndPassword(dni, password);
    }
}