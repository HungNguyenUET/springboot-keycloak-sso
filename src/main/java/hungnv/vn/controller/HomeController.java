package hungnv.vn.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.security.Principal;
import java.util.Map;

@RestController
public class HomeController {
    @GetMapping("/")
    public String home() {
        return "<a href=\"/private\">Go to private</a>";
    }

    @GetMapping("/private")
    public String privatePage(@AuthenticationPrincipal OidcUser oidcUser) {
        if (oidcUser == null) {
            return "Không authenticated";
        }
        Map<String, Object> claims = oidcUser.getClaims();
        return "Hello, " + oidcUser.getFullName() + "<br/>" +
                "Email: " + oidcUser.getEmail() + "<br/>" +
                "Claims: " + claims.toString() + "<br/>" +
                "<a href=\"/logout\">Logout</a>";
    }

    // API endpoint to be called with bearer token
    @GetMapping("/api/me")
    public Map<String, Object> apiMe(Principal principal) {
        return Map.of("principal", principal.getName());
    }

    @GetMapping("/logout")
    public void logout(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        request.logout(); // Spring logout
        String logoutUrl = "http://localhost:8081/realms/myrealm/protocol/openid-connect/logout?redirect_uri=http://localhost:8080/";
        response.sendRedirect(logoutUrl);
    }
}
