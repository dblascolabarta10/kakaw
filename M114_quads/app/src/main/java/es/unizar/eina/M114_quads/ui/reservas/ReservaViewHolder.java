package es.unizar.eina.M114_quads.ui.reservas;

import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import es.unizar.eina.M114_quads.R;
import es.unizar.eina.M114_quads.database.Reserva;

import java.util.Locale;

/**
 * ViewHolder para mostrar una Reserva en el RecyclerView.
 */
class ReservaViewHolder extends RecyclerView.ViewHolder implements View.OnCreateContextMenuListener {
    private final TextView mNombreClienteView;
    private final TextView mTelefonoView;
    private final TextView mFechaRecogidaView;
    private final TextView mFechaDevolucionView;
    private final TextView mPrecioView;

    private ReservaViewHolder(View itemView) {
        super(itemView);
        mNombreClienteView = itemView.findViewById(R.id.tv_nombre_cliente);
        mTelefonoView = itemView.findViewById(R.id.tv_telefono);
        mFechaRecogidaView = itemView.findViewById(R.id.tv_fecha_recogida);
        mFechaDevolucionView = itemView.findViewById(R.id.tv_fecha_devolucion);
        mPrecioView = itemView.findViewById(R.id.tv_precio);
        itemView.setOnCreateContextMenuListener(this);
    }

    /**
     * Rellena la vista del item con los datos de la Reserva.
     */
    public void bind(Reserva reserva) {
        if (reserva != null) {
            mNombreClienteView.setText(reserva.getNombreCliente());
            mTelefonoView.setText(String.valueOf(reserva.getTelfCliente()));
            mFechaRecogidaView.setText(reserva.getFechaDeRecogida());
            mFechaDevolucionView.setText(reserva.getFechaDeDevolucion());
            mPrecioView.setText(String.format(Locale.getDefault(), "%.2f€", reserva.getPrecioTotal()));
        } else {
            mNombreClienteView.setText("Reserva no disponible");
            mTelefonoView.setText("");
            mFechaRecogidaView.setText("");
            mFechaDevolucionView.setText("");
            mPrecioView.setText("");
        }
    }

    /**
     * Crea una nueva instancia del ViewHolder.
     */
    static ReservaViewHolder create(ViewGroup parent) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.reserva_item, parent, false);
        return new ReservaViewHolder(view);
    }

    /**
     * Crea el menú contextual (para Borrar/Editar/Ver Quads)
     */
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v,
                                    ContextMenu.ContextMenuInfo menuInfo) {
        // Importa las constantes desde ReservaActivity
        menu.add(Menu.NONE, ReservaActivity.DELETE_ID, 0, R.string.menu_delete);
        menu.add(Menu.NONE, ReservaActivity.EDIT_ID, 1, R.string.menu_edit);
    }
}