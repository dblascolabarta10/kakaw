package es.unizar.eina.M114_quads.database;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * Clase anotada como entidad que representa un Quad en la base de datos.
 * Corresponde a la tabla 'Quads'.
 */
@Entity(tableName = "Quads")
public class Quad {

    @PrimaryKey
    @NonNull
    @ColumnInfo(name = "MatriQuad")
    private String matriQuad;

    @NonNull
    @ColumnInfo(name = "Tipo")
    private String tipo;

    @NonNull
    @ColumnInfo(name = "Descripcion")
    private String descripcion;

    /**
     * Constructor para un Quad.
     * @param matriQuad Matrícula (PK). Debe ser única.
     * @param tipo Tipo de quad (ej. 'monoplaza', 'biplaza').
     * @param descripcion Descripción del quad.
     */
    public Quad(@NonNull String matriQuad, @NonNull String tipo, @NonNull String descripcion) {
        this.matriQuad = matriQuad;
        this.tipo = tipo;
        this.descripcion = descripcion;
    }

    /** Devuelve la matrícula del quad */
    @NonNull
    public String getMatriQuad(){
        return this.matriQuad;
    }

    /** Devuelve el tipo del quad */
    @NonNull
    public String getTipo(){
        return this.tipo;
    }

    /** Devuelve la descripción del quad */
    @NonNull
    public String getDescripcion(){
        return this.descripcion;
    }
}