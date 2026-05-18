package com.example.cardview;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Buttons ko XML design ke IDs ke sath connect karna
        Button btnPizza = findViewById(R.id.btnOrderPizza);
        Button btnBurger = findViewById(R.id.btnOrderBurger);
        Button btnSandwich = findViewById(R.id.btnOrderSandwich);

        // 2. Pizza Button par click karne ka action (Toast Message)
        btnPizza.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Your Delicious Pizza has been ordered!", Toast.LENGTH_SHORT).show();
            }
        });

        // 3. Burger Button par click karne ka action (Toast Message)
        btnBurger.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Your Crispy Burger has been ordered!", Toast.LENGTH_SHORT).show();
            }
        });

        // 4. Sandwich Button par click karne ka action (Toast Message)
        btnSandwich.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Your Club Sandwich has been ordered!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}