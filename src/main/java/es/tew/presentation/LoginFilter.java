package es.tew.presentation;
import java.io.IOException;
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
    urlPatterns = { "/restricted/*" }, 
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
        HttpSession session = httpRequest.getSession(false); // No crear sesión si no existe

       
        if (session != null && session.getAttribute("LOGGEDIN_USER") != null) {
            // El usuario está logueado, dejamos que continúe a la página /restricted/
            chain.doFilter(request, response);
        } else {
            // El usuario no está logueado. Redirigimos al login.
            String loginForm = config.getInitParameter("LoginPath");
            httpResponse.sendRedirect(httpRequest.getContextPath() + loginForm);
        }
    }

    @Override
    public void destroy() {
        // No es necesario
    }
}