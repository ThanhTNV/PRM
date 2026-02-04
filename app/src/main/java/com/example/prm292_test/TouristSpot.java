package com.example.prm292_test;

import android.os.Parcel;
import android.os.Parcelable;

public class TouristSpot implements Parcelable {
    private String id;
    private String name;
    private String description;
    private String location;
    private int imageResId; // Using resource ID for simplicity as per requirements allowing "images"

    public TouristSpot(String id, String name, String description, String location, int imageResId) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.location = location;
        this.imageResId = imageResId;
    }

    protected TouristSpot(Parcel in) {
        id = in.readString();
        name = in.readString();
        description = in.readString();
        location = in.readString();
        imageResId = in.readInt();
    }

    public static final Creator<TouristSpot> CREATOR = new Creator<TouristSpot>() {
        @Override
        public TouristSpot createFromParcel(Parcel in) {
            return new TouristSpot(in);
        }

        @Override
        public TouristSpot[] newArray(int size) {
            return new TouristSpot[size];
        }
    };

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(id);
        dest.writeString(name);
        dest.writeString(description);
        dest.writeString(location);
        dest.writeInt(imageResId);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}
