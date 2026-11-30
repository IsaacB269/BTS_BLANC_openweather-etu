package com.example.mvvm_note.data.model;

import com.squareup.moshi.Json;

public class AirMain {

    @Json(name = "aqi")
    private int indice;

    public int getIndice() { return indice; }
}
