package com.example.sos_intervention;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

// Hedhi el classe elli bech torbot el liste mta3 el experts bel interface (ListView)
public class ExpertAdapter extends ArrayAdapter<Expert> {

    private Context context;

    // Constructeur : yekhou el context (el page el 7aliya) w el liste mta3 el experts
    public ExpertAdapter(Context context, ArrayList<Expert> experts) {
        // El 0 ma3neha manech bech nesta3mlou design standard, bech na3mlou design mte3na wa7adna
        super(context, 0, experts);
        this.context = context;
    }

    // Hedhi el methode elli tet3ayyet automatiquement l kol expert (kol ligne) bech taffichih
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        // 1. Nchoufou ken el ligne hedhi 9dima w mrecyclia walla lezmna nasn3ouha men jdid (inflate)
        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_expert, parent, false);
        }

        // Njibou el expert elli f el position el 7aliya
        Expert expert = getItem(position);

        // Norbtou kol composant mel XML (item_expert) b variable Java
        ImageView imageSpecialite =
                convertView.findViewById(R.id.imageSpecialite);

        TextView textNom =
                convertView.findViewById(R.id.textNom);

        TextView textSpecialite =
                convertView.findViewById(R.id.textSpecialite);

        TextView textTarif =
                convertView.findViewById(R.id.textTarif);

        View indicateur =
                convertView.findViewById(R.id.indicateurDisponibilite);

        // Net2akkdou elli el expert mouch null bech maytirch crash (NullPointerException)
        if (expert != null) {

            // 2. N3abbiw el ma3loumet mta3 el expert f el interface
            textNom.setText(expert.getNom());
            textSpecialite.setText(expert.getSpecialite());

            // Nformatiw el soum b zouz ar9am ba3d el fasla w nzidou DT/h
            textTarif.setText(
                    String.format("%.2f DT/h", expert.getTarifHoraire())
            );

            // N7ottou el taswira mta3 el specialite
            imageSpecialite.setImageResource(expert.getIconeResId());

            // 3. Nbadlou loun el indicateur : akhdhar ken disponible, a7mar ken le
            if (expert.isEstDisponible()) {
                indicateur.setBackgroundColor(Color.GREEN);
            } else {
                indicateur.setBackgroundColor(Color.RED);
            }

            // 4. Nrajj3ou el style par defaut (abyadh w ketba ka7la) 9bal manchoufou el condition
            // (Khatr Android yrecycli el vues, ken manrajj3ouhech tnajjem tekhoud style mta3 ligne 9dima)
            convertView.setBackgroundColor(Color.WHITE);
            textTarif.setTextColor(Color.BLACK);

            // Nna77iw el khatt elli f wost el ketba (barré) ken ken mawjoud 9bal
            textTarif.setPaintFlags(
                    textTarif.getPaintFlags()
                            & (~Paint.STRIKE_THRU_TEXT_FLAG)
            );

            // 5. Condition speciale : ken el expert mouch disponible W soumou akther men 50 DT
            if (!expert.isEstDisponible()
                    && expert.getTarifHoraire() > 50) {

                // Nroddou el fond gris clair w el soum bel a7mar
                convertView.setBackgroundColor(Color.LTGRAY);
                textTarif.setTextColor(Color.RED);

                // Nzidou khatt 3al soum (texte barré) bech yban mchattab
                textTarif.setPaintFlags(
                        textTarif.getPaintFlags()
                                | Paint.STRIKE_THRU_TEXT_FLAG
                );
            }
        }

        // Nrajj3ou el ligne hadhra w mzayna lel ListView
        return convertView;
    }
}