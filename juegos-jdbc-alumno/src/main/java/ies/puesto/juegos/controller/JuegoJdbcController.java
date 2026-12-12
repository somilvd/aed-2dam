package ies.puesto.juegos.controller;

import ies.puesto.juegos.controller.api.JuegoRequest;
import ies.puesto.juegos.controller.api.JuegoResponse;
import ies.puesto.juegos.controller.api.ResumenCategoriaResponse;
import ies.puesto.juegos.mapper.JuegoApiMapper;
import ies.puesto.juegos.model.DatosJuego;
import ies.puesto.juegos.model.Juego;
import ies.puesto.juegos.model.ResumenCategoria;
import ies.puesto.juegos.service.IJuegoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/juego")
@Tag(name = "Juego JDBC", description = "Operaciones crud de juego en jdbc")
public class JuegoJdbcController {

    private final IJuegoService service;

    public JuegoJdbcController(@Qualifier("juegoServiceJdbc") IJuegoService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Obtener todos los juegos dentro de la base de datos")
    @ApiResponses(@ApiResponse(responseCode = "200", description = "Se obtiene el listado de juegos"))
    public List<JuegoResponse> listar() {
        List<Juego> juegos = service.listar();
        return JuegoApiMapper.toJuegoResponse(juegos);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener el juego a traves de su identificador")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Juego encontrado"),
            @ApiResponse(responseCode = "404", description = "Juego no encontrado")
    })
    public ResponseEntity<?> buscarPorId(@PathVariable long id) {
        return ResponseEntity.ofNullable(service.buscarPorId(id));
    }

    @PostMapping
    @Operation(summary = "Crear juego", description = "Crea un juego inexistente")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Juego creado"),
            @ApiResponse(responseCode = "400", description = "El juego ya existe")
    })
    public ResponseEntity<JuegoResponse> crear(@Valid @RequestBody JuegoRequest request) {
        DatosJuego datosJuego = JuegoApiMapper.toDomain(request);
        Juego juego = service.crear(datosJuego);
        return ResponseEntity.ok(JuegoApiMapper.toApi(juego));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar juego", description = "Actualiza un juego existente")
    @ApiResponse(responseCode = "200", description = "Juego actualizado")
    @ApiResponse(responseCode = "404", description = "Juego inexistente")
    public ResponseEntity<?> actualizar(@PathVariable long id, @Valid @RequestBody JuegoRequest request) {
        return ResponseEntity.ofNullable(service.actualizar(id, JuegoApiMapper.toDomain(request)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar juego", description = "Elimina un juego por su identificador")
    @ApiResponse(responseCode = "204", description = "Juego eliminado")
    @ApiResponse(responseCode = "404", description = "Juego inexistente")
    public ResponseEntity<?> eliminar(@PathVariable long id) {
        if (service.eliminar(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/busquedas/por-nombre")
    @Operation(summary = "Buscar juegos por nombre", description = "Busca juegos cuyo nombre contenga el texto indicado")
    @ApiResponse(responseCode = "200", description = "Listado de juegos encontrados")
    public List<JuegoResponse> buscarPorNombre(String texto) {
        List<Juego> juegos = service.buscarPorNombre(texto);
        return JuegoApiMapper.toJuegoResponse(juegos);
    }

    @GetMapping("/busquedas/por-precio-y-duracion")
    @Operation(summary = "Buscar juegos por precio y duración", description = "Busca juegos dentro de un rango de precios y con una duración máxima")
    @ApiResponse(responseCode = "200", description = "Listado de juegos que cumplen los filtros")
    public List<JuegoResponse> buscarPorPrecioYDuracion(int desde,int hasta,int maxMinutos) {
        List<Juego> juegos = service.buscarPorPrecioYDuracion(desde, hasta, maxMinutos);
        return JuegoApiMapper.toJuegoResponse(juegos);
    }

    @GetMapping("/busquedas/por-grupo")
    @Operation(summary = "Buscar juegos para un grupo", description = "Busca juegos compatibles con el número de jugadores indicado")
    @ApiResponse(responseCode = "200", description = "Listado de juegos compatibles con el grupo")
    public List<JuegoResponse> buscarParaGrupo(int jugadores) {
        List<Juego> juegos = service.buscarParaGrupo(jugadores);
        return JuegoApiMapper.toJuegoResponse(juegos);
    }


    @GetMapping("/busquedas/mas-corto")
    @Operation(summary = "Buscar el juego más corto de una categoría", description = "Obtiene el juego de menor duración de la categoría indicada")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Juego encontrado"),
            @ApiResponse(responseCode = "404", description = "No hay juegos en esa categoría")
    })
    public ResponseEntity<?> buscarMasCortoDeCategoria(String categoria) {
        Optional<Juego> juego = service.buscarMasCortoDeCategoria(categoria);
        return ResponseEntity.of(juego.map(JuegoApiMapper::toApi));

    }

    @GetMapping("/busquedas/resumen-categorias")
    @Operation(summary = "Obtener resumen de categorías", description = "Obtiene las categorías que tienen como mínimo el número de juegos indicado")
    @ApiResponse(responseCode = "200", description = "Resumen de categorías obtenido")
    public List<ResumenCategoriaResponse> buscarCategoriasConMinimoDeJuegos(int minimo) {
        List<ResumenCategoria> resumenCategorias = service.buscarCategoriasConMinimoDeJuegos(minimo);
        return JuegoApiMapper.toResumenCategoria(resumenCategorias);
    }
}
