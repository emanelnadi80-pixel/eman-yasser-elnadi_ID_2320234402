package com.example.artspace;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

public class ArtworkDetailsActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_artwork_details);

        ImageView detailsImage = findViewById(R.id.detailsImage);
        TextView detailsTitle = findViewById(R.id.detailsTitle);
        TextView detailsArtist = findViewById(R.id.detailsArtist);
        TextView detailsDescription = findViewById(R.id.detailsDescription);
        Button backButton = findViewById(R.id.backButton);

        int image = getIntent().getIntExtra(
                "image", R.drawable.artwork1);

        String title = getIntent().getStringExtra("title");
        String artist = getIntent().getStringExtra("artist");
        String description = getIntent().getStringExtra("description");

        detailsImage.setImageResource(image);

        if (title != null) {
            detailsTitle.setText(title);
        }

        if (artist != null) {
            detailsArtist.setText(artist);
        }

        if (description != null) {
            detailsDescription.setText(description);
        }

        backButton.setOnClickListener(v -> finish());
    }
}