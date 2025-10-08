package com.example.zad10;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.net.Uri;



public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button openBrowserButton = findViewById(R.id.openBrowserButton);

        openBrowserButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Adres strony internetowej
                String url = "https://www.google.com";

                // 1. Stworzenie intencji niejawnej
                // Podajemy akcję (ACTION_VIEW) i dane (adres URI)
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));

                // 2. Uruchomienie Aktywności (system znajdzie przeglądarkę)
                startActivity(intent);
            }
        });
        Button openSecondActivityButton = findViewById(R.id.openSecondActivityButton);

        openSecondActivityButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 1. Stworzenie intencji jawnej
                // Podajemy kontekst (this) i klasę docelowej Aktywności
                Intent intent = new Intent(MainActivity.this, SecondActivity.class);

                // 2. Uruchomienie Aktywności
                startActivity(intent);
            }
        });
        Button openCallButton = findViewById(R.id.openCallButton);

        openCallButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_DIAL).setData(Uri.parse("tel:123456789"));
                startActivity(intent);
            }
        });
        Button openMapButton = findViewById(R.id.openMapButton);

        openMapButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_VIEW)
                        .setData(Uri.parse("geo:52.2318,21.0060"));
                startActivity(intent);
            }
        });
        Button openEmailButton = findViewById(R.id.openEmailButton);

        openEmailButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_SENDTO).setData(Uri.parse("mailto:test@example.com"));
                startActivity(intent);
            }
        });
        Button openGaleryButton = findViewById(R.id.openGaleryButton);

        openGaleryButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_VIEW).setDataAndType(Uri.parse(""), "image/*");
                startActivity(intent);
            }
        });
    }
}