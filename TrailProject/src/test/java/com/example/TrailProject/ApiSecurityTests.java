package com.example.TrailProject;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = {
    "API_AUTH_ENABLED=true",
    "API_USERNAME=demo",
    "API_PASSWORD=test-only-password"
})
@AutoConfigureMockMvc
class ApiSecurityTests {
    @Autowired MockMvc mvc;

    @Test
    void protectsProductsButKeepsSwaggerAvailable() throws Exception {
        mvc.perform(get("/api/products")).andExpect(status().isUnauthorized());
        String credentials = Base64.getEncoder().encodeToString(
            "demo:test-only-password".getBytes(StandardCharsets.UTF_8));
        mvc.perform(get("/api/products").header("Authorization", "Basic " + credentials))
            .andExpect(status().isOk());
        mvc.perform(get("/swagger-ui/index.html")).andExpect(status().isOk());
    }
}
