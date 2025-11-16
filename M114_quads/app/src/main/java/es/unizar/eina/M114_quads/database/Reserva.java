package es.unizar.eina.M114_quads.database;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * Clase anotada como entidad que representa una Reserva en la base de datos.
 * Corresponde a la tabla 'Reservas'.
 */
@Entity(tableName = "Reservas")
public class Reserva {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "IDReserva")
    private int idReserva;

    @NonNull
    @ColumnInfo(name = "NombreCliente")
    private String nombreCliente;

    @ColumnInfo(name = "telfCliente")
    private int telfCliente;

    @NonNull
    @ColumnInfo(name = "fechaDeRecogida")
    private String fechaDeRecogida; // Se almacena como String (ej. "AAAA-MM-DD")

    @NonNull
    @ColumnInfo(name = "fechaDeDevolucion")
    private String fechaDeDevolucion; // Se almacena como String (ej. "AAAA-MM-DD")

    @ColumnInfo(name = "precioTotal")
    private double precioTotal;

    /**
     * Constructor de Reserva.
     * @param nombreCliente Nombre del cliente.
     * @param telfCliente Teléfono del cliente.
     * @param fechaDeRecogida Fecha de recogida (formato YYYY-MM-DD).
     * @param fechaDeDevolucion Fecha de devolución (formato YYYY-MM-DD).
     * @param precioTotal Precio total de la reserva.
     */
    public Reserva(@NonNull String nombreCliente, int telfCliente,
                   @NonNull String fechaDeRecogida, @NonNull String fechaDeDevolucion,
                   double precioTotal) {
        this.nombreCliente = nombreCliente;
        this.telfCliente = telfCliente;
        this.fechaDeRecogida = fechaDeRecogida;
        this.fechaDeDevolucion = fechaDeDevolucion;
        this.precioTotal = precioTotal;
    }

    /** Permite a Room actualizar el ID después de la inserción */
    public void setIdReserva(int idReserva) {
        this.idReserva = idReserva;
    }

    // --- Getters ---

    public int getIdReserva() {
        return idReserva;
    }

    @NonNull
    public String getNombreCliente() {
        return nombreCliente;
    }

    public int getTelfCliente() {
        return telfCliente;
    }

    @NonNull
    public String getFechaDeRecogida() {
        return fechaDeRecogida;
    }

    @NonNull
    public String getFechaDeDevolucion() {
        return fechaDeDevolucion;
    }

    public double getPrecioTotal() {
        return precioTotal;
    }
}