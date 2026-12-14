package ies.puesto.talleres.repository;

import ies.puesto.talleres.model.DatosTaller;
import ies.puesto.talleres.model.Taller;

import java.util.List;
import java.util.Optional;

/**
 * Documenta las operaciones de la interfaz que se pueden realizar sobre los talleres.
 * ITallerRepository
 */
public interface ITallerRepository {
    /**
     * Metodo que lista todos los talleres dentro de la base de datos
     * @return Lista con todos los talleres obtenidos
     */
    List<Taller> listar();

    /**
     * Metodo que busca un taller por su identificador
     * @param id identificador del taller a buscar
     * @return Optional con el taller obtenido o vacio si no
     */
    Optional<Taller> buscarPorId(long id);

    /**
     * Metodo que crea un taller
     * @param datos datos del taller a crear
     * @return identificador del taller creado
     */
    long crear(DatosTaller datos);

    /**
     * Metodo que actualiza un taller existente
     * @param id identificador del taller a actualizar
     * @param datos datos del taller a actualizar
     * @return Optional con el taller actualizado o vacio si no
     */
    Optional<Taller> actualizar(long id, DatosTaller datos);

    /**
     * Metodo que elimina un taller por su identificador
     * @param id identificador del taller a eliminar
     * @return true si se ha eliminado / false si no
     */
    boolean eliminar(long id);

    /**
     * Metodo que busca talleres por su nombre
     * @param texto nombre del taller
     * @return Lista con los talleres obtenidos
     */
    List<Taller> buscarPorNombre(String texto);

    /**
     * Metodo que busca talleres por categoria y duracion
     * @param categoria categoria del taller
     * @param maxMinutos duracion maxima del taller
     * @return Lista de talleres obtenidos
     */
    List<Taller> buscarPorCategoriaYDuracion(String categoria, int maxMinutos);

    /**
     * Metodo que busca el taller mas barato para un grupo de participantes
     * @param participantes numero de participantes
     * @param maxMinutos duracion maxima del taller
     * @return Optional del taller si encontro uno y vacio si no
     */
    Optional<Taller> buscarMasBaratoParaGrupo(int participantes, int maxMinutos);
}
