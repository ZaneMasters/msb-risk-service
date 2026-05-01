package com.tuempresa.risk.service;

import com.tuempresa.risk.dto.DebtDto;
import com.tuempresa.risk.dto.DebtsResponse;
import com.tuempresa.risk.dto.RiskScoreResponse;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@ApplicationScoped
public class RiskService {

    @ConfigProperty(name = "risk.service.latency.score", defaultValue = "2000")
    long scoreLatencyMs;

    @ConfigProperty(name = "risk.service.latency.debts", defaultValue = "1500")
    long debtsLatencyMs;

    private final Random random = new Random();
    private final String[] ENTITIES = {"Banco Nacional", "Tarjeta Crédito Plus", "Préstamos Rápidos SA", "Cooperativa de Ahorro", "Financiera XYZ"};

    /**
     * Calcula un score aleatorio de 0 a 100 simulando latencia.
     */
    public Uni<RiskScoreResponse> calculateScore(String cedula) {
        return Uni.createFrom().item(() -> {
                    int score = random.nextInt(101); // 0 to 100
                    return new RiskScoreResponse(cedula, score);
                })
                .onItem().delayIt().by(Duration.ofMillis(scoreLatencyMs));
    }

    /**
     * Genera una lista aleatoria de deudas simulando latencia.
     */
    public Uni<DebtsResponse> getDebts(String cedula) {
        return Uni.createFrom().item(() -> {
                    int numDebts = random.nextInt(4) + 1; // 1 to 4 deudas
                    List<DebtDto> debts = new ArrayList<>();
                    
                    for (int i = 0; i < numDebts; i++) {
                        String entity = ENTITIES[random.nextInt(ENTITIES.length)];
                        
                        // Monto total entre 500 y 10000
                        double total = 500 + (9500 * random.nextDouble());
                        BigDecimal totalAmount = BigDecimal.valueOf(total).setScale(2, RoundingMode.HALF_UP);
                        
                        // Mensualidad aproximada del 5% al 15% del total
                        double monthlyPct = 0.05 + (0.10 * random.nextDouble());
                        BigDecimal monthlyPayment = totalAmount.multiply(BigDecimal.valueOf(monthlyPct)).setScale(2, RoundingMode.HALF_UP);
                        
                        debts.add(new DebtDto(entity, totalAmount, monthlyPayment));
                    }
                    
                    return new DebtsResponse(cedula, debts);
                })
                .onItem().delayIt().by(Duration.ofMillis(debtsLatencyMs));
    }
}
