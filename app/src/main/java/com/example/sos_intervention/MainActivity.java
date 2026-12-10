package com.example.sos_intervention;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.Switch;

import java.util.ArrayList;

public class MainActivity extends Activity {

    private Switch switchDisponibles;
    private ListView listViewExperts;

    private ArrayList<Expert> listeComplete;
    private ArrayList<Expert> listeAffichee;

    private ExpertAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // 1. Norbtou el interface bel fichier XML
        setContentView(R.layout.activity_main);

        // 2. Norbtou el composants b les IDs mte3hom
        switchDisponibles = findViewById(R.id.switchDisponibles);
        listViewExperts = findViewById(R.id.listViewExperts);

        // 3. Njibou el liste complète men ExpertData
        listeComplete = new ArrayList<>(ExpertData.getListeExperts());

        // 4. Na3mlou liste mosta9ella lel affichage
        listeAffichee = new ArrayList<>(listeComplete);

        // 5. Norbtou l'Adapter bel liste elli bech taffichi
        adapter = new ExpertAdapter(this, listeAffichee);
        listViewExperts.setAdapter(adapter);

        // 6. Na3mlou filtre 7asb el disponibilité
        switchDisponibles.setOnCheckedChangeListener((buttonView, isChecked) -> {

            // 7. Nfarrghou listeAffichee bark
            listeAffichee.clear();

            if (isChecked) {

                // 8. Naffichiw ken les experts disponibles
                for (Expert expert : listeComplete) {
                    if (expert.isEstDisponible()) {
                        listeAffichee.add(expert);
                    }
                }

            } else {

                // 9. Nrajj3ou les experts el koll
                listeAffichee.addAll(listeComplete);
            }

            // 10. Nupdati el affichage
            adapter.notifyDataSetChanged();
        });

        // 11. Ki nenzlou 3la expert n7ellou DetailActivity
        listViewExperts.setOnItemClickListener((parent, view, position, id) -> {

            // 12. Njibou l'expert elli khtarnah
            Expert expert = listeAffichee.get(position);

            // 13. Na3mlou Intent lel DetailActivity
            Intent intent = new Intent(
                    MainActivity.this,
                    DetailActivity.class
            );

            // 14. Nab3thou el informations b les Constants
            intent.putExtra(Constants.KEY_NOM, expert.getNom());
            intent.putExtra(Constants.KEY_SPECIALITE, expert.getSpecialite());
            intent.putExtra(Constants.KEY_TARIF, expert.getTarifHoraire());
            intent.putExtra(Constants.KEY_TELEPHONE, expert.getTelephone());
            intent.putExtra(Constants.KEY_EMAIL, expert.getEmail());
            intent.putExtra(Constants.KEY_LATITUDE, expert.getLatitude());
            intent.putExtra(Constants.KEY_LONGITUDE, expert.getLongitude());
            intent.putExtra(Constants.KEY_DISPO, expert.isEstDisponible());
            intent.putExtra(Constants.KEY_ICONE, expert.getIconeResId());

            // 15. Nab3thou el position w el nombre total
            intent.putExtra(Constants.KEY_POSITION, position);
            intent.putExtra(Constants.KEY_TOTAL, listeAffichee.size());

            // 16. Nlanci DetailActivity
            startActivity(intent);
        });
    }
}