package es.unizar.eina.M114_quads.ui.RelacionQuadsReservas; // (O donde lo vayas a poner)

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;

import java.util.List;

import es.unizar.eina.M114_quads.database.QuadConCascos;
import es.unizar.eina.M114_quads.database.RelacionQuadsReservas;
import es.unizar.eina.M114_quads.database.TiendaQuadsRepository;

/**
 * ViewModel para gestionar los Quads (con cascos) asociados a UNA reserva específica.
 * Este ViewModel está diseñado para ser usado por una pantalla de "detalle" o "edición"
 * de una reserva, donde se muestra la lista de quads de esa reserva.
 */
public class RelacionQuadsReservasViewModel extends AndroidViewModel {

    private TiendaQuadsRepository mRepository;

    /**
     * Este LiveData actúa como el "disparador" (trigger).
     * La Activity le dará el ID de la reserva que queremos cargar.
     */
    private final MutableLiveData<Integer> mIdReservaTrigger = new MutableLiveData<>();

    /**
     * Este LiveData es el que la UI observará.
     * Utiliza Transformations.switchMap para "escuchar" los cambios en mIdReservaTrigger.
     * Cuando el ID cambia, "cambia" (switch) a la nueva consulta del repositorio.
     */
    private final LiveData<List<QuadConCascos>> mQuadsDeLaReserva;

    public RelacionQuadsReservasViewModel(@NonNull Application application) {
        super(application);
        mRepository = new TiendaQuadsRepository(application);

        // Define la transformación
        mQuadsDeLaReserva = Transformations.switchMap(mIdReservaTrigger, id -> {
            if (id == null || id == 0) {
                // Devuelve null o una lista vacía si no hay ID
                return new MutableLiveData<>(null);
            }
            // Llama al método del repositorio que devuelve el JOIN
            return mRepository.getQuadsConCascosParaReserva(id);
        });
    }

    /**
     * Método público que la Activity (UI) llamará para establecer
     * qué reserva queremos mostrar.
     *
     * @param idReserva El ID de la reserva cuyos quads queremos cargar.
     */
    public void cargarQuadsParaReserva(int idReserva) {
        mIdReservaTrigger.setValue(idReserva);
    }

    /**
     * Método público que la Activity (UI) observará para obtener
     * la lista de Quads y cascos.
     */
    public LiveData<List<QuadConCascos>> getQuadsDeLaReserva() {
        return mQuadsDeLaReserva;
    }

    // --- Métodos para modificar la relación ---

    /**
     * Inserta una nueva relación (añade un quad a la reserva).
     * @param relacion El objeto de relación a insertar.
     * @return rowid o -1 si error.
     */
    public long insertRelacion(RelacionQuadsReservas relacion) {
        return mRepository.insertRelacion(relacion);
    }

    /**
     * Actualiza una relación (ej. para cambiar el número de cascos).
     * @param relacion El objeto de relación a actualizar.
     * @return Número de filas afectadas.
     */
    public int updateRelacion(RelacionQuadsReservas relacion) {
        return mRepository.updateRelacion(relacion);
    }

    /**
     * Elimina una relación (quita un quad de la reserva).
     * @param relacion El objeto de relación a eliminar.
     * @return Número de filas afectadas.
     */
    public int deleteRelacion(RelacionQuadsReservas relacion) {
        return mRepository.deleteRelacion(relacion);
    }
}