package rodriguez.barranco.daniel.pmdm.tarea02;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

public class Bebidas extends AppCompatActivity {
    private Integer cantCola;
    private Integer cantCerveza;
    private Integer cantNestea;
    private Integer cantFanta;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bebidas);
        cantCola=0;
        cantCerveza=0;
        cantNestea=0;
        cantFanta=0;
    }
    public void sumaCola(View vista){

        TextView texto= findViewById(R.id.cantidadCola);
        cantCola++;
        texto.setText(cantCola.toString());


    }
    public void sumaCerveza(View vista){

        TextView texto= findViewById(R.id.cantidadCerveza);
        cantCerveza++;
        texto.setText(cantCerveza.toString());


    }
    public void sumaNestea(View vista){

        TextView texto= findViewById(R.id.cantidadNestea);
        cantNestea++;
        texto.setText(cantNestea.toString());


    }
    public void sumaFanta(View vista){

        TextView texto= findViewById(R.id.cantidadFanta);
        cantFanta++;
        texto.setText(cantFanta.toString());


    }
    public void limpiarBebidas(View viste){
        cantCola = 0;
        cantCerveza = 0;
        cantNestea = 0;
        cantFanta=0;
        ((TextView) findViewById(R.id.cantidadCola)).setText("");
        ((TextView) findViewById(R.id.cantidadCerveza)).setText("");
        ((TextView) findViewById(R.id.cantidadNestea)).setText("");
        ((TextView) findViewById(R.id.cantidadFanta)).setText("");
    }
    public void abrirHamburguesas(View vista){
        Intent intent=new Intent(this,Hamburguesas.class);
        startActivity(intent);
    }
    public void abrirResumen(View vista){
        try {
            TextView txt = findViewById(R.id.precioCola);
            TextView txtc = findViewById(R.id.precioCerveza);
            TextView txtn = findViewById(R.id.precioNestea);
            TextView txtf = findViewById(R.id.precioFanta);
            Pedido.precioCola = Double.parseDouble(txt.getText().toString());
            Pedido.precioCerveza = Double.parseDouble(txtc.getText().toString());
            Pedido.precioNestea = Double.parseDouble(txtn.getText().toString());
            Pedido.precioFanta = Double.parseDouble(txtf.getText().toString());
            Pedido.cantidadCola=cantCola;
            Pedido.cantidadCerveza=cantCerveza;
            Pedido.cantidadNestea=cantNestea;
            Pedido.cantidadFanta=cantFanta;
        }catch(NumberFormatException ex){
            System.out.println(ex.getMessage());
        }catch(Exception e){
        System.out.println(e.getMessage());
        }

        Intent intent = new Intent(this, Informe.class);
        startActivity(intent);
    }

}