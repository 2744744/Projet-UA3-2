public class WordFrequency implements Comparable<WordFrequency> {

    private String mot;
    private int frequence;

    public WordFrequency(String mot, int frequence) {
        this.mot = mot;
        this.frequence = frequence;
    }

    // Getters

    public String getMot() {
        return mot;
    }

    public int getFrequence() {
        return frequence;
    }

    @Override
    public int compareTo(WordFrequency autre) {
        return Integer.compare(autre.frequence, this.frequence); // décroissant
    }

    @Override
    public String toString() {
        return mot + " : " + frequence;
    }
}
