import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TextAnalyzer {

    private Map<String, Integer> frequences;

    private StopwordFilter filtre;

    private int totalMots;
    private int totalMotsUniques;

    public TextAnalyzer(StopwordFilter filtre) {
        this.frequences = new HashMap<>();
        this.filtre = filtre;
        this.totalMots = 0;
        this.totalMotsUniques = 0;
    }

    public void analyserFichier(String cheminFichier) throws IOException {
        frequences.clear();
        totalMots = 0;

        BufferedReader lecteur = new BufferedReader(new FileReader(cheminFichier));
        String ligne;

        while ((ligne = lecteur.readLine()) != null) {
            String[] mots = ligne.split("\\s+");

            for (String motBrut : mots) {
                String mot = nettoyerMot(motBrut);

                if (mot.isEmpty() || mot.length() < 2) {
                    continue;
                }

                totalMots++;

                if (filtre != null && filtre.estStopword(mot)) {
                    continue;
                }

                frequences.put(mot, frequences.getOrDefault(mot, 0) + 1);
            }
        }

        lecteur.close();
        totalMotsUniques = frequences.size();
    }

    private String nettoyerMot(String mot) {
        return mot.toLowerCase().replaceAll("[^a-zàâäéèêëîïôùûüç]", "");
    }

    public List<WordFrequency> getMotsLesPlusFrequents(int n) {
        List<WordFrequency> liste = new ArrayList<>();
        for (Map.Entry<String, Integer> entree : frequences.entrySet()) {
            liste.add(new WordFrequency(entree.getKey(), entree.getValue()));
        }

        Collections.sort(liste);

        int limite = Math.min(n, liste.size());
        return liste.subList(0, limite);
    }

    public List<WordFrequency> getTousLesMots() {
        return getMotsLesPlusFrequents(frequences.size());
    }

    // Getters pour les statistiques 

    public int getTotalMots() {
        return totalMots;
    }

    public int getTotalMotsUniques() {
        return totalMotsUniques;
    }

    public Map<String, Integer> getFrequences() {
        return frequences;
    }
}
