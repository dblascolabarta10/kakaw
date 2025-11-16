package es.unizar.eina.M114_quads.ui.reservas;

import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;

import es.unizar.eina.M114_quads.database.Reserva;

/**
 * Adaptador para el RecyclerView de Reservas.
 * Gestiona la lista de reservas y notifica cambios eficientemente usando DiffUtil.
 */
public class ReservaListAdapter extends ListAdapter<Reserva, ReservaViewHolder> {
    private int position;

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public ReservaListAdapter(@NonNull DiffUtil.ItemCallback<Reserva> diffCallback) {
        super(diffCallback);
    }

    @Override
    public ReservaViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return ReservaViewHolder.create(parent);
    }

    /**
     * Obtiene la Reserva en la posición actual (para el menú contextual)
     */
    public Reserva getCurrent() {
        if (getItemCount() == 0) {
            return null;
        }
        return getItem(getPosition());
    }

    @Override
    public void onBindViewHolder(ReservaViewHolder holder, int position) {
        Reserva current = getItem(position);
        holder.bind(current);

        // Guarda la posición cuando se hace clic largo (para menú contextual)
        holder.itemView.setOnLongClickListener(v -> {
            setPosition(holder.getAdapterPosition());
            return false;
        });
    }

    /**
     * Compara Reservas para que el RecyclerView sepa qué items han cambiado.
     * Esto permite animaciones y actualizaciones eficientes.
     */
    static class ReservaDiff extends DiffUtil.ItemCallback<Reserva> {

        @Override
        public boolean areItemsTheSame(@NonNull Reserva oldItem, @NonNull Reserva newItem) {
            // Compara por ID único
            return oldItem.getIdReserva() == newItem.getIdReserva();
        }

        @Override
        public boolean areContentsTheSame(@NonNull Reserva oldItem, @NonNull Reserva newItem) {
            // Compara todos los campos para detectar cambios
            return oldItem.getNombreCliente().equals(newItem.getNombreCliente()) &&
                    oldItem.getTelfCliente() == newItem.getTelfCliente() &&
                    oldItem.getFechaDeRecogida().equals(newItem.getFechaDeRecogida()) &&
                    oldItem.getFechaDeDevolucion().equals(newItem.getFechaDeDevolucion()) &&
                    oldItem.getPrecioTotal() == newItem.getPrecioTotal();
        }
    }
}