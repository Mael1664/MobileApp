package com.example.foireaujambondebayonne;

import android.os.Bundle;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;


import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class MainActivity extends AppCompatActivity {
    TextView tv_catalogue ;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        tv_catalogue = findViewById(R.id.tv_catalogue);
        Foire.init();


        Button boutonActu = (Button) findViewById(R.id.b_actualiser);


        boutonActu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                actualiser();
            }
        });


        Button boutonEnregistrer = (Button) findViewById(R.id.b_enregistrer);


        boutonEnregistrer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                enregistrer();
            }
        });
    }

    public void actualiser() {
        tv_catalogue.setText("");

        // Afficher les exposants
        for (int i = 0; i < Foire.exposants.size(); i++) {
            tv_catalogue.append(
                    Foire.exposants.get(i).getCode()
                            + " - " + Foire.exposants.get(i).getNom()
                            + " - " + Foire.exposants.get(i).getSpecialites()
                            + " - " + Foire.casetas.get(i)
            );
        }

        // Afficher les zones
        for (int i = 0; i < Foire.zones.size(); i++) {
            tv_catalogue.append(
                    "{" + Foire.zones.get(i).getCode() + " - " +
                            Foire.zones.get(i).getNom() + " - " +
                            Foire.zones.get(i).getQuartier() + "}\n"
            );
        }
    }

    public void enregistrer(){
        EditText code = (EditText) findViewById(R.id.et_code);
        EditText nom = (EditText) findViewById(R.id.et_nom);
        EditText specialite = (EditText) findViewById(R.id.et_specialites);
        EditText anneeCreation = (EditText) findViewById(R.id.et_anneeCreation);

        if ( ! code.getText().toString().isEmpty()
                && ! nom.getText().toString().isEmpty()
                && ! specialite.getText().toString().isEmpty()
                && ! anneeCreation.getText().toString().isEmpty()){
            Exposant prod = new Exposant(code.getText().toString(),nom.getText().toString(), specialite.getText().toString(), Integer.valueOf(anneeCreation.getText().toString()), Foire.casetas.get(4));
            Foire.exposants.add(prod);
            Foire.casetas.add(new Caseta(79, 18.5F, "Halles Côté nord",Foire.zones.get(1)));
            Foire.zones.add(new Zone("E", "Port","Port central de Bayonne"));
            Log.d("ajout produit", "produit ajouté : "+prod.toString());
        }


    }



}
