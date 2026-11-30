package com.example.mvvm_note.data.model;

import com.squareup.moshi.Json;

import java.util.List;

public class AirPollution {

    @Json(name = "list")
    private List<AirItem> list;

    // "list" est un tableau : on prend le premier élément
    public AirItem getPremiereMesure() {
        return (list == null || list.isEmpty()) ? null : list.get(0);
    }
}
