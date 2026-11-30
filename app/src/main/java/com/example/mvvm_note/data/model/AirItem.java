package com.example.mvvm_note.data.model;

import com.squareup.moshi.Json;

public class AirItem {

    @Json(name = "main")
    private AirMain main;

    @Json(name = "components")
    private AirComponents components;

    public AirMain getMain() { return main; }
    public AirComponents getComponents() { return components; }
}
