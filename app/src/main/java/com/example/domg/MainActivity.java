package com.example.domg;

import android.os.Bundle;
import android.os.PersistableBundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private TextView lpolubien;
    private Button polub;
    private Button usun;
    private int liczba;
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

        lpolubien = findViewById(R.id.lpolubien);
        polub = findViewById(R.id.polub);
        usun = findViewById(R.id.usun);
        if(savedInstanceState != null){
            liczba = savedInstanceState.getInt("liczba");
            lpolubien.setText(String.valueOf(liczba));
        }
       polub.setOnClickListener(
               new View.OnClickListener() {
                   @Override
                   public void onClick(View view) {
                       liczba++;
                       lpolubien.setText("Liczba polubień: "+liczba);
                   }
               }
       );
       usun.setOnClickListener(
               new View.OnClickListener() {
                   @Override
                   public void onClick(View view) {
                       if(liczba > 0) {
                           liczba--;
                           lpolubien.setText("Liczba polubień: " + liczba);
                       }
                   }
               }
       );

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("LICZBA" , liczba);
    }
}