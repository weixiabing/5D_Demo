package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class DemoApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void helloShouldRequireAuthentication() throws Exception {
        mockMvc.perform(get("/hello"))
            .andExpect(status().isUnauthorized());
    }

    @Test
    void helloShouldReturnHelloWorldWithHttpBasic() throws Exception {
        mockMvc.perform(get("/hello")
                .with(SecurityMockMvcRequestPostProcessors.httpBasic("123456", "123456")))
            .andExpect(status().isOk())
            .andExpect(content().string("Hello World"));
    }

    @Test
    void loginApiShouldAuthenticateAndAllowSessionAccessToHello() throws Exception {
        MockHttpSession session = (MockHttpSession) mockMvc.perform(post("/api/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"username\":\"123456\",\"password\":\"123456\"}"))
            .andExpect(status().isOk())
            .andReturn()
            .getRequest()
            .getSession(false);

        mockMvc.perform(get("/hello").session(session))
            .andExpect(status().isOk())
            .andExpect(content().string("Hello World"));
    }

}
