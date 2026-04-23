import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class Exporter {

    public static void exporterTxt(List<WordFrequency> mots, String cheminFichier, int totalMots)
            throws IOException {

        BufferedWriter ecrivain = new BufferedWriter(new FileWriter(cheminFichier));

        // En-tête du fichier
        ecrivain.write("==============================================");
        ecrivain.newLine();
        ecrivain.write("  RÉSULTATS DE L'ANALYSE DE TEXTE");
        ecrivain.newLine();
        ecrivain.write("==============================================");
        ecrivain.newLine();
        ecrivain.write("Total de mots analysés : " + totalMots);
        ecrivain.newLine();
        ecrivain.write("Mots uniques (hors stopwords) : " + mots.size());
        ecrivain.newLine();
        ecrivain.write("----------------------------------------------");
        ecrivain.newLine();
        ecrivain.write(String.format("%-5s %-20s %s", "Rang", "Mot", "Fréquence"));
        ecrivain.newLine();
        ecrivain.write("----------------------------------------------");
        ecrivain.newLine();

        // Contenu : un mot par ligne
        for (int i = 0; i < mots.size(); i++) {
            WordFrequency wf = mots.get(i);
            ecrivain.write(String.format("%-5d %-20s %d", (i + 1), wf.getMot(), wf.getFrequence()));
            ecrivain.newLine();
        }

        ecrivain.write("==============================================");
        ecrivain.newLine();

        ecrivain.close();
        System.out.println("Résultats exportés dans : " + cheminFichier);
    }

    public static void exporterCsv(List<WordFrequency> mots, String cheminFichier)
            throws IOException {

        BufferedWriter ecrivain = new BufferedWriter(new FileWriter(cheminFichier));

        // En-tête CSV
        ecrivain.write("rang,mot,frequence");
        ecrivain.newLine();

        // Données
        for (int i = 0; i < mots.size(); i++) {
            WordFrequency wf = mots.get(i);
            ecrivain.write((i + 1) + "," + wf.getMot() + "," + wf.getFrequence());
            ecrivain.newLine();
        }

        ecrivain.close();
        System.out.println("Export CSV créé : " + cheminFichier);
    }
}
