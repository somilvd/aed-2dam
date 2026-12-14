package ies.puesto.talleres.controller;

import ies.puesto.talleres.api.TallerRequest;
import ies.puesto.talleres.api.TallerResponse;
import ies.puesto.talleres.entity.TallerEntity;
import ies.puesto.talleres.mapper.TallerApiMapper;
import ies.puesto.talleres.model.Taller;
import ies.puesto.talleres.service.ITallerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/talleres")
public class TallerJpaController {


    private final ITallerService service;

    public TallerJpaController(@Qualifier("tallerJpaService") ITallerService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Obtener todos los talleres dentro de la base de datos")
    @ApiResponse(responseCode = "200", description = "Se obtiene el listado de talleres")
    public List<TallerResponse> listar() {
        List<Taller> talleres = service.listar();
        return TallerApiMapper.toTalleresResponse(talleres);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener el taller a traves de su identificador")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Taller encontrado"),
            @ApiResponse(responseCode = "404", description = "Taller no encontrado"),
            @ApiResponse(responseCode = "400", description = "Identificador invalido")
    })
    public ResponseEntity<TallerResponse> buscarPorId(@PathVariable("id") long id) {
        if (id <= 0) {
            return ResponseEntity.badRequest().build();
        }
        Optional<Taller> optionalTaller = service.buscarPorId(id);
        if (optionalTaller.isEmpty()) {
            return ResponseEntity.of(Optional.empty());
        }
        Taller taller = optionalTaller.get();
        return ResponseEntity.ok(TallerApiMapper.toApi(taller));
    }

    @PostMapping
    @Operation(summary = "Crear taller", description = "Crea un taller inexistente")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Taller creado"),
            @ApiResponse(responseCode = "400", description = "Datos del taller inválidos")
    })
    public ResponseEntity<TallerResponse> crear(@Valid @RequestBody TallerRequest request) {
        Taller taller = service.crear(TallerApiMapper.toDomain(request));
        return ResponseEntity.status(HttpStatus.CREATED).body(TallerApiMapper.toApi(taller));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar juego", description = "Actualiza un juego existente")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Taller actualizado"),
            @ApiResponse(responseCode = "404", description = "Taller inexistente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    public ResponseEntity<TallerResponse> actualizar(@PathVariable("id") long id, @Valid @RequestBody TallerRequest request) {
        if (id <= 0) {
            return ResponseEntity.badRequest().build();
        }
        Optional<Taller> optionalTaller = service.actualizar(id, TallerApiMapper.toDomain(request));
        if (optionalTaller.isEmpty()) {
            return ResponseEntity.of(Optional.empty());
        }
        Taller taller = optionalTaller.get();
        return ResponseEntity.ok(TallerApiMapper.toApi(taller));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<TallerResponse> eliminar(@PathVariable("id") long id) {
        if (service.eliminar(id)) {
            return ResponseEntity.noContent().build();
        }
         return ResponseEntity.notFound().build();
    }

    @GetMapping("/busquedas/nombre")
    public List<TallerResponse> buscarPorNombre(@Valid @RequestParam("texto") String texto) {
        List<Taller> talleres = service.buscarPorNombre(texto);
        return TallerApiMapper.toTalleresResponse(talleres);
    }

    @GetMapping("/busquedas/categoria-y-duracion")
    public List<TallerResponse> buscarPorCategoriaYDuracion(
            @Valid @RequestParam("categoria") String categoria,
            @RequestParam("maxMinutos") int maxMinutos) {
        List<Taller> talleres = service.buscarPorCategoriaYDuracion(categoria, maxMinutos);
        return TallerApiMapper.toTalleresResponse(talleres);
    }

    @GetMapping("/busquedas/mas-barato-para-grupo")
    public ResponseEntity<TallerResponse> buscarMasBaratoParaGrupo(
            @RequestParam("participantes") int participantes,
            @RequestParam("maxMinutos") int maxMinutos) {
        Optional<Taller> tallerOptional = service.buscarMasBaratoParaGrupo(participantes, maxMinutos);
        if (tallerOptional.isEmpty()) {
            return ResponseEntity.of(Optional.empty());
        }
        Taller taller = tallerOptional.get();
        return ResponseEntity.ok(TallerApiMapper.toApi(taller));
    }
}
