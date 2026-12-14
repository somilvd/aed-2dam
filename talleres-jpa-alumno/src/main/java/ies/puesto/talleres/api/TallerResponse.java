package ies.puesto.talleres.api;

import jakarta.validation.constraints.AssertTrue;

public record TallerResponse(
        long id,
        String nombre,
        String categoria,
        int precioCentimos,
        int minParticipantes,
        int maxParticipantes,
        int duracionMinutos) {
}
