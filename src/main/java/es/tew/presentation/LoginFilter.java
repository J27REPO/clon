package es.tew.presentation;
import java.io.IOException;

import jakarta.inject.Inject;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.annotation.WebInitParam;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebFilter(
    // El patrón de URL que queremos proteger
    urlPatterns = { "/admin/*", "/tecnico/*", "/usuario/*" }, 
    initParams = {
        // La página a la que redirigimos si el acceso es denegado
        @WebInitParam(name = "LoginPath", value = "/login.xhtml")
    }
)

public class LoginFilter implements Filter {

    private FilterConfig config = null;

    @Override
    public void init(FilterConfig fConfig) throws ServletException {
        config = fConfig;
    }

@Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        if (!(request instanceof HttpServletRequest)) {
            chain.doFilter(request, response);
            return;
        }

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        String requestURI = httpRequest.getRequestURI();
        
        // Obtener la sesión existente (no crear una nueva si no existe)
        HttpSession session = httpRequest.getSession(false); 
        
        // Obtener la URL de login
        String loginForm = config.getInitParameter("LoginPath");
        String redirectURL = httpRequest.getContextPath() + loginForm;

        // 1. Verificar si hay un usuario logueado en la sesión
        // El usuario está almacenado en el mapa de sesión con la clave "LOGGEDIN_USER"
        Object loggedInUserObject = (session != null) ? session.getAttribute("LOGGEDIN_USER") : null;
        
        if (loggedInUserObject == null) {
            // Usuario no logueado: Redirigir al login
            httpResponse.sendRedirect(redirectURL);
            return;
        }

        // Si hay un usuario logueado, obtenemos su rol
        // Asumo que tu clase Usuario tiene un método getRol()
        String userRol = ((es.tew.model.Usuario) loggedInUserObject).getRol();
        boolean accesoPermitido = false;

        // 2. Lógica de permisos
        
        // Acceso de Administrador (puede entrar a cualquier parte)
        if ("Administrador".equals(userRol)) {
            accesoPermitido = true;
        } 
        // Acceso de Técnico (puede entrar a técnico y usuario)
        else if ("Tecnico".equals(userRol)) {
            if (requestURI.contains("/tecnico/") || requestURI.contains("/usuario/")) {
                accesoPermitido = true;
            }
        } 
        // Acceso de Usuario normal (solo puede entrar a usuario)
        else if ("Usuario".equals(userRol)) {
            if (requestURI.contains("/usuario/")) {
                accesoPermitido = true;
            }
        }

        // 3. Resultado
        if (accesoPermitido) {
            chain.doFilter(request, response); // Dejar pasar
        } else {
            // Acceso denegado (ej: Técnico intenta acceder a /admin/)
            System.out.println("Acceso denegado para el rol: " + userRol + " a " + requestURI);
            httpResponse.sendRedirect(redirectURL);
        }
    }
    @Override
    public void destroy() {
        // No es necesario
    }
}