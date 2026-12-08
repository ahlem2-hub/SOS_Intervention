package com.example.sos_intervention;

import java.util.ArrayList;

// classe mt3 les liste des expert
public class ExpertData {


    public static ArrayList<Expert> getListeExperts() {
        ArrayList<Expert> liste = new ArrayList<>();

        liste.add(new Expert("Sami Ben Ali", "Plombier", 40.0, "21111222", "sami.plombier@email.tn", 36.8065, 10.1815, true, R.drawable.ic_launcher_foreground));
        liste.add(new Expert("Karim Trabelsi", "Serrurier", 65.0, "22333444", "karim.serrurier@email.tn", 36.8188, 10.1658, false, R.drawable.ic_launcher_foreground)); // Indispo + > 50DT (Gris + Barré)
        liste.add(new Expert("Mourad Gharbi", "Réparateur Machine à Café", 55.0, "55666777", "mourad.cafe@email.tn", 35.8256, 10.6369, true, R.drawable.ic_launcher_foreground));
        liste.add(new Expert("Anis Jlassi", "Réparateur Telecom", 35.0, "98111222", "anis.telecom@email.tn", 34.7406, 10.7603, false, R.drawable.ic_launcher_foreground)); // Indispo + <= 50DT (Normal)
        liste.add(new Expert("Hatem Mejri", "Électricien", 70.0, "24555666", "hatem.elec@email.tn", 36.8665, 10.1647, false, R.drawable.ic_launcher_foreground)); // Indispo + > 50DT (Gris + Barré)
        liste.add(new Expert("Nizar Hammami", "Plombier", 45.0, "50123456", "nizar.plomb@email.tn", 35.6781, 10.0963, true, R.drawable.ic_launcher_foreground));
        liste.add(new Expert("Walid Bouazizi", "Chauffagiste", 80.0, "99888777", "walid.chauff@email.tn", 36.8492, 10.2014, true, R.drawable.ic_launcher_foreground));
        liste.add(new Expert("Sofiene Ayari", "Serrurier", 50.0, "20444555", "sofiene.serr@email.tn", 35.7643, 10.8113, false, R.drawable.ic_launcher_foreground)); // Indispo + == 50DT (Normal)
        liste.add(new Expert("Mehdi Chaabane", "Vitrier", 60.0, "52999111", "mehdi.vitre@email.tn", 36.7989, 10.1753, false, R.drawable.ic_launcher_foreground)); // Indispo + > 50DT (Gris + Barré)
        liste.add(new Expert("Bilel Mansouri", "Réparateur Électroménager", 45.0, "97333222", "bilel.electro@email.tn", 35.8214, 10.6344, true, R.drawable.ic_launcher_foreground));
        liste.add(new Expert("Tarek Khelifi", "Climatisation", 75.0, "23777888", "tarek.clim@email.tn", 36.8901, 10.1872, true, R.drawable.ic_launcher_foreground));
        liste.add(new Expert("Yassine Dridi", "Réparateur Telecom", 30.0, "54111999", "yassine.tel@email.tn", 33.8815, 10.0982, true, R.drawable.ic_launcher_foreground));

        return liste;
    }
}