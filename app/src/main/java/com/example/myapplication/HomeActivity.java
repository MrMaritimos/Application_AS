package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {





Button btnVoltar;



    /*
   voltar.setOnClickListener( v -> {
        Intent intent = new Intent(HomeActivity.this, MainActivity.class)
        startActivity(intent);
    });

*/
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.home); // você vai criar esse layout
        TextView Frases = findViewById(R.id.txtFrase);
        Button btFrases = findViewById(R.id.btnFrase);
        ImageView img = findViewById(R.id.img);
        btnVoltar = findViewById(R.id.btnVoltar);

        btnVoltar.setOnClickListener( v -> onBackPressed());
        int [] imagens = {
                R.drawable.img1,
                R.drawable.img2
        };

        String[] frases;
        frases = new  String[]{
                "Frase 1",
                "Frase 2"
        };

        btFrases.setOnClickListener(v -> {
            int numero = (int) (Math.random() * frases.length);
            Frases.setText(frases[numero]);
            img.setImageResource(imagens[numero]);

        });
    }
}
