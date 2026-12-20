package com.example.TrailProject;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(properties = "API_AUTH_ENABLED=true")
@AutoConfigureMockMvc
class ApiSecurityTests {
    @Autowired MockMvc mvc;

    @Test
    void redirectsHomeToPublicSwagger() throws Exception {
        mvc.perform(get("/")).andExpect(status().isFound())
            .andExpect(redirectedUrl("/swagger-ui/index.html"));
        mvc.perform(get("/swagger-ui/index.html")).andExpect(status().isOk());
        mvc.perform(get("/swagger-ui/swagger-ui.css")).andExpect(status().isOk());
    }

    @Test
    void exposesPublicOpenApiWithoutAuthentication() throws Exception {
        mvc.perform(get("/v3/api-docs")).andExpect(status().isOk())
            .andExpect(jsonPath("$.paths['/api/products'].get").exists())
            .andExpect(jsonPath("$.paths['/api/products'].post").exists())
            .andExpect(jsonPath("$.paths['/api/products/{id}'].get").exists())
            .andExpect(jsonPath("$.paths['/api/products/{id}'].put").exists())
            .andExpect(jsonPath("$.paths['/api/products/{id}'].delete").exists())
            .andExpect(jsonPath("$.components.securitySchemes").doesNotExist());
        mvc.perform(get("/api/products")).andExpect(status().isOk());
        mvc.perform(get("/fetch")).andExpect(status().isOk());
    }
}
