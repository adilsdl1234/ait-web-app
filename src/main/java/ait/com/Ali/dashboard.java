package ait.com.Ali;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class dashboard {
    @GetMapping("/dashboard")
    public String showDashboard() {
        return "Hello Dashboard";
    }
}
