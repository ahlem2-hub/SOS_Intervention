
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

    private ArrayList<Expert> tousLesExperts;
    private ArrayList<Expert> expertsAffiches;

    private ExpertAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        switchDisponibles = findViewById(R.id.switchDisponibles);
        listViewExperts = findViewById(R.id.listViewExperts);

        // 1. إنشاء قائمة الخبراء
        tousLesExperts = new ArrayList<>();
        expertsAffiches = new ArrayList<>();

        // 2. إضافة الخبراء
        chargerExperts();

        // 3. نسخ الخبراء للقائمة المعروضة
        expertsAffiches.addAll(tousLesExperts);

        // 4. إنشاء Adapter مرة واحدة فقط
        adapter = new ExpertAdapter(this, expertsAffiches);
        listViewExperts.setAdapter(adapter);

        // 5. تغيير القائمة حسب حالة Switch
        switchDisponibles.setOnCheckedChangeListener((buttonView, isChecked) -> {

            // 6. تحديث القائمة المعروضة
            expertsAffiches.clear();

            if (isChecked) {

                // عرض الخبراء المتوفرين فقط
                for (Expert expert : tousLesExperts) {
                    if (expert.isEstDisponible()) {
                        expertsAffiches.add(expert);
                    }
                }

            } else {

                // عرض جميع الخبراء
                expertsAffiches.addAll(tousLesExperts);
            }

            // 7. تحديث Adapter الموجود دون إنشاء واحد جديد
            adapter.clear();
            adapter.addAll(expertsAffiches);
            adapter.notifyDataSetChanged();
        });

        // 8. عند الضغط على خبير نفتح DetailActivity
        listViewExperts.setOnItemClickListener((parent, view, position, id) -> {

            Expert expert = expertsAffiches.get(position);

            Intent intent = new Intent(MainActivity.this, DetailActivity.class);

            // 9. إرسال معلومات الخبير باستعمال WK
            intent.putExtra("WK_EXPERT_NOM", expert.getNom());
            intent.putExtra("WK_EXPERT_SPECIALITE", expert.getSpecialite());
            intent.putExtra("WK_EXPERT_TARIF", expert.getTarifHoraire());
            intent.putExtra("WK_EXPERT_TELEPHONE", expert.getTelephone());
            intent.putExtra("WK_EXPERT_EMAIL", expert.getEmail());
            intent.putExtra("WK_EXPERT_LATITUDE", expert.getLatitude());
            intent.putExtra("WK_EXPERT_LONGITUDE", expert.getLongitude());
            intent.putExtra("WK_EXPERT_DISPONIBLE", expert.isEstDisponible());
            intent.putExtra("WK_EXPERT_ICONE", expert.getIconeResId());

            // 10. إرسال ترتيب الخبير وعدد الخبراء في القائمة المعروضة
            intent.putExtra("WK_POSITION", position);
            intent.putExtra("WK_TOTAL", expertsAffiches.size());

            startActivity(intent);
        });
    }

    private void chargerExperts() {

        // 1. إضافة 12 خبير بمعلومات تجريبية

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
