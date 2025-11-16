package com.example.funcionesmatematicas;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.content.Intent;
import android.widget.TextView;


public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);

        TextView tvResultado = findViewById(R.id.resultado);

        // Obtener el Intent que inició esta actividad
        Intent intent = getIntent();

        // Recuperar el dato Double usando la misma clave ("resultado")
        // Se usa 0.0 como valor por defecto por si no se encuentra el extra
        double resultadoObtenido = intent.getDoubleExtra("resultado", 0.0);

        // Mostrar el resultado en el TextView
        tvResultado.setText("El resultado es: " + resultadoObtenido);


    }
}

