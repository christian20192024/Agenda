package com.example.myapplicationutn004;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class AgendaDatabaseHelper extends SQLiteOpenHelper {
    // Constantes de la base de datos
    private static final String DATABASE_NAME = "agenda_db";
    private static final int DATABASE_VERSION = 1;

    // Constantes de la tabla ESTADOS
    public static final String TABLE_ESTADOS = "ESTADOS";
    public static final String COL_ESTADO_ID = "estado_id";
    public static final String COL_ESTADO_NOMBRE = "nombre";

    // Constantes de la tabla TAREAS (Actividades)
    public static final String TABLE_TAREAS = "TAREAS";
    public static final String COL_TAREA_ID = "tarea_id";
    public static final String COL_TAREA_FECHA = "fecha";
    public static final String COL_TAREA_TITULO = "titulo";
    public static final String COL_TAREA_DESCRIPCION = "descripcion";
    public static final String COL_TAREA_LUGAR = "lugar";
    public static final String COL_TAREA_ESTADO_FK = "estado_nombre"; // Usaremos el nombre del estado

    public AgendaDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // 1. Crear la tabla ESTADOS
        String CREATE_ESTADOS_TABLE = "CREATE TABLE " + TABLE_ESTADOS + "("
                + COL_ESTADO_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COL_ESTADO_NOMBRE + " TEXT UNIQUE"
                + ")";
        db.execSQL(CREATE_ESTADOS_TABLE);

        // 2. Insertar estados iniciales
        insertInitialStates(db);

        // 3. Crear la tabla TAREAS (Actividades)
        String CREATE_TAREAS_TABLE = "CREATE TABLE " + TABLE_TAREAS + "("
                + COL_TAREA_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COL_TAREA_FECHA + " TEXT,"
                + COL_TAREA_TITULO + " TEXT,"
                + COL_TAREA_DESCRIPCION + " TEXT,"
                + COL_TAREA_LUGAR + " TEXT,"
                + COL_TAREA_ESTADO_FK + " TEXT,"
                + "FOREIGN KEY(" + COL_TAREA_ESTADO_FK + ") REFERENCES " + TABLE_ESTADOS + "(" + COL_ESTADO_NOMBRE + ")"
                + ")";
        db.execSQL(CREATE_TAREAS_TABLE);
    }

    // Inserta los estados predefinidos
    private void insertInitialStates(SQLiteDatabase db) {
        insertState(db, "Pendiente");
        insertState(db, "En Curso");
        insertState(db, "Completada");
        insertState(db, "Cancelada");
    }

    private void insertState(SQLiteDatabase db, String stateName) {
        ContentValues values = new ContentValues();
        values.put(COL_ESTADO_NOMBRE, stateName);
        db.insert(TABLE_ESTADOS, null, values);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TAREAS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ESTADOS);
        onCreate(db);
    }

    /**
     * Agrega una nueva actividad a la base de datos.
     */
    public long addTarea(Actividad actividad) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COL_TAREA_FECHA, actividad.getFecha());
        values.put(COL_TAREA_TITULO, actividad.getTitulo());
        values.put(COL_TAREA_DESCRIPCION, actividad.getDescripcion());
        values.put(COL_TAREA_LUGAR, actividad.getLugar());
        values.put(COL_TAREA_ESTADO_FK, actividad.getEstado());

        long id = db.insert(TABLE_TAREAS, null, values);
        db.close();
        return id;
    }

    /**
     * Obtiene una lista de actividades filtradas por estado.
     */
    public List<Actividad> getTareasByStatus(String estado) {
        List<Actividad> actividadesList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String SELECT_QUERY = "SELECT * FROM " + TABLE_TAREAS + " WHERE " + COL_TAREA_ESTADO_FK + " = ?";

        Cursor cursor = db.rawQuery(SELECT_QUERY, new String[]{estado});

        if (cursor.moveToFirst()) {
            do {
                Actividad actividad = new Actividad();
                actividad.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COL_TAREA_ID)));
                actividad.setFecha(cursor.getString(cursor.getColumnIndexOrThrow(COL_TAREA_FECHA)));
                actividad.setTitulo(cursor.getString(cursor.getColumnIndexOrThrow(COL_TAREA_TITULO)));
                actividad.setDescripcion(cursor.getString(cursor.getColumnIndexOrThrow(COL_TAREA_DESCRIPCION)));
                actividad.setLugar(cursor.getString(cursor.getColumnIndexOrThrow(COL_TAREA_LUGAR)));
                actividad.setEstado(cursor.getString(cursor.getColumnIndexOrThrow(COL_TAREA_ESTADO_FK)));

                actividadesList.add(actividad);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return actividadesList;
    }

    /**
     * Actualiza el estado de una actividad específica.
     */
    public int updateTareaStatus(int actividadId, String nuevoEstado) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_TAREA_ESTADO_FK, nuevoEstado);

        int rowsAffected = db.update(TABLE_TAREAS, values, COL_TAREA_ID + " = ?",
                new String[]{String.valueOf(actividadId)});

        db.close();
        return rowsAffected;
    }

    /**
     * Obtiene una lista de todos los nombres de estado disponibles.
     */
    public List<String> getAllEstados() {
        List<String> estadosList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String SELECT_QUERY = "SELECT " + COL_ESTADO_NOMBRE + " FROM " + TABLE_ESTADOS;

        Cursor cursor = db.rawQuery(SELECT_QUERY, null);

        if (cursor.moveToFirst()) {
            do {
                estadosList.add(cursor.getString(cursor.getColumnIndexOrThrow(COL_ESTADO_NOMBRE)));
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return estadosList;
    }
}