package com.example.myapplicationutn004;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class ListadoActividades extends AppCompatActivity {

    private AgendaDatabaseHelper dbHelper;
    private ListView listViewTareas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        // Usamos el diseño que acabamos de crear
        setContentView(R.layout.activity_listado);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main_listado), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 1. Inicializar la base de datos y el componente visual
        dbHelper = new AgendaDatabaseHelper(this);
        listViewTareas = findViewById(R.id.listViewTareas);

        // 2. Cargar y mostrar las tareas
        cargarTareasPendientes();

        // 3. Implementar la lógica para CAMBIAR ESTADO (Requisito b)
        // Al hacer clic en una tarea, cambia su estado a "En Curso" (ejemplo simple)
        listViewTareas.setOnItemClickListener((parent, view, position, id) -> {
            // Nota: Este método solo funciona si el adaptador usa ActividadAdapter (personalizado).
            // Como estamos usando ArrayAdapter simple, solo tenemos el texto.
            // Para cambiar el estado, se necesita un adaptador personalizado para acceder al ID de la Actividad.
            // Por ahora, solo mostraremos un mensaje.
            Toast.makeText(ListadoActividades.this, "Para cambiar el estado, necesitamos implementar la navegación a una vista de detalle.", Toast.LENGTH_LONG).show();
            // Si estuviéramos usando un adaptador avanzado, aquí llamaríamos a dbHelper.updateTareaStatus(tareaId, "En Curso");
        });
    }

    /**
     * Recupera las tareas pendientes de la base de datos y las muestra en el ListView.
     */
    private void cargarTareasPendientes() {
        // Obtenemos todos los objetos Actividad que están "Pendiente"
        List<Actividad> tareasPendientes = dbHelper.getTareasByStatus("Pendiente");

        if (tareasPendientes.isEmpty()) {
            Toast.makeText(this, "No hay tareas pendientes registradas.", Toast.LENGTH_SHORT).show();
            return;
        }

        // Creamos una lista de Strings solo con la información que queremos mostrar
        List<String> tareaTitulos = new ArrayList<>();
        for (Actividad actividad : tareasPendientes) {
            // Formato simple: Fecha | Título | Lugar
            String info = actividad.getFecha() + " | " + actividad.getTitulo() + " (" + actividad.getLugar() + ")";
            tareaTitulos.add(info);
        }

        // Usamos el ArrayAdapter simple (android.R.layout.simple_list_item_1)
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1, // Layout simple predefinido por Android
                tareaTitulos
        );

        // Conectar el adaptador al ListView
        listViewTareas.setAdapter(adapter);
    }
}