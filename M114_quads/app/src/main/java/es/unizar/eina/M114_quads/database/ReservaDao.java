package es.unizar.eina.M114_quads.database;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface ReservaDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    long insert(Reserva reserva);

    @Update
    int update(Reserva reserva);

    @Delete
    int delete(Reserva reserva);

    @Query("DELETE FROM Reservas")
    void deleteAll();

    // --- MÉTODOS DE CONSULTA ACTUALIZADOS ---

    @Query("SELECT * FROM Reservas ORDER BY fechaDeRecogida ASC")
    LiveData<List<Reserva>> getReservasSortedByRecogida();

    @Query("SELECT * FROM Reservas ORDER BY NombreCliente ASC")
    LiveData<List<Reserva>> getReservasSortedByNombre();

    @Query("SELECT * FROM Reservas ORDER BY telfCliente ASC")
    LiveData<List<Reserva>> getReservasSortedByTelefono();

    /** Más recientes primero = Ordenar por fecha de devolución DESCENDENTE */
    @Query("SELECT * FROM Reservas ORDER BY fechaDeDevolucion DESC")
    LiveData<List<Reserva>> getReservasSortedByDevolucion();

    /** NUEVO: Ordenar por precio ascendente (menor a mayor) */
    @Query("SELECT * FROM Reservas ORDER BY precioTotal ASC")
    LiveData<List<Reserva>> getReservasSortedByPrecioAsc();

    /** NUEVO: Ordenar por precio descendente (mayor a menor) */
    @Query("SELECT * FROM Reservas ORDER BY precioTotal DESC")
    LiveData<List<Reserva>> getReservasSortedByPrecioDesc();
}