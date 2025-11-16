package es.unizar.eina.M114_quads.database;

import android.app.Application;
import android.util.Log;

import androidx.lifecycle.LiveData;

import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/**
 * Repositorio para gestionar el acceso a los datos de la tienda (Quads y Reservas).
 * Abstrae el acceso a los DAOs de la UI.
 * Obtiene los LiveData bajo demanda para permitir múltiples ordenaciones.
 */
public class TiendaQuadsRepository {

    // DAOs
    private final QuadDao mQuadDao;
    private final ReservaDao mReservaDao;
    private final RelacionQuadsReservasDao mRelacionDao;

    private final long TIMEOUT = 15000;

    /**
     * Constructor del Repositorio. Obtiene la instancia de la BD
     * e inicializa todos los DAOs.
     */
    public TiendaQuadsRepository(Application application) {
        TiendaQuadsRoomDatabase db = TiendaQuadsRoomDatabase.getDatabase(application);

        mQuadDao = db.quadDao();
        mReservaDao = db.reservaDao();
        mRelacionDao = db.relacionDao();
    }

    // --- MÉTODOS DE INSERCIÓN (INSERT) ---

    /**
     * Inserta un quad.
     * @param quad Quad a insertar.
     * @return rowid o -1 si error.
     */
    public long insert(Quad quad) {
        Future<Long> future = TiendaQuadsRoomDatabase.databaseWriteExecutor.submit(
                () -> mQuadDao.insert(quad));
        try {
            return future.get(TIMEOUT, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException ex) {
            Log.d("TiendaQuadsRepository", "Error insert Quad: " + ex.getClass().getSimpleName() + ex.getMessage());
            return -1;
        }
    }

    /**
     * Inserta una reserva.
     * @param reserva Reserva a insertar.
     * @return ID de la nueva reserva o -1 si error.
     */
    public long insert(Reserva reserva) {
        Future<Long> future = TiendaQuadsRoomDatabase.databaseWriteExecutor.submit(
                () -> mReservaDao.insert(reserva));
        try {
            return future.get(TIMEOUT, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException ex) {
            Log.d("TiendaQuadsRepository", "Error insert Reserva: " + ex.getClass().getSimpleName() + ex.getMessage());
            return -1;
        }
    }

    /**
     * Inserta una relación quad-reserva.
     * @param relacion Objeto de relación.
     * @return rowid o -1 si error.
     */
    public long insertRelacion(RelacionQuadsReservas relacion) {
        Future<Long> future = TiendaQuadsRoomDatabase.databaseWriteExecutor.submit(
                () -> mRelacionDao.insert(relacion));
        try {
            return future.get(TIMEOUT, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException ex) {
            Log.d("TiendaQuadsRepository", "Error insert Relacion: " + ex.getClass().getSimpleName() + ex.getMessage());
            return -1;
        }
    }

    // --- MÉTODOS DE ACTUALIZACIÓN (UPDATE) ---

    /**
     * Actualiza un quad.
     * @param quad Quad a actualizar.
     * @return Número de filas afectadas.
     */
    public int update(Quad quad) {
        Future<Integer> future = TiendaQuadsRoomDatabase.databaseWriteExecutor.submit(
                () -> mQuadDao.update(quad));
        try {
            return future.get(TIMEOUT, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException ex) {
            Log.d("TiendaQuadsRepository", "Error update Quad: " + ex.getClass().getSimpleName() + ex.getMessage());
            return -1;
        }
    }

    /**
     * Actualiza una reserva.
     * @param reserva Reserva a actualizar.
     * @return Número de filas afectadas.
     */
    public int update(Reserva reserva) {
        Future<Integer> future = TiendaQuadsRoomDatabase.databaseWriteExecutor.submit(
                () -> mReservaDao.update(reserva));
        try {
            return future.get(TIMEOUT, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException ex) {
            Log.d("TiendaQuadsRepository", "Error update Reserva: " + ex.getClass().getSimpleName() + ex.getMessage());
            return -1;
        }
    }

    /**
     * Actualiza una relación (ej. para cambiar numCascos).
     * @param relacion La relación a actualizar.
     * @return Número de filas afectadas.
     */
    public int updateRelacion(RelacionQuadsReservas relacion) {
        Future<Integer> future = TiendaQuadsRoomDatabase.databaseWriteExecutor.submit(
                () -> mRelacionDao.update(relacion));
        try {
            return future.get(TIMEOUT, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException ex) {
            Log.d("TiendaQuadsRepository", "Error update Relacion: " + ex.getClass().getSimpleName() + ex.getMessage());
            return -1;
        }
    }

    // --- MÉTODOS DE ELIMINACIÓN (DELETE) ---

    /**
     * Elimina un quad.
     * @param quad Quad a eliminar.
     * @return Número de filas afectadas.
     */
    public int delete(Quad quad) {
        Future<Integer> future = TiendaQuadsRoomDatabase.databaseWriteExecutor.submit(
                () -> mQuadDao.delete(quad));
        try {
            return future.get(TIMEOUT, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException ex) {
            Log.d("TiendaQuadsRepository", "Error delete Quad: " + ex.getClass().getSimpleName() + ex.getMessage());
            return -1;
        }
    }

    /**
     * Elimina una reserva.
     * @param reserva Reserva a eliminar.
     * @return Número de filas afectadas.
     */
    public int delete(Reserva reserva) {
        Future<Integer> future = TiendaQuadsRoomDatabase.databaseWriteExecutor.submit(
                () -> mReservaDao.delete(reserva));
        try {
            return future.get(TIMEOUT, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException ex) {
            Log.d("TiendaQuadsRepository", "Error delete Reserva: " + ex.getClass().getSimpleName() + ex.getMessage());
            return -1;
        }
    }

    /**
     * Elimina una relación específica.
     * @param relacion La relación a eliminar.
     * @return Número de filas afectadas.
     */
    public int deleteRelacion(RelacionQuadsReservas relacion) {
        Future<Integer> future = TiendaQuadsRoomDatabase.databaseWriteExecutor.submit(
                () -> mRelacionDao.delete(relacion));
        try {
            return future.get(TIMEOUT, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException ex) {
            Log.d("TiendaQuadsRepository", "Error delete Relacion: " + ex.getClass().getSimpleName() + ex.getMessage());
            return -1;
        }
    }

    /**
     * Elimina todas las relaciones de una reserva.
     * @param idReserva ID de la reserva.
     * @return Número de filas afectadas.
     */
    public int deleteRelacionesDeReserva(int idReserva) {
        Future<Integer> future = TiendaQuadsRoomDatabase.databaseWriteExecutor.submit(
                () -> mRelacionDao.deleteRelacionesDeReserva(idReserva));
        try {
            return future.get(TIMEOUT, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException ex) {
            Log.d("TiendaQuadsRepository", "Error deleteRelacionesDeReserva: " + ex.getClass().getSimpleName() + ex.getMessage());
            return -1;
        }
    }

    // --- MÉTODOS DE CONSULTA (QUERY / GET) ---

    // --- Consultas de Quads ---

    /** Obtiene todos los quads ordenados por Matrícula. */
    public LiveData<List<Quad>> getQuadsSortedByMatricula() {
        return mQuadDao.getQuadsSortedByMatricula();
    }

    /** Obtiene todos los quads ordenados por Tipo. */
    public LiveData<List<Quad>> getQuadsSortedByTipo() {
        return mQuadDao.getQuadsSortedByTipo();
    }

    /** Obtiene un quad específico por su matrícula. */
    public LiveData<Quad> getQuadByMatricula(String matricula) {
        return mQuadDao.getQuadByMatricula(matricula);
    }

    // --- Consultas de Reservas ---

    /** Obtiene todas las reservas ordenadas por Nombre de Cliente. */
    public LiveData<List<Reserva>> getReservasSortedByNombre() {
        return mReservaDao.getReservasSortedByNombre();
    }

    /** Obtiene todas las reservas ordenadas por Teléfono de Cliente. */
    public LiveData<List<Reserva>> getReservasSortedByTelefono() {
        return mReservaDao.getReservasSortedByTelefono();
    }

    /** Obtiene todas las reservas ordenadas por Fecha de Recogida. */
    public LiveData<List<Reserva>> getReservasSortedByRecogida() {
        return mReservaDao.getReservasSortedByRecogida();
    }

    /** Obtiene todas las reservas ordenadas por Fecha de Devolución. */
    public LiveData<List<Reserva>> getReservasSortedByDevolucion() {
        return mReservaDao.getReservasSortedByDevolucion();
    }


    public LiveData<List<Reserva>> getReservasSortedByPrecioAsc() {
        return mReservaDao.getReservasSortedByPrecioAsc();
    }

    public LiveData<List<Reserva>> getReservasSortedByPrecioDesc() {
        return mReservaDao.getReservasSortedByPrecioDesc();
    }

    // --- Consultas de Relaciones ---

    /**
     * Obtiene todas las relaciones (solo IDs y numCascos) para una reserva específica.
     * @param idReserva El ID de la reserva.
     * @return Un LiveData con la lista de objetos de relación.
     */
    public LiveData<List<RelacionQuadsReservas>> getRelacionesParaReserva(int idReserva) {
        return mRelacionDao.getRelacionesParaReserva(idReserva);
    }

    /**
     * Obtiene los quads detallados (con numCascos) para una reserva.
     * @param idReserva El ID de la reserva.
     * @return Un LiveData con la lista de POJOs QuadConCascos.
     */
    public LiveData<List<QuadConCascos>> getQuadsConCascosParaReserva(int idReserva) {
        return mRelacionDao.getQuadsConCascosParaReserva(idReserva);
    }
}