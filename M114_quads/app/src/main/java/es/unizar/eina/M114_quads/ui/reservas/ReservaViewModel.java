package es.unizar.eina.M114_quads.ui.reservas;

import android.app.Application;

import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import java.util.List;

import es.unizar.eina.M114_quads.database.Reserva;
import es.unizar.eina.M114_quads.database.TiendaQuadsRepository;

/**
 * ViewModel para la entidad Reserva.
 * Proporciona los datos a la UI y sobrevive a cambios de configuración.
 */
public class ReservaViewModel extends AndroidViewModel {

    private TiendaQuadsRepository mRepository;

    public ReservaViewModel(Application application) {
        super(application);
        mRepository = new TiendaQuadsRepository(application);
    }

    // --- Métodos de ordenación ---
    // La Activity llamará a uno de estos según el criterio seleccionado

    /** Obtiene todas las reservas ordenadas por Fecha de Recogida (ascendente). */
    public LiveData<List<Reserva>> getReservasSortedByRecogida() {
        return mRepository.getReservasSortedByRecogida();
    }

    /** Obtiene todas las reservas ordenadas por Nombre de Cliente (alfabético). */
    public LiveData<List<Reserva>> getReservasSortedByNombre() {
        return mRepository.getReservasSortedByNombre();
    }

    /** Obtiene todas las reservas ordenadas por Teléfono de Cliente (ascendente). */
    public LiveData<List<Reserva>> getReservasSortedByTelefono() {
        return mRepository.getReservasSortedByTelefono();
    }

    /** Obtiene todas las reservas ordenadas por Fecha de Devolución (ascendente). */
    public LiveData<List<Reserva>> getReservasSortedByDevolucion() {
        return mRepository.getReservasSortedByDevolucion();
    }

    /** Ordenar por Precio Ascendente (menor a mayor) */
    public LiveData<List<Reserva>> getReservasSortedByPrecioAsc() {
        return mRepository.getReservasSortedByPrecioAsc();
    }

    /** Ordenar por Precio Descendente (mayor a menor) */
    public LiveData<List<Reserva>> getReservasSortedByPrecioDesc() {
        return mRepository.getReservasSortedByPrecioDesc();
    }

    // --- Métodos de modificación (Insert, Update, Delete) ---

    /**
     * Inserta una nueva reserva en la base de datos.
     * @param reserva La reserva a insertar.
     * @return El ID de la reserva insertada, o -1 si falló.
     */
    public long insert(Reserva reserva) {
        return mRepository.insert(reserva);
    }

    /**
     * Actualiza una reserva existente.
     * @param reserva La reserva con los datos actualizados.
     * @return El número de filas afectadas (debería ser 1).
     */
    public int update(Reserva reserva) {
        return mRepository.update(reserva);
    }

    /**
     * Elimina una reserva de la base de datos.
     * @param reserva La reserva a eliminar.
     * @return El número de filas afectadas (debería ser 1).
     */
    public int delete(Reserva reserva) {
        return mRepository.delete(reserva);
    }
}