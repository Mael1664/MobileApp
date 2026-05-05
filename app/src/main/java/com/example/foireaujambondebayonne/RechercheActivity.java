package com.example.foireaujambondebayonne;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class RechercheActivity extends AppCompatActivity {

    EditText etNom, etSpecialite, etZone;
    TextView tvResultat;
    Button bRechercher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.recherche_activity);

        // Initialisation du modèle (remplit la foire avec exposants, zones, etc.)
        Foire.init();

        // Récupération des composants
        etNom = findViewById(R.id.et_nom);
        etSpecialite = findViewById(R.id.et_specialites);
        etZone = findViewById(R.id.et_zone);
        tvResultat = findViewById(R.id.tv_resultat);
        bRechercher = findViewById(R.id.b_rechercher);

        // Action sur le clic du bouton
        bRechercher.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String nom = etNom.getText().toString().trim();
                String specialite = etSpecialite.getText().toString().trim();
                String zone = etZone.getText().toString().trim();

                // Vérifier que seulement un champ est rempli
                int nbCriteres = 0;
                if (!nom.isEmpty()) nbCriteres++;
                if (!specialite.isEmpty()) nbCriteres++;
                if (!zone.isEmpty()) nbCriteres++;

                if (nbCriteres == 0) {
                    tvResultat.setTextColor(Color.RED);
                    tvResultat.setText("Veuillez saisir un critère de recherche (nom, spécialité ou zone).");
                } else if (nbCriteres > 1) {
                    tvResultat.setTextColor(Color.RED);
                    tvResultat.setText("Merci de ne renseigner qu’un seul critère à la fois !");
                } else {
                    tvResultat.setTextColor(Color.BLACK);
                    tvResultat.setText("");
                    if (!nom.isEmpty()) rechercherParNom(nom);
                    else if (!specialite.isEmpty()) rechercherParSpecialite(specialite);
                    else rechercherParZone(zone);
                }
            }
        });
    }

    // Recherche exacte par nom
    public void rechercherParNom(String nom) {
        boolean trouve = false;
        tvResultat.setText("");
        for (Exposant e : Foire.exposants) {
            if (e.getNom().equals(nom)) {
                tvResultat.append(e.getCode() + " - " + e.getNom() + " - " + e.getSpecialites() + " - " + e.getAnneeCreation() + "\n");
                trouve = true;
            }
        }
        if (!trouve) {
            tvResultat.setTextColor(Color.RED);
            tvResultat.setText("Aucun exposant trouvé pour ce nom.");
        }
    }

    // Recherche exacte par spécialité
    public void rechercherParSpecialite(String specialite) {
        boolean trouve = false;
        tvResultat.setText("");
        for (Exposant e : Foire.exposants) {
            if (e.getSpecialites().contains(specialite)) {
                tvResultat.append(e.getCode() + " - " + e.getNom() + " - " + e.getSpecialites() + "\n");
                trouve = true;
            }
        }
        if (!trouve) {
            tvResultat.setTextColor(Color.RED);
            tvResultat.setText("Aucun exposant trouvé pour cette spécialité.");
        }
    }

    // Recherche exacte par zone
    public void rechercherParZone(String zoneNom) {
        boolean trouve = false;
        tvResultat.setText("");
        for (int i = 0; i < Foire.zones.size(); i++) {
            if (Foire.zones.get(i).getNom().contains(zoneNom)) {
                // Lister tous les exposants dans cette zone
                for (Exposant e : Foire.exposants) {
                    if (Foire.zones.get(i).getNom().contains(zoneNom)) {
                        tvResultat.append(e.getCode() + " - " + e.getNom() + " - " + e.getSpecialites() + " - " + Foire.zones.get(i).getNom() +"\n");
                        trouve = true;
                    }
                }
            }
        }
        if (!trouve) {
            tvResultat.setTextColor(Color.RED);
            tvResultat.setText("Aucun exposant trouvé pour cette zone.");
        }
    }
}