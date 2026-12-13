
package OnlineStudentManagementSystem.controller;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class AuthController {
    @GetMapping("/api/admin/profile")
@ResponseBody
public String adminProfile(Authentication authentication) {
    return authentication.getName();
}
    @GetMapping("/login.html")
    public String login() {
        return "login";
    }
    @GetMapping("/csrf")
@ResponseBody
public CsrfToken csrf(CsrfToken token) {
    return token;
}
}
