import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

public class StopwordFilter {

    private Set<String> stopwords;

    public StopwordFilter() {
        this.stopwords = new HashSet<>();
    }

    public void chargerDepuisFichier(String cheminFichier) throws IOException {
        BufferedReader lecteur = new BufferedReader(new FileReader(cheminFichier));
        String ligne;

        while ((ligne = lecteur.readLine()) != null) {
            String mot = ligne.trim().toLowerCase();
            if (!mot.isEmpty()) {
                stopwords.add(mot);
            }
        }

        lecteur.close();
        System.out.println("Stopwords chargés : " + stopwords.size() + " mot(s) exclu(s).");
    }

    public boolean estStopword(String mot) {
        return stopwords.contains(mot.toLowerCase());
    }

    public int getNombreStopwords() {
        return stopwords.size();
    }
}
