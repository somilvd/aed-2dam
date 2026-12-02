package ies.puesto.juegos.service;

import ies.puesto.juegos.model.DatosJuego;
import ies.puesto.juegos.model.Juego;
import ies.puesto.juegos.model.ResumenCategoria;

import java.util.List;
import java.util.Optional;

public interface IJuegoService {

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
     * @param datos datos del juego
     * @return juego creado
     */
    Juego crear(DatosJuego datos);

    /**
     * Metodo que actualiza un juego existente por su identificador
     * @param id identificador del juego a actualizar
     * @param datos datos del juego a actualizar
     * @return Optional de juego si actualizo y vacio si no
     */
    Optional<Juego> actualizar(long id, DatosJuego datos);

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
     * @param desde precio desde
     * @param hasta precio hasta
     * @param maxMinutos duracion maxima del juego
     * @return Lista de juegos obtenidos
     */
    List<Juego> buscarPorPrecioYDuracion(int desde, int hasta, int maxMinutos);

    /**
     * Metodo que busca un juego para un grupo de jugadores
     * @param jugadores numero de jugadores
     * @return Lista de juegos obtenidos
     */
    List<Juego> buscarParaGrupo(int jugadores);

    /**
     * Metodo que busca el juego mas corto por categoria
     * @param categoria categoria del juego
     * @return Optional de juego si encontro uno y vacio si no
     */
    Optional<Juego> buscarMasCortoDeCategoria(String categoria);


    List<ResumenCategoria> buscarCategoriasConMinimoDeJuegos(int minimo);
}
