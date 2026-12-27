package ait.com.Ali;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class home {
    @GetMapping("/home")
    public String showHome() {
        return "Hello Home Page";
    }
}
