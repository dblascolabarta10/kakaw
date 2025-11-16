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
 * DAO (Data Access Object) para la entidad Quad.
 * Proporciona métodos para interactuar con la tabla 'Quads'.
 */
@Dao
public interface QuadDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    long insert(Quad quad);

    @Update
    int update(Quad quad);

    @Delete
    int delete(Quad quad);

    @Query("DELETE FROM Quads")
    void deleteAll();

    // --- MÉTODOS DE CONSULTA ACTUALIZADOS ---

    /** Obtiene todos los quads ordenados por Matrícula. */
    @Query("SELECT * FROM Quads ORDER BY MatriQuad ASC")
    LiveData<List<Quad>> getQuadsSortedByMatricula();

    /** Obtiene todos los quads ordenados por Tipo. */
    @Query("SELECT * FROM Quads ORDER BY Tipo ASC")
    LiveData<List<Quad>> getQuadsSortedByTipo();

    /** Obtiene un quad específico por su matrícula. */
    @Query("SELECT * FROM Quads WHERE MatriQuad = :matricula")
    LiveData<Quad> getQuadByMatricula(String matricula);

    /**
     * Devuelve el método de ordenación por defecto que usaba el LiveData original.
     * Puedes eliminarlo si ya no lo usas en el ViewModel.
     */
    @Query("SELECT * FROM Quads ORDER BY MatriQuad ASC")
    LiveData<List<Quad>> getOrderedQuads();
}