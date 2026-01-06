package org.example.gatewayservice;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.boot.test.mock.mockito.MockBean;

@WebFluxTest
class GatewayServiceApplicationTests {
    @MockBean
    private JwtAuthFilter jwtAuthFilter;

    @Test
    void contextLoads() {
    }

}
