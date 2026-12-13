package com.example.czerwiec22zp1;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private int likesCount = 0;
    private TextView tvLikes;
    private TextView tvTitle;
    private TextView tvDescription;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvTitle = findViewById(R.id.tvTitle);
        tvLikes = findViewById(R.id.tvLikes);
        tvDescription = findViewById(R.id.tvDescription);

        Button btnLike = findViewById(R.id.btnLike);
        Button btnDislike = findViewById(R.id.btnDislike);
        Button btnSave = findViewById(R.id.btnSave);

        updateLikesLabel();

        btnLike.setOnClickListener(v -> {
            likesCount++;
            updateLikesLabel();
        });

        btnDislike.setOnClickListener(v -> {
            if (likesCount > 0) {
                likesCount--;
                updateLikesLabel();
            }
        });

        btnSave.setOnClickListener(v -> {
            Toast.makeText(this, "Zapisano ofertę i otwarto udostępnianie", Toast.LENGTH_SHORT).show();
            shareOffer();
        });
    }

    private void updateLikesLabel() {
        tvLikes.setText(likesCount + " polubień");
    }

    private void shareOffer() {
        String shareText = tvTitle.getText().toString()
                + "\n" + tvLikes.getText().toString()
                + "\n" + tvDescription.getText().toString();

        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_SUBJECT, tvTitle.getText().toString());
        shareIntent.putExtra(Intent.EXTRA_TEXT, shareText);

        startActivity(Intent.createChooser(shareIntent, "Udostępnij ofertę"));
    }
}