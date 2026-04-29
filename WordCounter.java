import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * WordCounter - Programme de comptage de mots
 * 
 * Ce programme lit un fichier texte ligne par ligne,
 * sépare chaque ligne par des espaces et comptabilise
 * le nombre total de mots dans le fichier.
 * 
 * @author Etudiant
 * @version 1.0
 */
public class WordCounter {

    /**
     * Compte le nombre de mots dans un fichier donné.
     * 
     * @param filePath Le chemin vers le fichier à analyser
     * @return Le nombre total de mots, ou -1 en cas d'erreur
     */
    public static int countWords(String filePath) {
        int totalWords = 0; // Compteur total de mots

        try {
            // Utilisation du File Scanner pour lire le fichier
            File file = new File(filePath);
            Scanner fileScanner = new Scanner(file);

            // Boucle qui lit chaque ligne du fichier
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine(); // Lire la ligne dans une String

                // Ignorer les lignes vides
                if (line.trim().isEmpty()) {
                    continue;
                }

                // Séparer la chaîne en utilisant l'espace comme délimiteur
                // \\s+ gère les espaces multiples, tabulations, etc.
                String[] words = line.trim().split("\\s+");

                // Compter le nombre de mots via la longueur du tableau
                int wordsInLine = words.length;

                // Afficher le détail de chaque ligne (facultatif, utile pour les tests)
                System.out.println("Ligne : \"" + line + "\" → " + wordsInLine + " mot(s)");

                // Additionner les mots de cette ligne au total
                totalWords += wordsInLine;
            }

            fileScanner.close(); // Fermer le scanner après utilisation

        } catch (FileNotFoundException e) {
            // Gestion de l'erreur si le fichier est introuvable
            System.err.println("Erreur : Fichier introuvable → " + filePath);
            return -1;
        }

        return totalWords;
    }

    /**
     * Point d'entrée du programme.
     * Demande le chemin du fichier à l'utilisateur et affiche le résultat.
     */
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        System.out.println("=== Programme de Comptage de Mots ===");
        System.out.print("Entrez le chemin du fichier à analyser : ");

        String filePath = userInput.nextLine().trim();

        System.out.println("\n--- Analyse en cours... ---");

        // Lancer le comptage
        int result = countWords(filePath);

        System.out.println("-----------------------------------");

        // Afficher le nombre total de mots
        if (result >= 0) {
            System.out.println("Nombre total de mots : " + result);
        } else {
            System.out.println("Impossible de lire le fichier.");
        }

        userInput.close();
    }
}
