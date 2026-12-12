package ies.puesto.juegos.repository;

import ies.puesto.juegos.mapper.JuegoEntityMapper;
import ies.puesto.juegos.mapper.JuegoRowMapper;
import ies.puesto.juegos.mapper.ResumenCategoriaRowMapper;
import ies.puesto.juegos.model.Juego;
import ies.puesto.juegos.model.NuevoJuego;
import ies.puesto.juegos.model.ResumenCategoria;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
@Qualifier("juegoRepositoryJdbc")
public class JuegoJdbcRepository implements IJuegoRepository {

    private final JdbcTemplate jdbc;

    public JuegoJdbcRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public List<Juego> listar() {
        String sql = "SELECT id, nombre, categoria, precio_centimos, min_jugadores, max_jugadores, duracion_minutos FROM juegos ORDER BY id ASC";
        return jdbc.query(sql, new JuegoRowMapper()).stream().map(JuegoEntityMapper::toDomain).toList();
    }

    @Override
    public Optional<Juego> buscarPorId(long id) {
        String sql = "SELECT id, nombre, categoria, precio_centimos, min_jugadores, max_jugadores, duracion_minutos FROM juegos WHERE id = ?";
        return jdbc.query(sql, new JuegoRowMapper(), id).stream().map(JuegoEntityMapper::toDomain).findFirst();
    }

    @Override
    public Juego crear(NuevoJuego juego) {
        String sql = "INSERT INTO juegos (nombre, categoria, precio_centimos, min_jugadores, max_jugadores, duracion_minutos) VALUES (?,?,?,?,?,?) RETURNING id";

        Long id = jdbc.queryForObject(sql, Long.class,
                juego.titulo(),
                juego.genero(),
                juego.costeEnCentimos(),
                juego.jugadoresMinimos(),
                juego.jugadoresMaximos(),
                juego.minutosDePartida());

        if (id == null) {
            throw new IllegalArgumentException("No se ha generado el identificador del juego");
        }

        return new Juego(id,
                juego.titulo(),
                juego.genero(),
                juego.costeEnCentimos(),
                juego.jugadoresMinimos(),
                juego.jugadoresMaximos(),
                juego.minutosDePartida());
    }

    @Override
    public boolean actualizar(Juego juego) {
        String sql = "UPDATE juegos SET nombre = ?, categoria = ?, precio_centimos = ?, min_jugadores = ?, max_jugadores = ?, duracion_minutos = ? WHERE id = ?";

        int filas = jdbc.update(sql,
                juego.getTitulo(),
                juego.getGenero(),
                juego.getCosteEnCentimos(),
                juego.getJugadoresMinimos(),
                juego.getJugadoresMaximos(),
                juego.getMinutosDePartida());

        return filas == 1;

    }

    @Override
    public boolean eliminar(long id) {
        String sql = "DELETE FROM juegos WHERE id = ?";
        return jdbc.update(sql, id) == 1;
    }

    @Override
    public List<Juego> buscarPorNombre(String texto) {
        String sql = "SELECT id, nombre, categoria, precio_centimos, min_jugadores, max_jugadores, duracion_minutos FROM juegos "
                + "WHERE nombre LIKE ? ORDER BY nombre, id ASC";
        return jdbc.query(sql, new JuegoRowMapper(), "%" + texto + "%").stream().map(JuegoEntityMapper::toDomain).toList();
    }

    @Override
    public List<Juego> buscarPorPrecioYDuracion(int desde, int hasta, int maxMinutos) {
        String sql = "SELECT id, nombre, categoria, precio_centimos, min_jugadores, max_jugadores, duracion_minutos FROM juegos "
                + "WHERE precio_centimos BETWEEN ? AND ? AND duracion_minutos <= ? ORDER BY precio_centimos, id ASC";
        return jdbc.query(sql, new JuegoRowMapper(), desde, hasta, maxMinutos).stream().map(JuegoEntityMapper::toDomain).toList();
    }

    @Override
    public List<Juego> buscarParaGrupo(int jugadores) {
        String sql = "SELECT id, nombre, categoria, precio_centimos, min_jugadores, max_jugadores, duracion_minutos FROM juegos "
                + "WHERE min_jugadores <= ? AND max_jugadores >= ? ORDER BY duracion_minutos, id ASC";
        return jdbc.query(sql, new JuegoRowMapper(), jugadores, jugadores).stream().map(JuegoEntityMapper::toDomain).toList();
    }

    @Override
    public Optional<Juego> buscarMasCortoDeCategoria(String categoria) {
        String sql = "SELECT id, nombre, categoria, precio_centimos, min_jugadores, max_jugadores, duracion_minutos FROM juegos "
                + "WHERE categoria = ? ORDER BY duracion_minutos, id ASC LIMIT 1";
        return jdbc.query(sql, new JuegoRowMapper(), categoria).stream().map(JuegoEntityMapper::toDomain).findFirst();
    }

    @Override
    public List<ResumenCategoria> buscarCategoriasConMinimoDeJuegos(int minimo) {
        String sql = "SELECT categoria, COUNT(*) AS total_juegos FROM juegos "
                + "GROUP BY categoria HAVING COUNT(*) >= ? ORDER BY total_juegos DESC, categoria ASC";

        return jdbc.query(sql, new ResumenCategoriaRowMapper(), minimo);
    }
}
