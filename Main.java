import java.io.IOException;
import java.util.List;

public class Main {

    private static final int NB_MOTS_PAR_DEFAUT = 10;

    public static void main(String[] args) {

        if (args.length < 1) {
            System.out.println("Usage : java Main <fichier_texte> [fichier_stopwords] [nombre_mots]");
            System.out.println("Exemple : java Main data/texte.txt data/stopwords.txt 10");
            System.exit(1);
        }

        String cheminTexte     = args[0];
        String cheminStopwords = (args.length >= 2) ? args[1] : null;
        int nbMots             = NB_MOTS_PAR_DEFAUT;

        if (args.length >= 3) {
            try {
                nbMots = Integer.parseInt(args[2]);
                if (nbMots <= 0) {
                    System.out.println("Erreur : le nombre de mots doit être positif.");
                    System.exit(1);
                }
            } catch (NumberFormatException e) {
                System.out.println("Erreur : '" + args[2] + "' n'est pas un nombre valide.");
                System.exit(1);
            }
        }

        StopwordFilter filtre = new StopwordFilter();

        if (cheminStopwords != null) {
            try {
                filtre.chargerDepuisFichier(cheminStopwords);
            } catch (IOException e) {
                System.out.println("Avertissement : impossible de lire le fichier de stopwords '"
                        + cheminStopwords + "'. Analyse sans filtre.");
            }
        }

        TextAnalyzer analyseur = new TextAnalyzer(filtre);

        try {
            System.out.println("\nAnalyse du fichier : " + cheminTexte);
            System.out.println("--------------------------------------");
            analyseur.analyserFichier(cheminTexte);
        } catch (IOException e) {
            System.out.println("Erreur : impossible de lire le fichier texte '" + cheminTexte + "'.");
            System.out.println("Vérifiez que le fichier existe et que le chemin est correct.");
            System.exit(1);
        }

        System.out.println("Mots totaux lus         : " + analyseur.getTotalMots());
        System.out.println("Mots uniques (filtrés)  : " + analyseur.getTotalMotsUniques());
        System.out.println();

        List<WordFrequency> motsPlusFrequents = analyseur.getMotsLesPlusFrequents(nbMots);

        afficherResultats(motsPlusFrequents, nbMots);

        try {
            Exporter.exporterTxt(
                analyseur.getTousLesMots(),
                "resultats.txt",
                analyseur.getTotalMots()
            );

            Exporter.exporterCsv(
                analyseur.getTousLesMots(),
                "mots_frequents.csv"
            );

        } catch (IOException e) {
            System.out.println("Avertissement : impossible d'écrire les fichiers d'export : " + e.getMessage());
        }

        System.out.println("\nAnalyse terminée.");
    }

    private static void afficherResultats(List<WordFrequency> mots, int nbMots) {
        System.out.println("==============================================");
        System.out.printf("  TOP %d - MOTS LES PLUS FRÉQUENTS%n", nbMots);
        System.out.println("==============================================");
        System.out.printf("%-5s %-20s %s%n", "Rang", "Mot", "Fréquence");
        System.out.println("----------------------------------------------");

        if (mots.isEmpty()) {
            System.out.println("Aucun mot trouvé après filtrage.");
        } else {
            for (int i = 0; i < mots.size(); i++) {
                WordFrequency wf = mots.get(i);
                System.out.printf("%-5d %-20s %d%n", (i + 1), wf.getMot(), wf.getFrequence());
            }
        }

        System.out.println("==============================================");
        System.out.println();
    }
}
