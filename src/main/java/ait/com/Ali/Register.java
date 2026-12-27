package ait.com.Ali;

import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.util.HtmlUtils;

@Controller
public class Register {
    private record Account(String name, byte[] salt, byte[] hash) {}
    private final ConcurrentHashMap<String, Account> accounts = new ConcurrentHashMap<>();
    private final SecureRandom random = new SecureRandom();
    private final String template;

    public Register() throws IOException {
        template = new ClassPathResource("account.html").getContentAsString(StandardCharsets.UTF_8);
    }

    @GetMapping(value = "/", produces = "text/html")
    @ResponseBody
    public String page(HttpSession session,
                       jakarta.servlet.http.HttpServletResponse response) {
        response.setHeader("Cache-Control", "no-store");
        String name = (String) session.getAttribute("name");
        boolean signup = "register".equals(session.getAttribute("page"));
        session.removeAttribute("page");
        String action = name != null ? "logout" : signup ? "register" : "login";
        String csrf = (String) session.getAttribute("csrf");
        if (csrf == null) {
            csrf = UUID.randomUUID().toString();
            session.setAttribute("csrf", csrf);
        }
        String message = (String) session.getAttribute("message");
        session.removeAttribute("message");
        return template.replace("@action", action).replace("@csrf", csrf)
            .replace("@message", message == null ? "" : message)
            .replace("@title", name != null ? "Your account" : signup ? "Create account" : "Welcome back")
            .replace("@button", name != null ? "Sign out" : signup ? "Create account" : "Sign in")
            .replace("@extra", signup && name == null ? "" : "disabled hidden")
            .replace("@fields", name == null ? "" : "disabled hidden")
            .replace("@password", signup ? "new-password" : "current-password")
            .replace("@name", name == null ? "" : HtmlUtils.htmlEscape(name));
    }

    @PostMapping(value = "/", params = "mode=register")
    public String register(HttpSession session, @RequestParam String csrf, @RequestParam String name,
                           @RequestParam String email, @RequestParam String password,
                           @RequestParam String confirm) throws GeneralSecurityException {
        check(session, csrf);
        email = email.strip().toLowerCase(Locale.ROOT);
        name = name.strip();
        if (name.isEmpty() || name.length() > 80 || email.length() > 254 ||
                !email.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+") ||
                password.length() < 8 || password.length() > 128 || password.isBlank())
            return redirect(session, "register", "Enter a name, valid email and 8 to 128 character password.");
        if (!password.equals(confirm))
            return redirect(session, "register", "Passwords do not match.");
        byte[] salt = new byte[16];
        random.nextBytes(salt);
        if (accounts.putIfAbsent(email, new Account(name, salt, hash(password, salt))) != null)
            return redirect(session, "register", "Email already registered. Please sign in.");
        return redirect(session, "login", "Account created. Please sign in.");
    }

    @PostMapping(value = "/", params = "mode=login")
    public String login(jakarta.servlet.http.HttpServletRequest request, HttpSession session,
                        @RequestParam String csrf, @RequestParam String email,
                        @RequestParam String password) throws GeneralSecurityException {
        check(session, csrf);
        Account account = accounts.get(email.strip().toLowerCase(Locale.ROOT));
        if (account == null || password.length() > 128 ||
                !MessageDigest.isEqual(account.hash(), hash(password, account.salt())))
            return redirect(session, "login", "Incorrect email or password.");
        request.changeSessionId();
        session.removeAttribute("csrf");
        session.setAttribute("name", account.name());
        return "redirect:/";
    }

    @PostMapping(value = "/", params = "mode=logout")
    public String logout(HttpSession session, @RequestParam String csrf) {
        check(session, csrf);
        session.invalidate();
        return "redirect:/";
    }

    private static void check(HttpSession session, String csrf) {
        if (!csrf.equals(session.getAttribute("csrf")))
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
    }

    private static String redirect(HttpSession session, String page, String message) {
        session.setAttribute("message", message);
        session.setAttribute("page", page);
        return "redirect:/";
    }

    private static byte[] hash(String password, byte[] salt) throws GeneralSecurityException {
        var spec = new PBEKeySpec(password.toCharArray(), salt, 600000, 256);
        return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
    }
}
