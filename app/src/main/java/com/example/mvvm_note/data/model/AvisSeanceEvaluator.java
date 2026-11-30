package com.example.mvvm_note.data.model;

public class AvisSeanceEvaluator {

    // Séance sur terre maintenue si : qualité de l'air Bon ou Correct, et température >= 5 °C
    public static boolean estTerreMaintenue(QualiteAir qualite, double temperature) {
        if (qualite == null) return false;
        boolean airOk = (qualite == QualiteAir.BON || qualite == QualiteAir.CORRECT);
        boolean tempOk = temperature >= 5.0;
        return airOk && tempOk;
    }

    // Séance sur eau maintenue si : qualité de l'air Bon ou Correct, et température >= 10 °C
    public static boolean estEauMaintenue(QualiteAir qualite, double temperature) {
        if (qualite == null) return false;
        boolean airOk = (qualite == QualiteAir.BON || qualite == QualiteAir.CORRECT);
        boolean tempOk = temperature >= 10.0;
        return airOk && tempOk;
    }
}