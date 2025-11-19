package com.example.myapplicationutn004;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class tarea extends AppCompatActivity {
    TextView lblInformacion;
    // Campos de formulario
    EditText txtFecha, txtTitulo, txtDescripcion, txtLugar;
    // Botones
    Button btnGuardar, btnListar;

    // Declaración del objeto para manejar la base de datos
    AgendaDatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 1. Inicializar el manejador de la base de datos
        dbHelper = new AgendaDatabaseHelper(this);

        // 2. Acceder a los elementos visuales del formulario
        lblInformacion = findViewById(R.id.lblInformacion);
        txtFecha = findViewById(R.id.txtFecha);
        txtTitulo = findViewById(R.id.txtTitulo);
        txtDescripcion = findViewById(R.id.txtDescripcion);
        txtLugar = findViewById(R.id.txtLugar);
        btnGuardar = findViewById(R.id.btnGuardar);

        // 3. Lógica de bienvenida con datos del login
        Bundle datosExtras = getIntent().getExtras();
        if(datosExtras != null){
            String user = datosExtras.getString("usuario");
            lblInformacion.setText("USUARIO CONECTADO: " + user + " | REGISTRO DE ACTIVIDAD" );
        }
    }

    /**
     * Método asociado al botón "GUARDAR ACTIVIDAD" (android:onClick="cmdGuardarTarea_onClick").
     */
    public void cmdGuardarTarea_onClick(View v) {
        // 1. Validación básica de campos obligatorios
        String titulo = txtTitulo.getText().toString().trim();
        String fecha = txtFecha.getText().toString().trim();

        if (titulo.isEmpty() || fecha.isEmpty()) {
            Toast.makeText(this, "El Título y la Fecha son obligatorios.", Toast.LENGTH_LONG).show();
            return;
        }

        // 2. Crear el objeto Actividad con los datos del formulario
        Actividad nuevaActividad = new Actividad();
        nuevaActividad.setFecha(fecha);
        nuevaActividad.setTitulo(titulo);
        nuevaActividad.setDescripcion(txtDescripcion.getText().toString().trim());
        nuevaActividad.setLugar(txtLugar.getText().toString().trim());

        // Asignar el estado inicial
        nuevaActividad.setEstado("Pendiente");

        // 3. Usar el Helper para agregar la actividad
        long newRowId = dbHelper.addTarea(nuevaActividad);

        // 4. Mostrar el resultado
        if (newRowId != -1) {
            Toast.makeText(this, "Actividad registrada con éxito. ID: " + newRowId, Toast.LENGTH_LONG).show();
            // Limpiar campos después de guardar
            limpiarCampos();
        } else {
            Toast.makeText(this, "Error al registrar la actividad.", Toast.LENGTH_LONG).show();
        }
    }

    /**
     * Método asociado al botón "VER LISTADO DE TAREAS" (android:onClick="cmdVerListado_onClick").
     * Inicia la actividad ListadoActividades.
     */
    public void cmdVerListado_onClick(View v) {
        // Navegación a la pantalla de listado
        Intent intent = new Intent(this, ListadoActividades.class);
        startActivity(intent);
    }

    /**
     * Limpia los campos de entrada del formulario.
     */
    private void limpiarCampos() {
        txtFecha.setText("");
        txtTitulo.setText("");
        txtDescripcion.setText("");
        txtLugar.setText("");
    }
}