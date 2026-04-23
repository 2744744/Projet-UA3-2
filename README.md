# Projet 2 — Analyse de texte simple

## Description
Programme Java qui analyse un fichier texte pour compter la fréquence de chaque mot,
afficher les mots les plus fréquents, et filtrer les mots courants (stopwords).

## Membres du groupe
- [Ali Assabbane]


## Fonctionnalités développées
1. **Lecture du fichier texte** 
2. **Comptage des mots** 
3. **Filtrage des stopwords** 
4. **Affichage des mots les plus fréquents** 
5. **Export des résultats (BONUS)** 

## Structure du projet
```
projet_analyse_texte/
├── src/
│   ├── Main.java          
│   ├── TextAnalyzer.java   
│   ├── StopwordFilter.java 
│   ├── WordFrequency.java 
│   └── Exporter.java      
├── data/
│   ├── texte.txt          
│   └── stopwords.txt      
├── README.md
└── contributions.txt
```

## Instructions d'exécution

### 1. Compiler
```bash
javac -d out src/*.java
```

### 2. Exécuter
```bash
java -cp out Main data/texte.txt

java -cp out Main data/texte.txt data/stopwords.txt

java -cp out Main data/texte.txt data/stopwords.txt 20
```

### 3. Résultats
Après l'exécution, deux fichiers sont générés automatiquement :
- `resultats.txt` — résultats lisibles en format tableau
- `mots_frequents.csv` — résultats en format CSV (rang,mot,fréquence)

