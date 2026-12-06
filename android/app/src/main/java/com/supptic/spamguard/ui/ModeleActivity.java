
package com.supptic.spamguard.ui;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.supptic.spamguard.R;
import com.supptic.spamguard.data.SpamGuardRepository;
import com.supptic.spamguard.model.ModeleResponse;

import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ModeleActivity extends AppCompatActivity {

    private ProgressBar progressBar;
    private TextView textViewAlgorithme;
    private TextView textViewExactitude;
    private TextView textViewPrecision;
    private TextView textViewRappel;
    private TextView textViewF1;
    private TextView textViewErrorModele;

    private SpamGuardRepository repository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_modele);

        progressBar = findViewById(R.id.progressBarModele);
        textViewAlgorithme = findViewById(R.id.textViewAlgorithme);
        textViewExactitude = findViewById(R.id.textViewExactitude);
        textViewPrecision = findViewById(R.id.textViewPrecision);
        textViewRappel = findViewById(R.id.textViewRappel);
        textViewF1 = findViewById(R.id.textViewF1);
        textViewErrorModele = findViewById(R.id.textViewErrorModele);

        repository = new SpamGuardRepository();

        chargerModele();
    }

    private void chargerModele() {
        progressBar.setVisibility(View.VISIBLE);
        textViewErrorModele.setVisibility(View.GONE);

        repository.getModele().enqueue(new Callback<ModeleResponse>() {

            @Override
            public void onResponse(Call<ModeleResponse> call,
                                   Response<ModeleResponse> response) {

                progressBar.setVisibility(View.GONE);

                if (response.isSuccessful() && response.body() != null) {
                    ModeleResponse modele = response.body();

                    textViewAlgorithme.setText(
                            "Algorithm: " + modele.getAlgorithme());

                    textViewExactitude.setText(
                            String.format(Locale.getDefault(),
                                    "Accuracy: %.2f%%",
                                    modele.getExactitude() * 100));

                    textViewPrecision.setText(
                            String.format(Locale.getDefault(),
                                    "Spam precision: %.2f%%",
                                    modele.getPrecision_spam() * 100));

                    textViewRappel.setText(
                            String.format(Locale.getDefault(),
                                    "Spam recall: %.2f%%",
                                    modele.getRappel_spam() * 100));

                    textViewF1.setText(
                            String.format(Locale.getDefault(),
                                    "F1-score: %.2f",
                                    modele.getF1_spam()));

                } else {
                    afficherErreur("Unable to load model information.");
                }
            }

            @Override
            public void onFailure(Call<ModeleResponse> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                afficherErreur("Cannot connect to the server.");
            }
        });
    }

    private void afficherErreur(String message) {
        textViewErrorModele.setText(message);
        textViewErrorModele.setVisibility(View.VISIBLE);
    }
}

