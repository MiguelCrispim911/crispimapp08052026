package com.example.crispimapp;

import android.annotation.SuppressLint;
import android.view.View;
import android.widget.Button;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivityCalculadora extends AppCompatActivity {

    private Button b1, b2,b3,b4,b5,b6,b7,b8,b9,b0,bMas,bMenos,bMultiplicar,bDividir,bComa,bIgual, bbc, bac, bm, brm;

    EditText caja;

    public String cadena="";
    double numero1 = 0;
    double numero2 = 0;
    String operador = "";
    boolean esperandoSegundoNumero = false;
    double memoria = 0;
    boolean hayMemoria = false;
    boolean nuevoNumero = false;
    boolean resultadoMostrado = false; // CAMBIO: saber si se acaba de mostrar resultado

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_calculadora);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.vistaprincipal), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        b9 = findViewById(R.id.button9);
        b8 = findViewById(R.id.button8);
        b7 = findViewById(R.id.button7);
        b6 = findViewById(R.id.button6);
        b5 = findViewById(R.id.button5);
        b4 = findViewById(R.id.button4);
        b3 = findViewById(R.id.button3);
        b2 = findViewById(R.id.button2);
        b1 = findViewById(R.id.button1);
        b0 = findViewById(R.id.button0);

        bbc = findViewById(R.id.buttonBorrar);
        bac = findViewById(R.id.buttonborrartodo);
        bm = findViewById(R.id.buttonMemoria);
        brm = findViewById(R.id.buttonRecuperarMem);

        bMas = findViewById(R.id.buttonMas);
        bMenos = findViewById(R.id.buttonMenos);
        bMultiplicar = findViewById(R.id.buttonMultiplicar);
        bDividir = findViewById(R.id.buttonDividir);

        bComa = findViewById(R.id.buttonComa);

        caja=findViewById(R.id.caja);
    }

    public void punto(View v){

        if(resultadoMostrado){
            cadena = "0";
            resultadoMostrado = false;
        }

        if(nuevoNumero){
            cadena = "0";
            nuevoNumero = false;
        }

        if (!cadena.contains(".")) {
            if(cadena.equals("") || cadena.equals("-")){
                cadena += "0.";
            } else {
                cadena += ".";
            }
        }

        visualizar();
    }

    public void borrar(View v){

        if(cadena.length() > 0){
            cadena = cadena.substring(0, cadena.length()-1);
            visualizar();
            return;
        }

        if(esperandoSegundoNumero){
            operador = "";
            esperandoSegundoNumero = false;

            cadena = String.valueOf(numero1);

            if(numero1 == (int)numero1){
                cadena = String.valueOf((int)numero1);
            }

            visualizar();
            return;
        }
    }


    public void agregarNumero(String n){

        if(resultadoMostrado){
            cadena = "";
            resultadoMostrado = false;
        }

        if(nuevoNumero){
            cadena = "";
            nuevoNumero = false;
        }

        cadena = cadena + n;
        visualizar();
    }

    public void t9(View v){ agregarNumero("9"); }
    public void t8(View v){ agregarNumero("8"); }
    public void t7(View v){ agregarNumero("7"); }
    public void t6(View v){ agregarNumero("6"); }
    public void t5(View v){ agregarNumero("5"); }
    public void t4(View v){ agregarNumero("4"); }
    public void t3(View v){ agregarNumero("3"); }
    public void t2(View v){ agregarNumero("2"); }
    public void t1(View v){ agregarNumero("1"); }
    public void t0(View v){ agregarNumero("0"); }

    public void visualizar(){
        caja.setText(cadena);
    }

    public void operar(String op) {

        if (cadena.equals("")) {


            if (esperandoSegundoNumero) {
                operador = op;
                return;
            }


            if (op.equals("-")) {
                cadena = "-";
                visualizar();
            }

            return;
        }

        if (esperandoSegundoNumero && !cadena.equals("")) {

            numero2 = Double.parseDouble(cadena);

            switch (operador) {
                case "+": numero1 = numero1 + numero2; break;
                case "-": numero1 = numero1 - numero2; break;
                case "*": numero1 = numero1 * numero2; break;
                case "/":
                    if (numero2 == 0) {
                        cadena = "Error";
                        visualizar();
                        operador = "";
                        esperandoSegundoNumero = false;
                        resultadoMostrado = true;
                        return;
                    }
                    numero1 = numero1 / numero2;
                    break;
            }

            if(numero1 == (int)numero1){
                cadena = String.valueOf((int)numero1);
            } else {
                cadena = String.valueOf(numero1);
            }

            operador = op;
            nuevoNumero = true;
            visualizar();

            return;
        }

        numero1 = Double.parseDouble(cadena);
        operador = op;
        esperandoSegundoNumero = true;
        cadena = "";
    }

    public void igual(View v) {

        if (cadena.equals("") || operador.equals("")) {
            return;
        }

        numero2 = Double.parseDouble(cadena);

        double resultado = 0;

        switch (operador) {

            case "+":
                resultado = numero1 + numero2;
                break;

            case "-":
                resultado = numero1 - numero2;
                break;

            case "*":
                resultado = numero1 * numero2;
                break;

            case "/":

                if (numero2 == 0) {
                    Toast.makeText(this, "No se puede dividir por 0", Toast.LENGTH_SHORT).show();

                    cadena = "Error";
                    visualizar();

                    operador = "";
                    esperandoSegundoNumero = false;
                    resultadoMostrado = true;

                    return;
                }

                resultado = numero1 / numero2;
                break;


        }

        
        if(resultado == (int) resultado){
            cadena = String.valueOf((int)resultado);
        }else{
            cadena = String.valueOf(resultado);
        }

        visualizar();

        operador = "";
        esperandoSegundoNumero = false;

        resultadoMostrado = true;
    }

    public void borrarTodo(View v){
        cadena = "";
        numero1 = 0;
        numero2 = 0;
        operador = "";
        esperandoSegundoNumero = false;
        resultadoMostrado = false;

        visualizar();
    }

    public void guardarMemoria(View v){
        if(!cadena.equals("")){
            memoria = Double.parseDouble(cadena);
            hayMemoria = true;

            String texto;

            if(memoria == (int)memoria){
                texto = String.valueOf((int)memoria);
            } else {
                texto = String.valueOf(memoria);
            }

            Toast.makeText(this, "Guardado en memoria: " + texto, Toast.LENGTH_SHORT).show();

        } else {
            Toast.makeText(this, "No hay número para guardar", Toast.LENGTH_SHORT).show();
        }
    }

    public void recuperarMemoria(View v){
        if(hayMemoria){

            if(memoria == (int)memoria){
                cadena = String.valueOf((int)memoria);
            } else {
                cadena = String.valueOf(memoria);
            }

            visualizar();

        } else {
            Toast.makeText(this, "No hay valor en memoria", Toast.LENGTH_SHORT).show();
        }
    }

    public void mas(View v){
        operar("+");
    }

    public void menos(View v){
        operar("-");
    }

    public void multiplicar(View v){
        operar("*");
    }

    public void dividir(View v){
        operar("/");
    }

    public void volverMPrincipal(View v) { finish(); }



}
