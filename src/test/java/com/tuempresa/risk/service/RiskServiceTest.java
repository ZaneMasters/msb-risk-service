package com.tuempresa.risk.service;

import com.tuempresa.risk.dto.DebtsResponse;
import com.tuempresa.risk.dto.RiskScoreResponse;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

@QuarkusTest
class RiskServiceTest {

    @Inject
    RiskService riskService;

    @Test
    void testCalculateScore() {
        String cedula = "123456789";
        
        long start = System.currentTimeMillis();
        RiskScoreResponse response = riskService.calculateScore(cedula)
                .await().atMost(Duration.ofSeconds(5)); // Timeout for test safety
        long end = System.currentTimeMillis();
        
        assertNotNull(response);
        assertEquals(cedula, response.cedula());
        assertTrue(response.score() >= 0 && response.score() <= 100);
        // La latencia configurada por defecto es 2000ms
        assertTrue((end - start) >= 1900, "La latencia debe ser de al menos ~2000ms");
    }

    @Test
    void testGetDebts() {
        String cedula = "987654321";
        
        long start = System.currentTimeMillis();
        DebtsResponse response = riskService.getDebts(cedula)
                .await().atMost(Duration.ofSeconds(3));
        long end = System.currentTimeMillis();

        assertNotNull(response);
        assertEquals(cedula, response.cedula());
        assertFalse(response.debts().isEmpty(), "La lista de deudas no debe estar vacía");
        assertTrue(response.debts().size() >= 1 && response.debts().size() <= 4);
        assertTrue((end - start) >= 1400, "La latencia debe ser de al menos ~1500ms");
    }
}
