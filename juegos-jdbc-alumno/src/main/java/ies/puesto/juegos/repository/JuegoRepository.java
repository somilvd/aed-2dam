package ies.puesto.juegos.repository;

import ies.puesto.juegos.model.Juego;
import ies.puesto.juegos.model.NuevoJuego;
import ies.puesto.juegos.model.ResumenCategoria;
import java.util.List;
import java.util.Optional;

public interface JuegoRepository {

    /**
     * Metedo que lista todos los juegos dentro de la base de datos
     * @return Lista con todos los juegos obtenidos
     */
    List<Juego> listar();

    /**
     * Metodo que busca un juego por su identificador
     * @param id identificador del juego a buscar
     * @return Optional con el juego obtenido o vacio si no
     */
    Optional<Juego> buscarPorId(long id);

    /**
     * Metodo que crea un juego
     * @param juego juego a crear
     * @return juego creado
     */
    Juego crear(NuevoJuego juego);

    /**
     * Metodo que actualiza un juego existente
     * @param juego juego a actualizar
     * @return true si se actualizo y false si no
     */
    boolean actualizar(Juego juego);

    /**
     * Metodo que elimina un juego por su identificador
     * @param id identificador del juego a eliminar
     * @return true si se ha eliminado / false si no
     */
    boolean eliminar(long id);

    /**
     * Metodo que busca un juego por su nombre
     * @param texto nombre del juego
     * @return Lista con los juegos obtenidos
     */
    List<Juego> buscarPorNombre(String texto);

    /**
     * Metodo que busca juegos por precio y duracion
     * @param desde precio
     * @param hasta
     * @param maxMinutos duracion maxima del juego
     * @return
     */
    List<Juego> buscarPorPrecioYDuracion(int desde, int hasta, int maxMinutos);

    /**
     *
     * @param jugadores
     * @return
     */
    List<Juego> buscarParaGrupo(int jugadores);

    /**
     *
     * @param categoria
     * @return
     */
    Optional<Juego> buscarMasCortoDeCategoria(String categoria);

    /**
     * Metodo que busca juegos por categorias con un minimo de juegos
     * @param minimo minimo de juego
     * @return Lista con los juegos obtenidos
     */
    List<ResumenCategoria> buscarCategoriasConMinimoDeJuegos(int minimo);
}
