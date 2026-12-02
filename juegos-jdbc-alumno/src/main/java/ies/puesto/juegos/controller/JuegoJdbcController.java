package ies.puesto.juegos.controller;

import ies.puesto.juegos.controller.api.JuegoRequest;
import ies.puesto.juegos.controller.api.JuegoResponse;
import ies.puesto.juegos.controller.api.ResumenCategoriaResponse;
import ies.puesto.juegos.mapper.JuegoApiMapper;
import ies.puesto.juegos.model.Juego;
import ies.puesto.juegos.service.IJuegoService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/juego")
@Tag(name = "Juego JDBC", description = "Operaciones crud de juego en jdbc")
public class JuegoJdbcController {

    private final IJuegoService service;

    public JuegoJdbcController(@Qualifier("juegoServiceJdbc") IJuegoService service) {
        this.service = service;
    }

    @GetMapping
    public List<JuegoResponse> listar() {
        List<Juego> juegos = service.listar();
        return JuegoApiMapper.toJuegoResponse(juegos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable long id) {
        return ResponseEntity.ofNullable(service.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<JuegoResponse> crear(@Valid @RequestBody JuegoRequest request) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable long id, @Valid @RequestBody JuegoRequest request) {
        return ResponseEntity.ofNullable(service.actualizar(id, JuegoApiMapper.toDomain(request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(long id) {
        if (service.eliminar(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/busquedas/por-nombre")
    public List<JuegoResponse> buscarPorNombre(String texto) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @GetMapping("/busquedas/por-precio-y-duracion")
    public List<JuegoResponse> buscarPorPrecioYDuracion(int desde,int hasta,int maxMinutos) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @GetMapping("/busquedas/por-grupo")
    public List<JuegoResponse> buscarParaGrupo(int jugadores) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }


    @GetMapping("/busquedas/mas-corto")
    public ResponseEntity<?> buscarMasCortoDeCategoria(String categoria) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @GetMapping("/busquedas/resumen-categorias")
    public List<ResumenCategoriaResponse> buscarCategoriasConMinimoDeJuegos(int minimo) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }
}
