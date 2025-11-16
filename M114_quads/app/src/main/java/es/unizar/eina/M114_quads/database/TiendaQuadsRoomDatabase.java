package es.unizar.eina.M114_quads.database;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

// 1. Añade las nuevas entidades y sube la versión
@Database(entities = {Quad.class, Reserva.class, RelacionQuadsReservas.class},
        version = 2, // ¡Importante! Sube la versión al cambiar el esquema
        exportSchema = false)
public abstract class TiendaQuadsRoomDatabase extends RoomDatabase {

    // 2. Añade los DAOs abstractos
    public abstract QuadDao quadDao();
    public abstract ReservaDao reservaDao();
    public abstract RelacionQuadsReservasDao relacionDao();


    private static volatile TiendaQuadsRoomDatabase INSTANCE;
    private static final int NUMBER_OF_THREADS = 4;
    static final ExecutorService databaseWriteExecutor =
            Executors.newFixedThreadPool(NUMBER_OF_THREADS);

    static TiendaQuadsRoomDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (TiendaQuadsRoomDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    TiendaQuadsRoomDatabase.class, "tienda_quads_database") // Nombre de BD actualizado
                            .addCallback(sRoomDatabaseCallback)
                            // 3. Añade esto para manejar el cambio de versión
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCE;
    }

    /**
     * Callback para poblar la base de datos la primera vez que se crea.
     */
    private static RoomDatabase.Callback sRoomDatabaseCallback = new RoomDatabase.Callback() {
        @Override
        public void onCreate(@NonNull SupportSQLiteDatabase db) {
            super.onCreate(db);

            databaseWriteExecutor.execute(() -> {
                // Popula la base de datos en segundo plano.
                QuadDao dao = INSTANCE.quadDao();
                dao.deleteAll(); // Limpia los quads

                // 4. Actualiza los datos de ejemplo
                Quad quad = new Quad("1234ABC", "monoplaza", "Quad rojo modelo X");
                dao.insert(quad);
                quad = new Quad("5678XYZ", "biplaza", "Quad azul modelo Y");
                dao.insert(quad);

                // También puedes limpiar y añadir reservas de ejemplo si quieres
                ReservaDao reservaDao = INSTANCE.reservaDao();
                reservaDao.deleteAll();

                // (Opcional: añadir reservas y relaciones de ejemplo)
                /*
                Reserva res = new Reserva("Cliente Prueba", 976000000, "2025-10-10", "2025-10-12", 150.0);
                long idReserva = reservaDao.insert(res);

                RelacionQuadsReservasDao relDao = INSTANCE.relacionDao();
                RelacionQuadsReservas rel = new RelacionQuadsReservas("1234ABC", (int)idReserva, 2);
                relDao.insert(rel);
                */
            });
        }
    };

}