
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

    public ExpertAdapter(Context context, ArrayList<Expert> experts) {
        super(context, 0, experts);
        this.context = context;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        // 1. تجهيز الواجهة متاع كل خبير
        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_expert, parent, false);
        }

        Expert expert = getItem(position);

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

            // 2. عرض معلومات الخبير
            textNom.setText(expert.getNom());
            textSpecialite.setText(expert.getSpecialite());

            textTarif.setText(
                    String.format("%.2f DT/h", expert.getTarifHoraire())
            );

            imageSpecialite.setImageResource(expert.getIconeResId());

            // 3. تحديد لون مؤشر التوفر
            if (expert.isEstDisponible()) {
                indicateur.setBackgroundColor(Color.GREEN);
            } else {
                indicateur.setBackgroundColor(Color.RED);
            }

            // 4. إرجاع الستايل العادي قبل تطبيق الشرط
            convertView.setBackgroundColor(Color.WHITE);
            textTarif.setTextColor(Color.BLACK);

            textTarif.setPaintFlags(
                    textTarif.getPaintFlags()
                            & (~Paint.STRIKE_THRU_TEXT_FLAG)
            );

            // 5. إذا الخبير موش متوفر والسعر أكبر من 50
            if (!expert.isEstDisponible()
                    && expert.getTarifHoraire() > 50) {

                convertView.setBackgroundColor(Color.LTGRAY);
                textTarif.setTextColor(Color.RED);

                textTarif.setPaintFlags(
                        textTarif.getPaintFlags()
                                | Paint.STRIKE_THRU_TEXT_FLAG
                );
            }
        }

        return convertView;
    }
}
