package ies.puesto.talleres.repository;

import ies.puesto.talleres.entity.TallerEntity;
import ies.puesto.talleres.mapper.TallerEntityMapper;
import ies.puesto.talleres.model.DatosTaller;
import ies.puesto.talleres.model.Taller;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository("tallerJpaRepository")
@Transactional(readOnly = true)
public class TallerJpaRepository implements ITallerRepository {

    private final TallerSpringDataRepository entidades;

    public TallerJpaRepository(TallerSpringDataRepository entidades) {
        this.entidades = entidades;
    }

    @Override
    public List<Taller> listar() {
        List<TallerEntity> entities = entidades.findAll(Sort.by(Sort.Direction.ASC, "id"));
        return TallerEntityMapper.toTalleres(entities);
    }

    @Override
    public Optional<Taller> buscarPorId(long id) {
        Optional<TallerEntity> optionalTallerEntity = entidades.findById(id);
        if (optionalTallerEntity.isEmpty()) {
            return Optional.empty();
        }
        TallerEntity entity = optionalTallerEntity.get();
        Taller taller = TallerEntityMapper.toDomain(entity);
        return Optional.of(taller);

    }

    @Override
    @Transactional(readOnly = false)
    public long crear(DatosTaller datos) {
        TallerEntity entity = TallerEntityMapper.toEntity(datos);
        TallerEntity tallerCreado = entidades.save(entity);
        return tallerCreado.getId();
    }

    @Override
    @Transactional
    public Optional<Taller> actualizar(long id, DatosTaller datos) {
        Optional<TallerEntity> optionalTallerEntity = entidades.findById(id);
        if (optionalTallerEntity.isEmpty()) {
            return Optional.empty();
        }
        TallerEntity entity = optionalTallerEntity.get();
        TallerEntityMapper.actualizarEntidad(entity, datos);
        return Optional.of(TallerEntityMapper.toDomain(entity));

    }

    @Override
    @Transactional(readOnly = false)
    public boolean eliminar(long id) {
       int filasEliminadas = entidades.eliminarPorId(id);
       return filasEliminadas > 0;
    }

    @Override
    public List<Taller> buscarPorNombre(String texto) {
        List<TallerEntity> entities = entidades.buscarPorNombreLiteral(texto);
        return TallerEntityMapper.toTalleres(entities);
    }

    @Override
    public List<Taller> buscarPorCategoriaYDuracion(String categoria, int maxMinutos) {
        List<TallerEntity> entities = entidades.buscarPorCategoriaYDuracion(categoria, maxMinutos);
        return TallerEntityMapper.toTalleres(entities);
    }

    @Override
    public Optional<Taller> buscarMasBaratoParaGrupo(int participantes, int maxMinutos) {
        List<TallerEntity> entities = entidades.buscarCandidatosParaGrupo(participantes, maxMinutos, PageRequest.of(0, 1));
        if (entities.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(TallerEntityMapper.toDomain(entities.getFirst()));
    }
}
