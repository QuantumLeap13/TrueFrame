package com.example.trueframe;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.google.android.material.button.MaterialButton;
import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Sets the interesting UI we created in the XML
        setContentView(R.layout.activity_home);

        MaterialButton btnOpenScanner = findViewById(R.id.btnOpenScanner);

        btnOpenScanner.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 1. Tactile Animation: Button shrinks slightly then pops back
                v.animate()
                        .scaleX(0.92f)
                        .scaleY(0.92f)
                        .setDuration(100)
                        .withEndAction(() -> {
                            v.animate()
                                    .scaleX(1.0f)
                                    .scaleY(1.0f)
                                    .setDuration(100)
                                    .withEndAction(() -> {

                                        // 2. Navigate to the Camera Screen (MainActivity)
                                        Intent intent = new Intent(HomeActivity.this, MainActivity.class);
                                        startActivity(intent);

                                        // 3. Optional: Add a fade transition between screens
                                        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);

                                    }).start();
                        }).start();
            }
        });
    }
}