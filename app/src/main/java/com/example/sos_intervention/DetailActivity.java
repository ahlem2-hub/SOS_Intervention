package com.example.sos_intervention;

import android.os.Bundle;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;


public class DetailActivity extends AppCompatActivity {


    private TextView tvRang, tvNom, tvSpecialite, tvStatut, tvTarif, tvTelephone, tvEmail;
    private ImageView ivIcone;
    private Button btnAppeler, btnLocaliser, btnDevis;

    private String nom, specialite, telephone, email;
    private double tarif, latitude, longitude;
    private boolean estDisponible;
    private int iconeResId, position, total;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);


        tvRang = findViewById(R.id.tvDetailRang);
        ivIcone = findViewById(R.id.ivDetailIcone);
        tvNom = findViewById(R.id.tvDetailNom);
        tvSpecialite = findViewById(R.id.tvDetailSpecialite);
        tvStatut = findViewById(R.id.tvDetailStatut);
        tvTarif = findViewById(R.id.tvDetailTarif);
        tvTelephone = findViewById(R.id.tvDetailTelephone);
        tvEmail = findViewById(R.id.tvDetailEmail);

        btnAppeler = findViewById(R.id.btnAppeler);
        btnLocaliser = findViewById(R.id.btnLocaliser);
        btnDevis = findViewById(R.id.btnDevis);

        //bech ne5ou les donnes min 3and l'activite main
        Intent intentRecu = getIntent();
        if (intentRecu != null) {
            nom = intentRecu.getStringExtra(Constants.EXTRA_NOM);
            specialite = intentRecu.getStringExtra(Constants.EXTRA_SPECIALITE);
            tarif = intentRecu.getDoubleExtra(Constants.EXTRA_TARIF, 0.0);
            telephone = intentRecu.getStringExtra(Constants.EXTRA_TELEPHONE);
            email = intentRecu.getStringExtra(Constants.EXTRA_EMAIL);
            latitude = intentRecu.getDoubleExtra(Constants.EXTRA_LATITUDE, 0.0);
            longitude = intentRecu.getDoubleExtra(Constants.EXTRA_LONGITUDE, 0.0);
            estDisponible = intentRecu.getBooleanExtra(Constants.EXTRA_DISPONIBLE, false);
            iconeResId = intentRecu.getIntExtra(Constants.EXTRA_ICONE, android.R.drawable.ic_menu_manage);
            position = intentRecu.getIntExtra(Constants.EXTRA_POSITION, 0);
            total = intentRecu.getIntExtra(Constants.EXTRA_TOTAL, 0);

            // affichage mtee position mtee kol wehed haseb liste fil main
            tvRang.setText("Intervenant n°" + (position + 1) + " sur " + total);
            //bech nhot les donnes ili 5dhythom fi les variable mteehom
            ivIcone.setImageResource(iconeResId);
            tvNom.setText(nom);
            tvSpecialite.setText(specialite);
            tvTarif.setText(tarif + " DT/h");
            tvTelephone.setText("Téléphone : " + telephone);
            tvEmail.setText("Email : " + email);

            if (estDisponible) {
                tvStatut.setText("Disponible");
                tvStatut.setTextColor(Color.parseColor("#2E7D32"));
            } else {
                tvStatut.setText("Indisponible");
                tvStatut.setTextColor(Color.parseColor("#C62828"));
            }
        }

        //bech naaml action mtee boutton appeler
        btnAppeler.setOnClickListener(v -> {
            //bech na3ml intent implicite bech ya3ml appell systeme android bech yhel l composeur telephonique
            //action_dial bech t'affichi num tel ala ecran w tkhali utilisateur yenzel wahdou ala boutton appeler
            Intent callIntent = new Intent(Intent.ACTION_DIAL);
            //bech norbet num tel bil intent sous forme d'uri
            callIntent.setData(Uri.parse("tel:" + telephone));
            //fonction ta3ml verification 3ala tel ken fih app capable bech totleb w ken famech tkharej msg fi toast
            lancerIntentSecurise(callIntent, "Aucune application téléphone n'est installée.");
        });

        //bech naaml action ala boutton localiser
        btnLocaliser.setOnClickListener(v -> {
            //bech na3ml construction mte3 adresse geographique (URI) bin android w google maps
            String geoUri = "geo:" + latitude + "," + longitude + "?q=" + latitude + "," + longitude + "(" + Uri.encode(nom) + ")";
            //bech na3ml intent implicite de type (action view ) ya3ml aafichage lel les donnes w n3adilou comme uri geoURI bech yefhem ili ena hachty b app de navigatio geographie
            Intent mapIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(geoUri));
            //bech nthabet 9bal me je lance l'ecran est ce que fama application de carte w le(google maps...)
            lancerIntentSecurise(mapIntent, "Aucune application de cartographie n'est installée.");
        });

        btnDevis.setOnClickListener(v -> {
            //creer un intent implicite de type (action sendto) bech na3ml cible ken ala les app de envoie des messages
            Intent emailIntent = new Intent(Intent.ACTION_SENDTO);
            //definition de mail mtee ili bech youselou l messages 3ala email moch 3ala sms
            emailIntent.setData(Uri.parse("mailto:" + email));
            //extra objet ta3ml remplissage auto lel ojbet mte3 lmail lel les app kima (outlook ,gmail)
            emailIntent.putExtra(Intent.EXTRA_SUBJECT, "Demande de devis - Intervention " + specialite);

            // messgae ili bech nektbou fil mail
            String corpsMessage = "Bonjour " + nom + ",\n\n"
                    + "Je souhaite obtenir un devis pour une intervention urgente en tant que " + specialite + ".\n"
                    + "Merci de me recontacter dès que possible.\n\n"
                    + "Cordialement,\n"
                    + "Ahlem Hichri";
             // bech nhot lmessage fil intent ili aamltou
            emailIntent.putExtra(Intent.EXTRA_TEXT, corpsMessage);
            lancerIntentSecurise(emailIntent, "Aucune application de messagerie n'est installée.");
        });
    }


    private void lancerIntentSecurise(Intent intent, String messageErreur) {
        //getPackageManager yjib les gestionnaires ili mawjoudin f tlf lkol
        //resolveActivity yesel systeme android ken fama app ta3ml execution 3ala intent edheka w le
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            Toast.makeText(this, messageErreur, Toast.LENGTH_SHORT).show();
        }
    }
}