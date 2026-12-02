package ies.puesto.juegos.mapper;

import ies.puesto.juegos.model.ResumenCategoria;
import ies.puesto.juegos.model.error.Conflicto;
import ies.puesto.juegos.repository.entity.JuegoEntity;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public final class ResumenCategoriaRowMapper implements RowMapper<ResumenCategoria> {

    @Override
    public ResumenCategoria mapRow(ResultSet rs, int rowNum) {
        try {
            return new ResumenCategoria(rs.getString("categoria"), rs.getLong("total_juegos"));
        } catch (SQLException e) {
            throw new Conflicto("Error en el mapper de ResumenCategoria");
        }
    }
}
