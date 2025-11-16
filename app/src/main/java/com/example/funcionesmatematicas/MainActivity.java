package com.example.funcionesmatematicas;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {


    //Declarar las variables a utilizar en JAVA
    EditText num1,num2;
    Button boton_suma,boton_resta,boton_mult,boton_div;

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

        //Voy a traer los elementos de XML a JAVA
        num1 = (EditText) findViewById(R.id.edit_n1);
        num2 = (EditText) findViewById(R.id.edit_n2);
        boton_suma = (Button) findViewById(R.id.btn_sumar);
        boton_resta = (Button) findViewById(R.id.btn_restar);
        boton_mult = (Button) findViewById(R.id.btn_multiplicar);
        boton_div = (Button) findViewById(R.id.btn_dividir);

        //Boton suma escucha las peticiones para sumar
        boton_suma.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double numero1 = Double.parseDouble(num1 .getText().toString()) ;
                double numero2 = Double.parseDouble(num2.getText().toString());
                double resultado= numero1 + numero2 ;

                Intent intent = new Intent(MainActivity.this, SecondActivity.class);
                intent.putExtra("resultado", resultado );

                startActivity(intent );

            }
        });
        //Boton resta escucha las peticiones para restar

        boton_resta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double numero1 = Double.parseDouble(num1 .getText().toString()) ;
                double numero2 = Double.parseDouble(num2.getText().toString());
                double resultado= numero1 - numero2 ;

                Intent intent = new Intent(MainActivity.this, SecondActivity.class);
                intent.putExtra("resultado", resultado );
                startActivity(intent );



            }
        });

        //Boton multiplicar escucha las peticiones para multiplicar

        boton_mult.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double numero1 = Double.parseDouble(num1 .getText().toString()) ;
                double numero2 = Double.parseDouble(num2.getText().toString());
                double resultado= numero1 * numero2 ;

                Intent intent = new Intent(MainActivity.this, SecondActivity.class);
                intent.putExtra("resultado", resultado );
                startActivity(intent );



            }
        });

        //Boton Dividir escucha las peticiones para Dividir

        boton_div.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double numero1 = Double.parseDouble(num1 .getText().toString()) ;
                double numero2 = Double.parseDouble(num2.getText().toString());
                double resultado= numero1 / numero2 ;

                Intent intent = new Intent(MainActivity.this, SecondActivity.class);
                intent.putExtra( "resultado", resultado );
                startActivity(intent );



            }
        });

    }


    }

