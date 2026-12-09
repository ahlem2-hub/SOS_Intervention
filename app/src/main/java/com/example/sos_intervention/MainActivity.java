package com.example.sos_intervention;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.Switch;

import java.util.ArrayList;

// Hedhi el page el ra2isiya (MainActivity) elli taffichi el liste mta3 el experts w tfiltrihom
public class MainActivity extends Activity {

    // Ndeclariw el composants graphiques (el Switch mta3 disponible w el ListView)
    private Switch switchDisponibles;
    private ListView listViewExperts;

    // Zouz listes : wahda fiha el experts el koll, w wahda fiha ken elli maffichyin tawa 3al ecran
    private ArrayList<Expert> tousLesExperts;
    private ArrayList<Expert> expertsAffiches;

    // El adapter elli yorbot el liste bel ListView
    private ExpertAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Norbtou el code Java bel fichier design XML activity_main
        setContentView(R.layout.activity_main);

        // Njibou el Switch w el ListView mel XML b les IDs mte3hom
        switchDisponibles = findViewById(R.id.switchDisponibles);
        listViewExperts = findViewById(R.id.listViewExperts);

        // 1. Nasn3ou el zouz listes farghin f el memory
        tousLesExperts = new ArrayList<>();
        expertsAffiches = new ArrayList<>();

        // 2. N3abbiw el liste el aslya b les 12 experts
        chargerExperts();

        // 3. F el bdaya ncopiw el experts el koll lel liste elli bech taffichi
        expertsAffiches.addAll(tousLesExperts);

        // 4. Nasn3ou el Adapter marra wahda bark w norbtouh bel ListView
        adapter = new ExpertAdapter(this, expertsAffiches);
        listViewExperts.setAdapter(adapter);

        // 5. Ki el user yenzel 3al Switch (yaktivi wala ydesaktivi el filtre)
        switchDisponibles.setOnCheckedChangeListener((buttonView, isChecked) -> {

            // 6. Nfarrghou el liste elli taffichi bech n3awdou n3abbiwha 7asb el filtre
            expertsAffiches.clear();

            if (isChecked) {

                // Ken el Switch ON : ndourou 3al experts el koll w nhezou ken el disponibles
                for (Expert expert : tousLesExperts) {
                    if (expert.isEstDisponible()) {
                        expertsAffiches.add(expert);
                    }
                }

            } else {

                // Ken el Switch OFF : nrajj3ou el experts el koll
                expertsAffiches.addAll(tousLesExperts);
            }

            // 7. Nupdati el Adapter bel liste el jdida men ghir manasn3ou adapter jdid
            // (Mola7dha : khater expertsAffiches w l'adapter ypartagiw nafss el reference, clear() f el adapter tfarragh expertsAffiches zeda, ama hedhi tekhdem mrigla bel liste el jdida)
            adapter.clear();
            adapter.addAll(expertsAffiches);
            adapter.notifyDataSetChanged(); // N9oulou lel ListView : "Tbadlet el data, 3awed affichiha !"
        });

