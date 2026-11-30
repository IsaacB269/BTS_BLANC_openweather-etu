package com.example.mvvm_note.data.model;


// ,iveau de qualité de l'air on convertit l'indice (1 à 5) en libellé français
public enum QualiteAir {

    BON("Bon"),
    CORRECT("Correct"),
    MODERE("Modéré"),
    MEDIOCRE("Médiocre"),
    TRES_MAUVAIS("Très mauvais");

    private final String libelle;

    QualiteAir(String libelle) { this.libelle = libelle; }

    public String getLibelle() { return libelle; }

    // indice OpenWeather 1..5 -> niveau ; null si hors plage
    public static QualiteAir depuisIndice(int aqi) {
        return (aqi < 1 || aqi > 5) ? null : values()[aqi - 1];
    }
}
