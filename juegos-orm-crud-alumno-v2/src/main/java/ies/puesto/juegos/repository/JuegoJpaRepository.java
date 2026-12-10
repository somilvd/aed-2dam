package ies.puesto.juegos.repository;

import ies.puesto.juegos.entity.JuegoEntityOrm;
import ies.puesto.juegos.mapper.JuegoEntityOrmMapper;
import ies.puesto.juegos.model.DatosJuego;
import ies.puesto.juegos.model.Juego;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository("juegoJpaRepository")
@Transactional(readOnly = true)
public class JuegoJpaRepository implements IJuegoRepository {

    private final IJuegoJpaSpringRepository jpa;

    public JuegoJpaRepository(IJuegoJpaSpringRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public List<Juego> listar() {
        List<JuegoEntityOrm> listEntities = jpa.findAll();
        List<Juego> listjuegos = new ArrayList<>();
        for (JuegoEntityOrm entity : listEntities) {
            Juego juego = JuegoEntityOrmMapper.toDomain(entity);
            listjuegos.add(juego);
        }
        return listjuegos;
    }

    @Override
    public Optional<Juego> buscarPorId(long id) {
        Optional<JuegoEntityOrm> entity = jpa.findById(id);
        if (entity.isEmpty()) {
            return Optional.empty();
        }
        JuegoEntityOrm entityOrm = entity.get();
        Juego juego = JuegoEntityOrmMapper.toDomain(entityOrm);
        return Optional.of(juego);
    }
    @Override
    public long crear(DatosJuego datos) {
        JuegoEntityOrm juegoEntityOrm = JuegoEntityOrmMapper.toEntity(datos);
        JuegoEntityOrm juegoCreado = jpa.save(juegoEntityOrm);
        return juegoCreado.getIdFila();
    }

    @Override
    public Optional<Juego> actualizar(long id, DatosJuego datos) {
        JuegoEntityOrm juegoEntityOrm = JuegoEntityOrmMapper.toEntity(datos);
        juegoEntityOrm.setIdFila(id);
        if (buscarPorId(id).isEmpty()) {
            return Optional.empty();
        }
        JuegoEntityOrm juegoActualizado = jpa.save(juegoEntityOrm);
        Juego juego = JuegoEntityOrmMapper.toDomain(juegoActualizado);
        return Optional.of(juego);
    }

    @Override
    public boolean eliminar(long id) {
        Optional<Juego> juegoOptional = buscarPorId(id);
        if (juegoOptional.isEmpty()) {
            return false;
        }
        jpa.deleteById(id);
        return true;

    }

    @Override
    public List<Juego> buscarPorNombre(String texto) {
        List<JuegoEntityOrm> listJuegoEntityOrm = jpa.findByNombre(texto);
        return JuegoEntityOrmMapper.toJuegos(listJuegoEntityOrm);
    }

    @Override
    public List<Juego> buscarPorCategoriaYDuracion(String categoria, int maxMinutos) {
        return JuegoEntityOrmMapper.toJuegos(jpa.findByCategoriaYDuracion(categoria, maxMinutos));
    }

    @Override
    public Optional<Juego> buscarMasBaratoParaGrupo(int jugadores, int maxMinutos) {
        return Optional.empty();
    }
}
