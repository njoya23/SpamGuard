package com.supptic.spamguard.ui;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.content.Intent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.supptic.spamguard.R;
import com.supptic.spamguard.data.SpamGuardRepository;
import com.supptic.spamguard.model.AnalyseRequest;
import com.supptic.spamguard.model.AnalyseResponse;

import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private EditText editTextSMS;
    private Button buttonAnalyse;
    private ProgressBar progressBar;
    private TextView textViewResult;
    private TextView textViewProbability;
    private TextView textViewError;

    private SpamGuardRepository repository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextSMS = findViewById(R.id.editTextSMS);
        buttonAnalyse = findViewById(R.id.buttonAnalyse);
        progressBar = findViewById(R.id.progressBar);
        textViewResult = findViewById(R.id.textViewResult);
        textViewProbability = findViewById(R.id.textViewProbability);
        textViewError = findViewById(R.id.textViewError);

        repository = new SpamGuardRepository();
        Button buttonModele = findViewById(R.id.buttonModele);

        buttonModele.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ModeleActivity.class);
            startActivity(intent);
        });
        buttonAnalyse.setOnClickListener(v -> analyserSMS());
    }

    private void analyserSMS() {

        String texte = editTextSMS.getText().toString().trim();

        if (texte.isEmpty()) {
            textViewError.setText("Please enter an SMS message.");
            textViewError.setVisibility(View.VISIBLE);
            return;
        }

        if (texte.length() > 1000) {
            textViewError.setText("Message must not exceed 1000 characters.");
            textViewError.setVisibility(View.VISIBLE);
            return;
        }

        textViewError.setVisibility(View.GONE);
        textViewResult.setVisibility(View.GONE);
        textViewProbability.setVisibility(View.GONE);

        progressBar.setVisibility(View.VISIBLE);
        buttonAnalyse.setEnabled(false);

        AnalyseRequest request = new AnalyseRequest(texte);

        repository.analyserSMS(request).enqueue(new Callback<AnalyseResponse>() {

            @Override
            public void onResponse(Call<AnalyseResponse> call,
                                   Response<AnalyseResponse> response) {

                progressBar.setVisibility(View.GONE);
                buttonAnalyse.setEnabled(true);

                if (response.isSuccessful() && response.body() != null) {

                    AnalyseResponse resultat = response.body();

                    String label = resultat.getLabel();

                    textViewResult.setText(
                            resultat.isSpam() ? "Result: SPAM" : "Result: SAFE"
                    );

                    textViewProbability.setText(
                            String.format(Locale.getDefault(),
                                    "Spam probability: %.1f%%",
                                    resultat.getProbabilite_spam() * 100)
                    );

                    textViewResult.setVisibility(View.VISIBLE);
                    textViewProbability.setVisibility(View.VISIBLE);

                } else {
                    textViewError.setText("Analysis failed. Please try again.");
                    textViewError.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onFailure(Call<AnalyseResponse> call, Throwable t) {

                progressBar.setVisibility(View.GONE);
                buttonAnalyse.setEnabled(true);

                textViewError.setText(
                        "Cannot connect to the server. Please try again later."
                );

                textViewError.setVisibility(View.VISIBLE);
            }
        });
    }
}
