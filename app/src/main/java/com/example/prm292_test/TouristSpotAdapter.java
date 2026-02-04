package com.example.prm292_test;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class TouristSpotAdapter extends RecyclerView.Adapter<TouristSpotAdapter.TouristSpotViewHolder> {

    private List<TouristSpot> touristSpotList;
    private Context context;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(TouristSpot touristSpot, int position);
    }

    public TouristSpotAdapter(Context context, List<TouristSpot> touristSpotList, OnItemClickListener listener) {
        this.context = context;
        this.touristSpotList = touristSpotList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public TouristSpotViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_tourist_spot, parent, false);
        return new TouristSpotViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TouristSpotViewHolder holder, int position) {
        TouristSpot spot = touristSpotList.get(position);
        holder.tvName.setText(spot.getName());
        holder.tvLocation.setText(spot.getLocation());


        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(spot, position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return touristSpotList.size();
    }

    public static class TouristSpotViewHolder extends RecyclerView.ViewHolder {

        TextView tvName;
        TextView tvLocation;

        public TouristSpotViewHolder(@NonNull View itemView) {
            super(itemView);

            tvName = itemView.findViewById(R.id.tvName);
            tvLocation = itemView.findViewById(R.id.tvLocation);
        }
    }
}
