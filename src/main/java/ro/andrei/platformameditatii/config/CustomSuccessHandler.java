package ro.andrei.platformameditatii.config;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Set;

// handles where the user goes after a successful login
@Component
public class CustomSuccessHandler implements AuthenticationSuccessHandler {

    // checks user roles and sends them to the right page
    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication) throws IOException, ServletException {

        // gets a list of all roles for the current user
        Set<String> roles = AuthorityUtils.authorityListToSet(authentication.getAuthorities());

        // sends administrators to the dashboard and students to the home page
        if (roles.contains("ROLE_ADMIN")) {
            response.sendRedirect("/dashboard");
        } else {
            response.sendRedirect("/");
        }
    }
}