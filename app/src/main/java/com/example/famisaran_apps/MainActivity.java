package com.example.famisaran_apps;

import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Collections;

public class MainActivity extends AppCompatActivity {

    GridLayout gridLayout;
    Button shuffleButton;
    ArrayList<Integer> numbers;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        gridLayout = findViewById(R.id.gridLayout);
        shuffleButton = findViewById(R.id.shuffleButton);

        // Initialize numbers for tiles (1-8 + empty 0)
        numbers = new ArrayList<>();
        for (int i = 1; i <= 8; i++) {
            numbers.add(i);
        }
        numbers.add(0); // empty tile

        setupGrid();

        // Shuffle button listener
        shuffleButton.setOnClickListener(v -> {
            Collections.shuffle(numbers);
            setupGrid();
        });
    }

    private void setupGrid() {
        gridLayout.removeAllViews();

        int[] colors = {
                0xFFE57373, // red
                0xFF81C784, // green
                0xFF64B5F6, // blue
                0xFFFFD54F, // yellow
                0xFFBA68C8, // purple
                0xFFFF8A65, // orange
                0xFF4DD0E1, // cyan
                0xFFA1887F  // brown
        };

        for (int i = 0; i < numbers.size(); i++) {
            TextView tile = new TextView(this);
            tile.setTextSize(32);
            tile.setWidth(200);
            tile.setHeight(200);
            tile.setGravity(Gravity.CENTER);

            int value = numbers.get(i);
            tile.setText(value == 0 ? "" : String.valueOf(value));

            // Set tile color
            if (value != 0) {
                tile.setBackgroundColor(colors[value - 1]);
                tile.setTextColor(0xFFFFFFFF); // white text
            } else {
                tile.setBackgroundColor(0xFFBDBDBD); // gray for empty
            }

            final int index = i;
            tile.setOnClickListener(v -> moveTile(index));

            gridLayout.addView(tile);
        }
    }

    private void moveTile(int index) {
        int emptyIndex = numbers.indexOf(0);

        if (isAdjacent(index, emptyIndex)) {
            Collections.swap(numbers, index, emptyIndex);
            setupGrid();

            if (isSolved()) {
                Toast.makeText(this, "You solved the puzzle!", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private boolean isAdjacent(int index1, int index2) {
        int row1 = index1 / 3;
        int col1 = index1 % 3;
        int row2 = index2 / 3;
        int col2 = index2 % 3;

        return (row1 == row2 && Math.abs(col1 - col2) == 1) ||
                (col1 == col2 && Math.abs(row1 - row2) == 1);
    }

    private boolean isSolved() {
        for (int i = 0; i < 8; i++) {
            if (numbers.get(i) != i + 1) return false;
        }
        return numbers.get(8) == 0;
    }
}