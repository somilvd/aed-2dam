package ies.puesto.juegos.repository;

import ies.puesto.juegos.entity.JuegoEntityOrm;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface IJuegoJpaSpringRepository extends JpaRepository<JuegoEntityOrm, Long> {
    List<JuegoEntityOrm> findByNombreFila(String nombre);

     @Query("SELECT j FROM JuegoEntityOrm j WHERE LOWER(j.nombreFila) = LOWER(:nombre)")
     List<JuegoEntityOrm> findByNombre(@Param("nombre") String nombre);

    @Query("SELECT j FROM JuegoEntityOrm j WHERE LOWER(j.categoriaFila) = LOWER(:categoria) AND j.duracionFila <= :maxMinutos")
    List<JuegoEntityOrm> findByCategoriaYDuracion(@Param("categoria") String categoria, @Param("maxMinutos") int maxMinutos);

}
