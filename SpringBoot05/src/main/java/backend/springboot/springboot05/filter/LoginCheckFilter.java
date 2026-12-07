package backend.springboot.springboot05.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.net.http.HttpResponse;

@Component
public class LoginCheckFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;
        HttpSession session = req.getSession(false);

        String uri = req.getRequestURI();
        boolean isSessionNull = session == null || session.getAttribute("member") == null;
        boolean isLoingPage = uri.startsWith("/member/login") || uri.startsWith("/member/register");
        boolean isStaticResource = uri.startsWith("/css") || uri.startsWith("/js") || uri.startsWith("images");

        if (isSessionNull && !isLoingPage && !isStaticResource) {
            res.sendRedirect("member/login");
            return;
        }


        // filter chain : request -> filter + filter + ... -> dispatcher servlet [...] -> response
        chain.doFilter(request, response);
    }
}
