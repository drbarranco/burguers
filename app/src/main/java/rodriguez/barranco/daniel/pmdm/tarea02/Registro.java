package rodriguez.barranco.daniel.pmdm.tarea02;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Locale;

public class Registro extends AppCompatActivity {
    TextView txtDireccion;
    Spinner spEntrega;
    boolean entregaSeleccionada;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro);
        txtDireccion= findViewById(R.id.direccion);
        String[] arraySpinnerEsp = new String[] {"Modo de entrega","A domicilio", "Establecimiento"};
        String[] arraySpinnerIng = new String[] {"Delivery mode","At home","Establishment"};
        spEntrega = findViewById(R.id.entrega);
        entregaSeleccionada=false;
        if(Locale.getDefault().getLanguage().equals("es")){
            ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, arraySpinnerEsp);
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            spEntrega.setAdapter(adapter);
        }
        else{
            ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, arraySpinnerIng);
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            spEntrega.setAdapter(adapter);
        }
            spEntrega.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {

                if (i == 1){
                    txtDireccion.setVisibility(View.VISIBLE);
                    Pedido.informeEntrega= (Locale.getDefault().getLanguage().equals("es"))?"A domicilio":"At home";
                    entregaSeleccionada=true;

                }else if (i==2){
                    txtDireccion.setVisibility(View.INVISIBLE);
                    Pedido.informeEntrega= (Locale.getDefault().getLanguage().equals("es"))?"Recoger en establecimiento":"Establishment";
                    entregaSeleccionada=true;
                }else if (i==0){
                    entregaSeleccionada=false;
                    txtDireccion.setVisibility(View.INVISIBLE);

                }

            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });

    }

    public void abrirMain(View vista){
        Intent intent=new Intent(this,MainActivity.class);
        startActivity(intent);

    }

    public void abrirHamburguesas(View vista) {

        EditText txtTelefono = findViewById(R.id.tefefono);
        EditText txtNombre = findViewById(R.id.nombre);
        Pedido.informeNombre = txtNombre.getText().toString();
        Pedido.informeTelefono = txtTelefono.getText().toString();
        Pedido.informeDireccion = txtDireccion.getText().toString();
        if (!txtNombre.getText().toString().isEmpty() && !txtTelefono.getText().toString().isEmpty() &&
                (entregaSeleccionada && !txtDireccion.getText().toString().isEmpty())) {
            Intent intent = new Intent(this, Hamburguesas.class);
            startActivity(intent);
        } else if (entregaSeleccionada && txtDireccion.getVisibility() == View.INVISIBLE) {
            Intent intent = new Intent(this, Hamburguesas.class);
            startActivity(intent);

        } else {
            Toast toast = Toast.makeText(Registro.this, "Datos incompletos", Toast.LENGTH_LONG);
            toast.setGravity(Gravity.CENTER, 0, 0);
            toast.show();

        }
    }
    public void limpiarRegistro(View vista){
        ((EditText)findViewById(R.id.tefefono)).setText("");
        ((EditText)findViewById(R.id.direccion)).setText("");
        ((EditText)findViewById(R.id.nombre)).setText("");

    }

}