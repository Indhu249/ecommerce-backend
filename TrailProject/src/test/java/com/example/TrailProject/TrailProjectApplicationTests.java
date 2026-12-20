package com.example.TrailProject;

import com.example.TrailProject.Repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class TrailProjectApplicationTests {
    @Autowired MockMvc mvc;
    @Autowired ProductRepository repository;

    @BeforeEach
    void clean() { repository.deleteAll(); }

    @Test
    void productLifecycle() throws Exception {
        String response = mvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"Keyboard\",\"quantity\":5,\"price\":49.99}"))
            .andExpect(status().isCreated()).andExpect(jsonPath("$.name").value("Keyboard"))
            .andReturn().getResponse().getContentAsString();
        long id = com.jayway.jsonpath.JsonPath.read(response, "$.id") instanceof Number n ? n.longValue() : 0;
        mvc.perform(get("/api/products/{id}", id)).andExpect(status().isOk());
        mvc.perform(get("/api/products")).andExpect(status().isOk()).andExpect(jsonPath("$.length()").value(1));
        mvc.perform(put("/api/products/{id}", id).contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"Mouse\",\"quantity\":2,\"price\":19.50}"))
            .andExpect(status().isOk()).andExpect(jsonPath("$.name").value("Mouse"));
        mvc.perform(delete("/api/products/{id}", id)).andExpect(status().isNoContent());
        mvc.perform(get("/api/products/{id}", id)).andExpect(status().isNotFound());
    }

    @Test
    void rejectsInvalidInput() throws Exception {
        mvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\" \",\"quantity\":-1,\"price\":-2}"))
            .andExpect(status().isBadRequest());
        mvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"Item\"}"))
            .andExpect(status().isBadRequest());
    }

    @Test
    void missingProductsReturnNotFound() throws Exception {
        mvc.perform(put("/api/products/999999").contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"Item\",\"quantity\":1,\"price\":1}"))
            .andExpect(status().isNotFound());
        mvc.perform(delete("/api/products/999999")).andExpect(status().isNotFound());
    }

    @Test
    void exposesOpenApiAndSwagger() throws Exception {
        mvc.perform(get("/v3/api-docs")).andExpect(status().isOk())
            .andExpect(jsonPath("$.paths['/api/products']").exists());
        mvc.perform(get("/swagger-ui/index.html")).andExpect(status().isOk());
    }}
