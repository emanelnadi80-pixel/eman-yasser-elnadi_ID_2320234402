package com.example.artspace;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

public class MainActivity extends Activity {

    private ImageView artworkImage;
    private TextView artworkTitle;
    private TextView artworkArtist;
    private TextView artworkCounter;
    private Button previousButton;
    private Button nextButton;

    private int currentIndex = 0;

    private final int[] images = {
            R.drawable.artwork1,
            R.drawable.artwork2,
            R.drawable.artwork3,
            R.drawable.artwork4,
            R.drawable.artwork5,
            R.drawable.artwork6
    };

    private final String[] titles = {
            "Deep Field Stellar Deaths",
            "Cosmic Light",
            "Purple Galaxy",
            "Golden Universe",
            "Green Nebula",
            "Dark Space"
    };

    private final String[] artists = {
            "Smacs Carin (2021)",
            "Unknown Artist",
            "Unknown Artist",
            "Unknown Artist",
            "Unknown Artist",
            "Unknown Artist"
    };

    private final String[] descriptions = {
            "A beautiful deep field image showing distant stars and galaxies.",

            "A cosmic artwork featuring bright blue light and stars.",

            "A colorful space artwork with purple and blue stars.",

            "A golden view of the universe filled with glowing stars.",

            "A green cosmic artwork showing the beauty of space.",

            "A mysterious dark space artwork with distant glowing stars."
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        artworkImage = findViewById(R.id.artworkImage);
        artworkTitle = findViewById(R.id.artworkTitle);
        artworkArtist = findViewById(R.id.artworkArtist);
        artworkCounter = findViewById(R.id.artworkCounter);
        previousButton = findViewById(R.id.previousButton);
        nextButton = findViewById(R.id.nextButton);

        if (savedInstanceState != null) {
            currentIndex = savedInstanceState.getInt(
                    "currentIndex", 0);
        }

        previousButton.setOnClickListener(v -> {

            if (currentIndex > 0) {
                currentIndex--;
                updateArtwork();
            }

        });

        nextButton.setOnClickListener(v -> {

            if (currentIndex < images.length - 1) {
                currentIndex++;
                updateArtwork();
            }

        });

        artworkImage.setOnClickListener(v -> {

            Intent intent = new Intent(
                    MainActivity.this,
                    ArtworkDetailsActivity.class
            );

            intent.putExtra("image", images[currentIndex]);
            intent.putExtra("title", titles[currentIndex]);
            intent.putExtra("artist", artists[currentIndex]);
            intent.putExtra("description", descriptions[currentIndex]);

            startActivity(intent);

        });

        updateArtwork();
    }

    private void updateArtwork() {

        artworkImage.setImageResource(images[currentIndex]);

        artworkTitle.setText(titles[currentIndex]);

        artworkArtist.setText(artists[currentIndex]);

        artworkCounter.setText(
                (currentIndex + 1) + " / " + images.length
        );

        previousButton.setEnabled(currentIndex > 0);

        nextButton.setEnabled(
                currentIndex < images.length - 1
        );
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {

        super.onSaveInstanceState(outState);

        outState.putInt("currentIndex", currentIndex);
    }
}