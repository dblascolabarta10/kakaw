package es.unizar.eina.M114_quads.ui.quads;

import android.app.Application;

import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import java.util.List;

import es.unizar.eina.M114_quads.database.Quad;
import es.unizar.eina.M114_quads.database.TiendaQuadsRepository;

/**
 * ViewModel para la entidad Quad.
 * Proporciona los datos a la UI y sobrevive a cambios de configuración.
 */
public class QuadViewModel extends AndroidViewModel {

    private TiendaQuadsRepository mRepository;

    // NOTA: Ya no guardamos la lista aquí, la pedimos al repositorio
    // cuando la UI la necesita, para permitir cambiar la ordenación.

    public QuadViewModel (Application application) {
        super(application);
        mRepository = new TiendaQuadsRepository(application);
    }

    // --- Métodos de ordenación ---
    // La Activity llamará a uno de estos

    public LiveData<List<Quad>> getQuadsSortedByMatricula() {
        return mRepository.getQuadsSortedByMatricula();
    }

    public LiveData<List<Quad>> getQuadsSortedByTipo() {
        return mRepository.getQuadsSortedByTipo();
    }

    // --- Métodos de modificación (Insert, Update, Delete) ---

    public long insert(Quad quad) {
        return mRepository.insert(quad);
    }

    public int update(Quad quad) {
        return mRepository.update(quad);
    }

    public int delete(Quad quad) {
        return mRepository.delete(quad);
    }
}