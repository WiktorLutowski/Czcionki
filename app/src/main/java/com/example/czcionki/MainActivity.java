package com.example.czcionki;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private Button btn;
    private TextView quotesTextView;
    private TextView sizeTextView;
    private SeekBar sldier;
    private String[] quotes = {"Dzień dobry", "Good morning",  "Buenos dias"};
    int quotesIndex = 0;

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

        btn = findViewById(R.id.buttonId);
        quotesTextView = findViewById(R.id.quotes);
        sldier = findViewById(R.id.slider);
        sizeTextView = findViewById(R.id.sizeTV);

        quotesTextView.setText(quotes[quotesIndex]);

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                quotesIndex++;

                if(quotesIndex == 3)
                    quotesIndex = 0;

                quotesTextView.setText(quotes[quotesIndex]);
            }
        });

        sldier.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                quotesTextView.setTextSize(progress);
                sizeTextView.setText("Rozmiar: " + progress);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });
    }
}