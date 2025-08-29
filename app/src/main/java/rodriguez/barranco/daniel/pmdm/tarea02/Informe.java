package rodriguez.barranco.daniel.pmdm.tarea02;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAccessor;
import java.util.Date;
import java.util.Locale;

public class Informe extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_informe);
        TextView txtFecha= findViewById(R.id.fechaInforme);
        LocalDateTime fechaHora = null;


        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
             String fecha = Locale.getDefault().getLanguage().equals("es")?"Fecha y hora del pedido":"Order date and time";
             DateTimeFormatter formato=DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
             fechaHora=LocalDateTime.now();
             txtFecha.setText(String.format("%s \n %s ",fecha, fechaHora.format(formato)));

        }
        Pedido pedido =new Pedido();
        TextView tx= findViewById(R.id.textoInforme);
            tx.setText(pedido.toString());


    }
    public void abrirMain(View vista){
        Intent intent=new Intent(this,MainActivity.class);
        startActivity(intent);

    }


}