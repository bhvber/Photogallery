package com.example.photogallery;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class PhotoViewActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_photo_view);

        Button btnBack = findViewById(R.id.btnBack);
        Button btnEdit = findViewById(R.id.btnEdit);
        Button btnDelete = findViewById(R.id.btnDelete);

        btnBack.setOnClickListener(v -> finish());
        btnEdit.setOnClickListener(v ->
                startActivity(new Intent(this, EditorActivity.class)));
        btnDelete.setOnClickListener(v -> {
            Toast.makeText(this, "Фото перемещено в корзину", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}