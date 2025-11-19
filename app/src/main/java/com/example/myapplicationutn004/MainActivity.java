package com.example.myapplicationutn004;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText txtUsuario, txtClave;
    Switch swGuardarCredenciales;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //instaciamiento de las variables obeto para acceder a los elementos visuales(views)
        txtUsuario = findViewById(R.id.txtUsuario);
        txtClave = findViewById(R.id.txtClave);
        swGuardarCredenciales = findViewById(R.id.swReecordarCredenciales);
    }
    public void cmdAceptar_onClick(View v) {
        // acceder a las propiedades de los elemntos visuales
        String usuario = txtUsuario.getText().toString();
        String clave = txtClave.getText().toString();

        //comparar los valores contra un reositorio de autenticacion
        if (usuario.equals ("admin") && clave.equals( "1234")) {
            Toast.makeText(this,"Acceso Permitido !! ", Toast.LENGTH_SHORT).show();
            boolean guardarCredenciales = swGuardarCredenciales.isChecked();
            if(guardarCredenciales){
                Toast.makeText(this,"Credenciales se Guardan !! ", Toast.LENGTH_SHORT).show();
            }

            //invocar el segundo activity
            Intent intento = new Intent(this, tarea.class);

            //pasar datos
            intento.putExtra("usuario", usuario);
            intento.putExtra("clave", clave);
            intento.putExtra("recordarClave", guardarCredenciales);

            //iniciar la ejecución
            startActivity(intento);
        }
        else{
            Toast.makeText(this,"Credenciales equivocadas !! ", Toast.LENGTH_SHORT).show();

        }
    }

    public void cmdCancelar_onClick(View v) {
        //limpiar los campos de texto
        txtUsuario.setText("");
        txtClave.setText("");
    }

  public void swGuardarCredenciales_onClick(View v) {
        if(swGuardarCredenciales.isChecked()) {
            Toast.makeText(this, "Credenciales se Guardaran !! ", Toast.LENGTH_SHORT).show();
        }
  }
}
