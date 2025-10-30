package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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


        // Referenciando os elementos da interface
        EditText Usuario = findViewById(R.id.txtUsuario);
        EditText Senha = findViewById(R.id.txtSenha);
        Button app = findViewById(R.id.btnApp);

        //Definindo ação ao clicar no botão

        app.setOnClickListener(v -> {
            String usuario=Usuario.getText().toString();
            String senha=Senha.getText().toString();

            if((usuario.equals("a")) && (senha.equals("b"))){

                //ABRIR NOVA VISUALIZAÇAO
                Intent intent = new Intent(MainActivity.this, HomeActivity.class);
                startActivity(intent);


            } else{
                Toast.makeText(MainActivity.this,"Usuário ou senha incorretos", Toast.LENGTH_SHORT).show();
            }

        });
    }
}