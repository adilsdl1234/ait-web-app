package ait.com;

import ait.com.Ali.Register;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class RegisterTests {
    @Test
    void validatesProfileThenRegistersAndSignsIn() throws Exception {
        var mvc = MockMvcBuilders.standaloneSetup(new Register()).build();
        var session = new MockHttpSession();
        mvc.perform(get("/").session(session)).andExpect(status().isOk());
        String csrf = (String) session.getAttribute("csrf");
        for (String dob : new String[]{"2999-01-01", "2000-01-01"}) {
            mvc.perform(post("/").session(session).param("csrf", csrf).param("mode", "register")
                    .param("firstName", "Ali").param("lastName", "Khan").param("gender", "Male")
                    .param("address", "Delhi").param("phone", "+919876543210").param("dob", dob)
                    .param("email", "ali@example.com").param("password", "test-password")
                    .param("confirm", "test-password"))
                .andExpect(redirectedUrl("/"))
                .andExpect(request().sessionAttribute("page", dob.startsWith("2999") ? "register" : "login"));
        }
        mvc.perform(post("/").session(session).param("csrf", csrf).param("mode", "login")
                .param("email", "ali@example.com").param("password", "test-password"))
            .andExpect(request().sessionAttribute("name", "Ali Khan"));
    }
}
