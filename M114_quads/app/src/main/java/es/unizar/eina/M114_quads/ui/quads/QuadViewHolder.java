package es.unizar.eina.M114_quads.ui.quads;

import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import es.unizar.eina.M114_quads.R;
import es.unizar.eina.M114_quads.database.Quad;

/**
 * ViewHolder para mostrar un Quad en el RecyclerView.
 */
class QuadViewHolder extends RecyclerView.ViewHolder implements View.OnCreateContextMenuListener {
    private final TextView mMatriculaView;
    private final TextView mTipoBadgeView;
    private final TextView mDescripcionView;

    private QuadViewHolder(View itemView) {
        super(itemView);
        mMatriculaView = itemView.findViewById(R.id.tv_matricula);
        mTipoBadgeView = itemView.findViewById(R.id.tv_tipo_badge);
        mDescripcionView = itemView.findViewById(R.id.tv_descripcion);
        itemView.setOnCreateContextMenuListener(this);
    }

    /**
     * Rellena la vista del item con los datos del Quad.
     */
    public void bind(Quad quad) {
        if (quad != null) {
            mMatriculaView.setText(quad.getMatriQuad());
            mTipoBadgeView.setText(quad.getTipo().toUpperCase());

            // Mostrar descripción o mensaje por defecto
            if (quad.getDescripcion() != null && !quad.getDescripcion().isEmpty()) {
                mDescripcionView.setText(quad.getDescripcion());
            } else {
                mDescripcionView.setText("Sin descripción disponible");
                mDescripcionView.setTextColor(0xFF999999); // Gris claro
            }
        } else {
            mMatriculaView.setText("Quad no disponible");
            mTipoBadgeView.setText("");
            mDescripcionView.setText("");
        }
    }

    /**
     * Crea una nueva instancia del ViewHolder.
     */
    static QuadViewHolder create(ViewGroup parent) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.recyclerview_item, parent, false);
        return new QuadViewHolder(view);
    }

    /**
     * Crea el menú contextual (para Borrar/Editar)
     */
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v,
                                    ContextMenu.ContextMenuInfo menuInfo) {
        menu.add(Menu.NONE, QuadActivity.DELETE_ID, 0, R.string.menu_delete);
        menu.add(Menu.NONE, QuadActivity.EDIT_ID, 1, R.string.menu_edit);
    }
}