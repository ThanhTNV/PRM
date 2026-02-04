package com.example.prm292_test;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;

import java.util.UUID;

public class DetailActivity extends AppCompatActivity {

    public static final String EXTRA_TOURIST_SPOT = "extra_tourist_spot";
    public static final String EXTRA_POSITION = "extra_position";
    public static final String EXTRA_ACTION = "extra_action"; // "ADD", "EDIT", "DELETE"

    public static final String ACTION_ADD = "ADD";
    public static final String ACTION_EDIT = "EDIT";
    public static final String ACTION_DELETE = "DELETE";

    private TextInputEditText etName, etLocation, etDescription;

    private Button btnSave, btnDelete, btnBack;
    private TouristSpot currentSpot;
    private int position = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        etName = findViewById(R.id.etName);
        etLocation = findViewById(R.id.etLocation);
        etDescription = findViewById(R.id.etDescription);

        btnSave = findViewById(R.id.btnSave);
        btnDelete = findViewById(R.id.btnDelete);
        btnBack = findViewById(R.id.btnBack);

        if (getIntent().hasExtra(EXTRA_TOURIST_SPOT)) {
            // Edit/View Mode
            currentSpot = getIntent().getParcelableExtra(EXTRA_TOURIST_SPOT);
            position = getIntent().getIntExtra(EXTRA_POSITION, -1);
            populateFields(currentSpot);
            btnDelete.setVisibility(View.VISIBLE);
            setTitle("Edit Tourist Spot");
        } else {
            // Add Mode
            setTitle("Add Tourist Spot");
            btnDelete.setVisibility(View.GONE);
        }

        btnSave.setOnClickListener(v -> saveTouristSpot());
        btnDelete.setOnClickListener(v -> deleteTouristSpot());
        btnBack.setOnClickListener(v -> finish());
    }

    private void populateFields(TouristSpot spot) {
        etName.setText(spot.getName());
        etLocation.setText(spot.getLocation());
        etDescription.setText(spot.getDescription());

    }

    private void saveTouristSpot() {
        String name = etName.getText().toString().trim();
        String location = etLocation.getText().toString().trim();
        String description = etDescription.getText().toString().trim();

        if (name.isEmpty() || location.isEmpty()) {
            Toast.makeText(this, "Name and Location are required", Toast.LENGTH_SHORT).show();
            return;
        }

        // Determine Action
        String action = (currentSpot == null) ? ACTION_ADD : ACTION_EDIT;

        // Create or Update Object
        if (currentSpot == null) {
            // New Spot
            currentSpot = new TouristSpot(
                UUID.randomUUID().toString(),
                name,
                description,
                location,
                R.drawable.ic_launcher_background // Default image for new items
            );
        } else {
            // Update existing
            currentSpot.setName(name);
            currentSpot.setLocation(location);
            currentSpot.setDescription(description);
        }

        Intent resultIntent = new Intent();
        resultIntent.putExtra(EXTRA_TOURIST_SPOT, currentSpot);
        resultIntent.putExtra(EXTRA_POSITION, position);
        resultIntent.putExtra(EXTRA_ACTION, action);
        setResult(RESULT_OK, resultIntent);
        finish();
    }

    private void deleteTouristSpot() {
        if (currentSpot != null) {
            Intent resultIntent = new Intent();
            resultIntent.putExtra(EXTRA_POSITION, position);
            resultIntent.putExtra(EXTRA_ACTION, ACTION_DELETE);
            setResult(RESULT_OK, resultIntent);
            finish();
        }
    }
}
