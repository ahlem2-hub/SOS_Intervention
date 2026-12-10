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

public class ExpertAdapter extends ArrayAdapter<Expert> {

    private Context context;

    // 1. Constructeur mta3 Adapter
    public ExpertAdapter(Context context, ArrayList<Expert> experts) {
        super(context, 0, experts);
        this.context = context;
    }

    // 2. Affichage mta3 kol expert
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        // 3. Nasn3ou ligne ken mouch mawjouda
        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_expert, parent, false);
        }

        // 4. Njibou expert 7asb position
        Expert expert = getItem(position);

        // 5. Norbtou composants XML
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

        if (expert != null) {

            // 6. N3abbiw informations mta3 expert
            textNom.setText(expert.getNom());
            textSpecialite.setText(expert.getSpecialite());

            textTarif.setText(
                    String.format("%.2f DT/h", expert.getTarifHoraire())
            );

            imageSpecialite.setImageResource(expert.getIconeResId());

            // 7. Nbadlou couleur 7asb disponibilité
            if (expert.isEstDisponible()) {
                indicateur.setBackgroundColor(Color.GREEN);
            } else {
                indicateur.setBackgroundColor(Color.RED);
            }

            // 8. Nrajj3ou style normal 9bal manappliquiw el condition
            convertView.setBackgroundColor(Color.WHITE);
            textTarif.setTextColor(Color.BLACK);

            textTarif.setPaintFlags(
                    textTarif.getPaintFlags()
                            & (~Paint.STRIKE_THRU_TEXT_FLAG)
            );

            // 9. Ken expert indisponible w el soum akther men 50
            if (!expert.isEstDisponible()
                    && expert.getTarifHoraire() > 50) {

                // 10. Nbadlou fond w el soum
                convertView.setBackgroundColor(Color.LTGRAY);
                textTarif.setTextColor(Color.RED);

                // 11. Nzidou khatt 3al soum
                textTarif.setPaintFlags(
                        textTarif.getPaintFlags()
                                | Paint.STRIKE_THRU_TEXT_FLAG
                );
            }
        }

        // 12. Nrajj3ou ligne lel affichage
        return convertView;
    }
}