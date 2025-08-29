package rodriguez.barranco.daniel.pmdm.tarea02;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (Locale.getDefault().getLanguage().equals("en")) {
            setContentView(R.layout.activity_main2);
        } else {
            setContentView(R.layout.activity_main);
        }

    }

    @Override
    public boolean onCreateOptionsMenu(Menu menuPrincipal) {
        getMenuInflater().inflate(R.menu.menu_principal, menuPrincipal);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem opcion) {
        int id = opcion.getItemId();
        if (id == R.id.acercaDe) {
            Intent intent = new Intent(this, Acerca.class);
            startActivity(intent);
        }
        if (id == R.id.ayuda) {
            Intent intent = new Intent(this, Ayuda.class);
            startActivity(intent);
        }
        return super.onOptionsItemSelected(opcion);

    }

    public void abrirRegistro(View vista) {

        Intent intencion = new Intent(this, Registro.class);
        startActivity(intencion);

    }

}