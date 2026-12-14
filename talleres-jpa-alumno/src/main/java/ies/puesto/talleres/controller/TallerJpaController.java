package ies.puesto.talleres.controller;

import ies.puesto.talleres.api.TallerRequest;
import ies.puesto.talleres.api.TallerResponse;
import ies.puesto.talleres.entity.TallerEntity;
import ies.puesto.talleres.mapper.TallerApiMapper;
import ies.puesto.talleres.model.Taller;
import ies.puesto.talleres.service.ITallerService;
import org.springframework.beans.factory.annotation.Qualifier;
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
    public List<TallerResponse> listar() {
        List<Taller> talleres = service.listar();
        return TallerApiMapper.toTalleresResponse(talleres);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TallerResponse> buscarPorId(@PathVariable("id") long id) {
        Optional<Taller> optionalTaller = service.buscarPorId(id);
        if (optionalTaller.isEmpty()) {
            return ResponseEntity.of(Optional.empty());
        }
        Taller taller = optionalTaller.get();
        return ResponseEntity.ok(TallerApiMapper.toApi(taller));
    }

    @PostMapping
    public ResponseEntity<TallerResponse> crear(@RequestBody TallerRequest request) {
        Taller taller = service.crear(TallerApiMapper.toDomain(request));
        return ResponseEntity.ok(TallerApiMapper.toApi(taller));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TallerResponse> actualizar(@PathVariable("id") long id, @RequestBody TallerRequest request) {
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
    public List<TallerResponse> buscarPorNombre(@RequestParam("texto") String texto) {
        List<Taller> talleres = service.buscarPorNombre(texto);
        return TallerApiMapper.toTalleresResponse(talleres);
    }

    @GetMapping("/busquedas/categoria-y-duracion")
    public List<TallerResponse> buscarPorCategoriaYDuracion(
            @RequestParam("categoria") String categoria,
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
