package rodriguez.barranco.daniel.pmdm.tarea02;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class Acerca extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_acerca);
    }
    public void abrirMain(View vista){
        Intent intent=new Intent(this,MainActivity.class);
        startActivity(intent);
    }
}