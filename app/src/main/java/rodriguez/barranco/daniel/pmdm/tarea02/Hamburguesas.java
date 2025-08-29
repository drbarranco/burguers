package rodriguez.barranco.daniel.pmdm.tarea02;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class Hamburguesas extends AppCompatActivity {

    private Integer cantSimple ;
    private Integer cantCompleta ;
    private Integer cantEspecial ;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hamburguesas);

        cantSimple = 0;
        cantCompleta = 0;
        cantEspecial = 0;
    }
    public void abrirBebidas(View vista) {
        TextView ets = findViewById(R.id.cantidadSimple);
        TextView etc = findViewById(R.id.cantidadCompleta);
        TextView ete = findViewById(R.id.cantidadEspecial);
        TextView txt = findViewById(R.id.precioSimple);
        TextView txtc = findViewById(R.id.precioCompleta);
        TextView txte = findViewById(R.id.precioEspecial);
        

        if (ets.getText().toString().isEmpty() && etc.getText().toString().isEmpty() && ete.getText().toString().isEmpty()) {
            Toast toast = Toast.makeText(this, "Seleccione algún producto", Toast.LENGTH_LONG);
            toast.setGravity(Gravity.CENTER, 0, 0);
            toast.show();
        } else {
            try{
                Pedido.cantidadSimple = cantSimple;
                Pedido.cantidadCompleta = cantCompleta;
                Pedido.cantidadEspecial = cantEspecial;
                Pedido.precioSimple = Double.parseDouble(txt.getText().toString());
                Pedido.precioCompleta = Double.parseDouble(txtc.getText().toString());
                Pedido.precioEspecial = Double.parseDouble(txte.getText().toString());
                Pedido.veganoSimple= ((CheckBox) findViewById(R.id.chVeganoSimple)).isChecked();
                Pedido.veganoCompleta= ((CheckBox) findViewById(R.id.chVeganoCompleta)).isChecked();
                Pedido.veganoEspecial= ((CheckBox) findViewById(R.id.chVeganoEspecial)).isChecked();
            }catch (NumberFormatException ex){
                System.out.println(ex.getMessage());
            }catch(Exception e){
                System.out.println(e.getMessage());
            }
            Intent intent = new Intent(this, Bebidas.class);
            startActivity(intent);
        }
    }
    public void abrirRegistro(View vista){
        Intent intencion=new Intent(this,Registro.class);
        startActivity(intencion);


    }
    public void limpiarHamburguesas(View vista){
        cantSimple = 0;
        cantCompleta = 0;
        cantEspecial = 0;
        ((TextView) findViewById(R.id.cantidadSimple)).setText("");
        ((TextView) findViewById(R.id.cantidadCompleta)).setText("");
        ((TextView) findViewById(R.id.cantidadEspecial)).setText("");

    }

    public void sumaSimple(View vista){

        TextView texto= findViewById(R.id.cantidadSimple);
        cantSimple++;
        texto.setText(cantSimple.toString());

    }
    public void sumaCompleta(View vista){
        TextView texto= findViewById(R.id.cantidadCompleta);
        cantCompleta++;
        texto.setText(cantCompleta.toString());

    }

    public void sumaEspecial(View vista){
        TextView texto= findViewById(R.id.cantidadEspecial);
        cantEspecial++;
        texto.setText(cantEspecial.toString());

    }
}