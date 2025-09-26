package com.example.e_book;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.snackbar.Snackbar;

import java.util.List;
import java.util.Objects;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    Toolbar toolbar;
    Button button;
    TextView textView;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        toolbar = findViewById(R.id.titleTB);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle(R.string.title);

        button = findViewById(R.id.loadBTN);
        button.setOnClickListener(this);

        textView = findViewById(R.id.loadTextTV);
    }

    database database = new database();

    public static List<String> loadBook() {
        List<String> tales = List.of(new database().text.split(" "));
        return tales;
    }

    @Override
    public void onClick(View v) {
        List<String> book = loadBook();
        if (database.text.isEmpty() || database.nameTale.isEmpty()) return;
        if (v.getId() == R.id.loadBTN) {
            textView.setText("");
            for (String word: book) {
                textView.append(word + '\r');
            }
            Objects.requireNonNull(getSupportActionBar()).setSubtitle(database.nameTale);
            Snackbar snackbar = Snackbar.make(v, "Загружен рассказ " + database.nameTale, Snackbar.LENGTH_LONG)
                    .setAction("Очистить", view -> {
                        textView.setText("");
                        Objects.requireNonNull(getSupportActionBar()).setSubtitle(null);
                        Snackbar.make(v, "Экран очищен", Snackbar.LENGTH_LONG).show();
            });
            snackbar.show();
        }
    }
}