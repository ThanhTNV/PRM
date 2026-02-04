package com.example.prm292_test;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.widget.Button;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class MainActivity extends AppCompatActivity implements TouristSpotAdapter.OnItemClickListener {

    private RecyclerView recyclerView;
    private TouristSpotAdapter adapter;
    private List<TouristSpot> touristSpotList;
    private ActivityResultLauncher<Intent> detailActivityLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        Button btnAdd = findViewById(R.id.btnAdd);

        // Initialize Data
        initData();

        // Setup RecyclerView
        adapter = new TouristSpotAdapter(this, touristSpotList, this);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        // Register ActivityResultLauncher
        detailActivityLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                    handleDetailResult(result.getData());
                }
            }
        );

        // Add Button Click
        btnAdd.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
            detailActivityLauncher.launch(intent);
        });
    }

    private void initData() {
        touristSpotList = new ArrayList<>();
        touristSpotList.add(new TouristSpot(UUID.randomUUID().toString(), "Da Nang Beach", "Beautiful sandy beach", "Da Nang, Vietnam", R.drawable.ic_launcher_background));
        touristSpotList.add(new TouristSpot(UUID.randomUUID().toString(), "Ha Long Bay", "UNESCO World Heritage Site", "Quang Ninh, Vietnam", R.drawable.ic_launcher_background));
        touristSpotList.add(new TouristSpot(UUID.randomUUID().toString(), "Hoi An Ancient Town", "Historic trading port", "Quang Nam, Vietnam", R.drawable.ic_launcher_background));
    }

    @Override
    public void onItemClick(TouristSpot touristSpot, int position) {
        Intent intent = new Intent(MainActivity.this, DetailActivity.class);
        intent.putExtra(DetailActivity.EXTRA_TOURIST_SPOT, touristSpot);
        intent.putExtra(DetailActivity.EXTRA_POSITION, position);
        detailActivityLauncher.launch(intent);
    }

    private void handleDetailResult(Intent data) {
        String action = data.getStringExtra(DetailActivity.EXTRA_ACTION);
        int position = data.getIntExtra(DetailActivity.EXTRA_POSITION, -1);

        if (DetailActivity.ACTION_ADD.equals(action)) {
            TouristSpot newSpot = data.getParcelableExtra(DetailActivity.EXTRA_TOURIST_SPOT);
            if (newSpot != null) {
                touristSpotList.add(newSpot);
                adapter.notifyItemInserted(touristSpotList.size() - 1);
                Toast.makeText(this, "Added successfully", Toast.LENGTH_SHORT).show();
            }
        } else if (DetailActivity.ACTION_EDIT.equals(action)) {
            TouristSpot updatedSpot = data.getParcelableExtra(DetailActivity.EXTRA_TOURIST_SPOT);
            if (updatedSpot != null && position != -1) {
                touristSpotList.set(position, updatedSpot);
                adapter.notifyItemChanged(position);
                Toast.makeText(this, "Updated successfully", Toast.LENGTH_SHORT).show();
            }
        } else if (DetailActivity.ACTION_DELETE.equals(action)) {
            if (position != -1) {
                touristSpotList.remove(position);
                adapter.notifyItemRemoved(position);
                Toast.makeText(this, "Deleted successfully", Toast.LENGTH_SHORT).show();
            }
        }
    }
}