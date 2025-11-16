package es.unizar.eina.M114_quads.ui.quads;

import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;

import es.unizar.eina.M114_quads.database.Quad;

public class QuadListAdapter extends ListAdapter<Quad, QuadViewHolder> {
    private int position;

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public QuadListAdapter(@NonNull DiffUtil.ItemCallback<Quad> diffCallback) {
        super(diffCallback);
    }

    @Override
    public QuadViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return QuadViewHolder.create(parent);
    }

    /** Obtiene el Quad en la posición actual (para el menú contextual) */
    public Quad getCurrent() {
        if (getItemCount() == 0) {
            return null;
        }
        return getItem(getPosition());
    }

    @Override
    public void onBindViewHolder(QuadViewHolder holder, int position) {
        Quad current = getItem(position);
        // Pasa el objeto Quad completo al ViewHolder
        holder.bind(current);

        holder.itemView.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                setPosition(holder.getAdapterPosition());
                return false;
            }
        });
    }

    /**
     * Compara Quads para que el RecyclerView sepa qué items han cambiado.
     */
    static class QuadDiff extends DiffUtil.ItemCallback<Quad> {

        @Override
        public boolean areItemsTheSame(@NonNull Quad oldItem, @NonNull Quad newItem) {
            // Dos quads son "el mismo item" si tienen la misma matrícula (PK)
            return oldItem.getMatriQuad().equals(newItem.getMatriQuad());
        }

        @Override
        public boolean areContentsTheSame(@NonNull Quad oldItem, @NonNull Quad newItem) {
            // El contenido es el mismo si el tipo y la descripción no han cambiado
            return oldItem.getTipo().equals(newItem.getTipo()) &&
                    oldItem.getDescripcion().equals(newItem.getDescripcion());
        }
    }
}