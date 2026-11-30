package com.example.mvvm_note.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.mvvm_note.data.model.AvisSeanceEvaluator;
import com.example.mvvm_note.data.model.QualiteAir;
import com.example.mvvm_note.data.model.Weather;
import com.example.mvvm_note.databinding.FragmentAvisSeanceBinding;
import com.example.mvvm_note.viewmodel.MeteoViewModel;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class AvisSeanceFragment extends Fragment {

    private FragmentAvisSeanceBinding binding;
    private MeteoViewModel viewModel;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentAvisSeanceBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(this).get(MeteoViewModel.class);

        // Observer météo et qualité de l'air pour évaluer les avis
        viewModel.getMeteo().observe(getViewLifecycleOwner(), weather -> {
            verifierAvis(weather != null && weather.getMain() != null ? weather.getMain().getTemperature() : 0.0);
        });

        viewModel.getAirPollution().observe(getViewLifecycleOwner(), airPollution -> {
            Weather weather = viewModel.getMeteo().getValue();
            double temp = (weather != null && weather.getMain() != null) ? weather.getMain().getTemperature() : 0.0;
            verifierAvis(temp);
        });
    }

    private void verifierAvis(double temperature) {
        if (viewModel.getAirPollution().getValue() == null || viewModel.getAirPollution().getValue().getPremiereMesure() == null) {
            return;
        }
        int aqi = viewModel.getAirPollution().getValue().getPremiereMesure().getMain().getIndice();
        QualiteAir qualite = QualiteAir.depuisIndice(aqi);

        boolean terreMaintenue = AvisSeanceEvaluator.estTerreMaintenue(qualite, temperature);
        boolean eauMaintenue = AvisSeanceEvaluator.estEauMaintenue(qualite, temperature);

        binding.textAvisTerre.setText("Séance sur terre : " + (terreMaintenue ? "Maintenue" : "Annulée"));
        binding.textAvisEau.setText("Séance sur eau : " + (eauMaintenue ? "Maintenue" : "Annulée"));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}