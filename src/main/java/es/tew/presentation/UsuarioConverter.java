package es.tew.presentation; // O donde pongas tus conversores

import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import es.tew.model.Usuario;
import es.tew.presentation.BeanDetalle; 

@FacesConverter(value = "usuarioConverter", managed = true)
public class UsuarioConverter implements Converter<Usuario> {

    @Inject
    @Named("BeanDetalle")
    private BeanDetalle beanDetalle;  

    @Override
    public Usuario getAsObject(FacesContext context, UIComponent component, String value) {
        if (value == null || value.isEmpty()) {
            return null;
        }
        for (Usuario u : beanDetalle.getTecnicosDisponibles()) {
            if (u.getDni().equals(value)) {
                return u;
            }
        }
        return null;
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, Usuario value) {
        if (value == null) {
            return "";
        }
        return value.getDni();
    }
}