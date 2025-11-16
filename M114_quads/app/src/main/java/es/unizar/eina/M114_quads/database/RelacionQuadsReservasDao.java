package es.unizar.eina.M114_quads.database;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

/**
 * DAO (Data Access Object) para la entidad de relación RelacionQuadsReservas.
 * Proporciona métodos para interactuar con la tabla de unión.
 */
@Dao
public interface RelacionQuadsReservasDao {

    /**
     * Inserta una nueva relación en la BD.
     * Si la tupla (Matricula, IDReserva) ya existe, se ignora.
     * @param relacion La relación a insertar.
     * @return El 'rowid' de la fila insertada.
     */
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    long insert(RelacionQuadsReservas relacion);

    /**
     * Actualiza una relación existente.
     * Útil para cambiar el número de cascos.
     * @param relacion La relación a actualizar.
     * @return El número de filas actualizadas.
     */
    @Update
    int update(RelacionQuadsReservas relacion);

    /**
     * Elimina una relación específica de la BD.
     * @param relacion La relación a eliminar.
     * @return El número de filas eliminadas.
     */
    @Delete
    int delete(RelacionQuadsReservas relacion);

    /**
     * Elimina todas las relaciones asociadas a un ID de reserva.
     * Muy útil cuando se borra una reserva completa.
     * @param idReserva El ID de la reserva.
     * @return El número de filas eliminadas.
     */
    @Query("DELETE FROM RelacionQuadsReservas WHERE IDReserva = :idReserva")
    int deleteRelacionesDeReserva(int idReserva);

    /**
     * Obtiene todas las relaciones (solo IDs y numCascos) para una reserva específica.
     * @param idReserva El ID de la reserva.
     * @return Un LiveData con la lista de objetos de relación.
     */
    @Query("SELECT * FROM RelacionQuadsReservas WHERE IDReserva = :idReserva")
    LiveData<List<RelacionQuadsReservas>> getRelacionesParaReserva(int idReserva);

    /**
     * Obtiene todos los Quads (con su tipo, desc) y el número de cascos
     * asociados a una ID de reserva específica.
     * @param idReserva El ID de la reserva.
     * @return Un LiveData con la lista de objetos combinados (QuadConCascos).
     */
    @Query("SELECT Quads.*, RelacionQuadsReservas.numCascos " +
            "FROM Quads " +
            "INNER JOIN RelacionQuadsReservas ON Quads.MatriQuad = RelacionQuadsReservas.Matricula " +
            "WHERE RelacionQuadsReservas.IDReserva = :idReserva")
    LiveData<List<QuadConCascos>> getQuadsConCascosParaReserva(int idReserva);
}