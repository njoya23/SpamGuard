package com.supptic.spamguard.ui;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.google.android.material.button.MaterialButton;
import com.supptic.spamguard.R;
import com.supptic.spamguard.data.Resultat;
import com.supptic.spamguard.model.InfosModele;
import com.supptic.spamguard.viewmodel.AnalyseViewModel;

import java.util.Locale;

public class ModeleActivity extends AppCompatActivity {

    private AnalyseViewModel viewModel;

    private View contenuModele;
    private View erreurModele;
    private CircularProgressIndicator progressionModele;
    private TextView tvErreurModele;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_modele);

        com.google.android.material.appbar.MaterialToolbar toolbar =
                findViewById(R.id.toolbarModele);

        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("À propos du modèle");
        }

        contenuModele = findViewById(R.id.contenuModele);
        erreurModele = findViewById(R.id.erreurModele);
        progressionModele = findViewById(R.id.progressionModele);
        tvErreurModele = findViewById(R.id.tvErreurModele);

        MaterialButton btnReessayer = findViewById(R.id.btnReessayer);
        btnReessayer.setOnClickListener(v -> viewModel.chargerInfos());

        viewModel = new ViewModelProvider(this)
                .get(AnalyseViewModel.class);

        viewModel.getInfos().observe(this, this::afficherResultat);

        viewModel.chargerInfos();
    }

    private void afficherResultat(Resultat<InfosModele> resultat) {

        if (resultat == null) {
            return;
        }

        switch (resultat.etat) {

            case CHARGEMENT:
                progressionModele.setVisibility(View.VISIBLE);
                contenuModele.setVisibility(View.GONE);
                erreurModele.setVisibility(View.GONE);
                break;

            case SUCCES:
                progressionModele.setVisibility(View.GONE);
                erreurModele.setVisibility(View.GONE);
                contenuModele.setVisibility(View.VISIBLE);

                if (resultat.donnees != null) {
                    afficherInfos(resultat.donnees);
                }
                break;

            case ERREUR:
                progressionModele.setVisibility(View.GONE);
                contenuModele.setVisibility(View.GONE);
                erreurModele.setVisibility(View.VISIBLE);

                tvErreurModele.setText(
                        resultat.message != null
                                ? resultat.message
                                : "Impossible de charger les informations du modèle."
                );
                break;
        }
    }

    private void afficherInfos(InfosModele infos) {

        TextView tvAlgorithme = findViewById(R.id.tvAlgorithme);
        TextView tvDate = findViewById(R.id.tvDateEntrainement);
        TextView tvEntrainement = findViewById(R.id.tvNombreEntrainement);
        TextView tvTest = findViewById(R.id.tvNombreTest);
        TextView tvDataset = findViewById(R.id.tvDataset);

        tvAlgorithme.setText(infos.getAlgorithme() != null
                ? infos.getAlgorithme()
                : "Algorithme non renseigné");

        tvDate.setText("Entraîné le : " +
                (infos.getDateEntrainement() != null
                        ? infos.getDateEntrainement()
                        : "Non renseignée"));

        tvEntrainement.setText(
                "Entraînement : " + infos.getNbEntrainement()
        );

        tvTest.setText(
                "Test : " + infos.getNbTest()
        );

        tvDataset.setText("Dataset : non communiqué par l'API");

        afficherMetrique(
                R.id.tuileExactitude,
                "Exactitude",
                "Prédictions correctes",
                infos.getExactitude()
        );

        afficherMetrique(
                R.id.tuilePrecision,
                "Précision",
                "Précision des détections spam",
                infos.getPrecisionSpam()
        );

        afficherMetrique(
                R.id.tuileRappel,
                "Rappel",
                "Spams correctement détectés",
                infos.getRappelSpam()
        );

        afficherMetrique(
                R.id.tuileF1,
                "Score F1",
                "Équilibre précision et rappel",
                infos.getF1Spam()
        );
    }

    private void afficherMetrique(
            int tuileId,
            String libelle,
            String aide,
            double valeur) {

        View tuile = findViewById(tuileId);

        TextView tvValeur = tuile.findViewById(R.id.tvValeur);
        TextView tvLibelle = tuile.findViewById(R.id.tvLibelle);
        TextView tvAide = tuile.findViewById(R.id.tvAide);

        LinearProgressIndicator barre =
                tuile.findViewById(R.id.barre);

        double pourcentage = valeur <= 1.0
                ? valeur * 100.0
                : valeur;

        pourcentage = Math.max(0, Math.min(100, pourcentage));

        tvValeur.setText(
                String.format(Locale.FRANCE, "%.1f %%", pourcentage)
        );

        tvLibelle.setText(libelle);
        tvAide.setText(aide);

        barre.setProgress((int) Math.round(pourcentage));
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
