package com.tuempresa.risk.resource;

import com.tuempresa.risk.dto.DebtsResponse;
import com.tuempresa.risk.dto.RiskScoreResponse;
import com.tuempresa.risk.service.RiskService;
import io.smallrye.mutiny.Uni;
import jakarta.inject.Inject;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponses;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

@Path("/api/v1/risks")
@Produces(MediaType.APPLICATION_JSON)
@Tag(name = "Risk Analysis", description = "Endpoints para el análisis de riesgo (Mock)")
public class RiskResource {

    @Inject
    RiskService riskService;

    @GET
    @Path("/{cedula}/score")
    @Operation(summary = "Obtener score de riesgo", description = "Devuelve un score aleatorio entre 0 y 100 para la cédula dada.")
    @APIResponses(value = {
            @APIResponse(responseCode = "200", description = "Score obtenido correctamente",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = RiskScoreResponse.class))),
            @APIResponse(responseCode = "400", description = "Cédula inválida")
    })
    public Uni<RiskScoreResponse> getScore(
            @PathParam("cedula") 
            @NotBlank(message = "La cédula no puede estar vacía") 
            @Pattern(regexp = "^[0-9]+$", message = "La cédula debe contener solo números") 
            String cedula) {
        return riskService.calculateScore(cedula);
    }

    @GET
    @Path("/{cedula}/debts")
    @Operation(summary = "Obtener lista de deudas", description = "Devuelve una lista aleatoria de deudas y su mensualidad para la cédula dada.")
    @APIResponses(value = {
            @APIResponse(responseCode = "200", description = "Deudas obtenidas correctamente",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DebtsResponse.class))),
            @APIResponse(responseCode = "400", description = "Cédula inválida")
    })
    public Uni<DebtsResponse> getDebts(
            @PathParam("cedula") 
            @NotBlank(message = "La cédula no puede estar vacía") 
            @Pattern(regexp = "^[0-9]+$", message = "La cédula debe contener solo números") 
            String cedula) {
        return riskService.getDebts(cedula);
    }
}