        // 8. Ki el user yenzel 3la ay expert f el liste, n7ellou el page mta3 les details (DetailActivity)
        listViewExperts.setOnItemClickListener((parent, view, position, id) -> {

            // Njibou el expert elli nzel 3lih el user 7asb el position mte3ou f el liste
            Expert expert = expertsAffiches.get(position);

            // Nasn3ou Intent bech net3addaw men MainActivity l DetailActivity
            Intent intent = new Intent(MainActivity.this, DetailActivity.class);

            // 9. Nab3thou ma3loumet el expert el koll lel page el thenya b les clés "WK_..."
            intent.putExtra("WK_EXPERT_NOM", expert.getNom());
            intent.putExtra("WK_EXPERT_SPECIALITE", expert.getSpecialite());
            intent.putExtra("WK_EXPERT_TARIF", expert.getTarifHoraire());
            intent.putExtra("WK_EXPERT_TELEPHONE", expert.getTelephone());
            intent.putExtra("WK_EXPERT_EMAIL", expert.getEmail());
            intent.putExtra("WK_EXPERT_LATITUDE", expert.getLatitude());
            intent.putExtra("WK_EXPERT_LONGITUDE", expert.getLongitude());
            intent.putExtra("WK_EXPERT_DISPONIBLE", expert.isEstDisponible());
            intent.putExtra("WK_EXPERT_ICONE", expert.getIconeResId());

            // 10. Nab3thou zeda el position mta3 el expert w 9addech men expert mawjoud f el liste tawa
            intent.putExtra("WK_POSITION", position);
            intent.putExtra("WK_TOTAL", expertsAffiches.size());

            // Nlanci el page DetailActivity
            startActivity(intent);
        });
    }

    // Methode privee fiha données fictives (12 experts) bech ntestiw bihom el application
    private void chargerExperts() {

        // 1. Nzidou 12 expert (esm, specialite, soum, tel, email, GPS lat/long, disponible, icone)

        tousLesExperts.add(new Expert(
                "Ahmed Ben Ali", "Plombier", 45,
                "20000001", "ahmed@example.com",
                36.8065, 10.1815, true,
                android.R.drawable.ic_menu_info_details
        ));

        tousLesExperts.add(new Expert(
                "Mohamed Trabelsi", "Electricien", 60,
                "20000002", "mohamed@example.com",
                36.8000, 10.1800, false,
                android.R.drawable.ic_menu_manage
        ));

        tousLesExperts.add(new Expert(
                "Sami Ben Salem", "Serrurier", 40,
                "20000003", "sami@example.com",
                36.8100, 10.1900, true,
                android.R.drawable.ic_menu_view
        ));

        tousLesExperts.add(new Expert(
                "Yassine Khelifi", "Réparateur Telecom", 75,
                "20000004", "yassine@example.com",
                36.8200, 10.1700, false,
                android.R.drawable.ic_menu_call
        ));

        tousLesExperts.add(new Expert(
                "Karim Mansouri", "Climatisation", 55,
                "20000005", "karim@example.com",
                36.8300, 10.1600, true,
                android.R.drawable.ic_menu_info_details
        ));

        tousLesExperts.add(new Expert(
                "Nizar Gharbi", "Réparateur machine à café", 35,
                "20000006", "nizar@example.com",
                36.7900, 10.1700, true,
                android.R.drawable.ic_menu_manage
        ));

        tousLesExperts.add(new Expert(
                "Omar Saidi", "Peintre", 65,
                "20000007", "omar@example.com",
                36.7800, 10.1800, false,
                android.R.drawable.ic_menu_edit
        ));

        tousLesExperts.add(new Expert(
                "Hatem Jaziri", "Menuisier", 50,
                "20000008", "hatem@example.com",
                36.8150, 10.2000, true,
                android.R.drawable.ic_menu_view
        ));

        tousLesExperts.add(new Expert(
                "Fares Ayari", "Technicien TV", 70,
                "20000009", "fares@example.com",
                36.8250, 10.2100, false,
                android.R.drawable.ic_menu_manage
        ));

        tousLesExperts.add(new Expert(
                "Anis Bouaziz", "Jardinier", 30,
                "20000010", "anis@example.com",
                36.8050, 10.1500, true,
                android.R.drawable.ic_menu_view
        ));

        tousLesExperts.add(new Expert(
                "Bilel Haddad", "Réparateur électroménager", 80,
                "20000011", "bilel@example.com",
                36.7950, 10.1600, false,
                android.R.drawable.ic_menu_info_details
        ));

        tousLesExperts.add(new Expert(
                "Wael Ksouri", "Technicien informatique", 45,
                "20000012", "wael@example.com",
                36.8060, 10.1750, true,
                android.R.drawable.ic_menu_manage
        ));
    }
}