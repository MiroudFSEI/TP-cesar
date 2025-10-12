package cesar;

import java.text.Normalizer;
import java.util.Scanner;

public class codecesar {

    // 🔹 Supprime les accents (é → e)
    public static String enleverAccents(String s) {
        return Normalizer.normalize(s, Normalizer.Form.NFD)
                         .replaceAll("\\p{M}", "");
    }

    // 🔹 Trouve la lettre la plus fréquente (A..Z)
    public static char lettreFrequent(String texte) {
        int[] freq = new int[26];
        String t = enleverAccents(texte).toUpperCase();

        for (char c : t.toCharArray()) {
            if (c >= 'A' && c <= 'Z') {
                freq[c - 'A']++;
            }
        }

        int max = 0;
        int indiceMax = 0;
        for (int i = 1; i < 26; i++) {
            if (freq[i] > freq[max]) {
                max = i;
                indiceMax = i;
            }
        }

        return (char) ('A' + indiceMax);
    }

    // 🔹 Calcule le décalage supposé (comme ta fonction decalage)
    public static int decalage(char lettre) {
        int dec;
        if (lettre >= 'a' && lettre <= 'z') {
            dec = Math.abs(lettre - 'e');
        } else if (lettre >= 'A' && lettre <= 'Z') {
            dec = Math.abs(lettre - 'E');
        } else {
            dec = -1;
        }
        return dec;
    }

    // 🔹 Fonction de déchiffrement
    public static String decodage(String texte, int dec) {
        StringBuilder resultat = new StringBuilder();

        for (char c : texte.toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                resultat.append((char) ((c - 'a' - dec + 26) % 26 + 'a'));
            } else if (c >= 'A' && c <= 'Z') {
                resultat.append((char) ((c - 'A' - dec + 26) % 26 + 'A'));
            } else {
                resultat.append(c); // garde ponctuation et espace
            }
        }

        return resultat.toString();
    }

    // 🔹 Programme principal
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Donner le texte chiffré : ");
        String code_chifre = sc.nextLine();
        sc.close();

        System.out.println("\nTexte chiffré : " + code_chifre);

        // Étape 1 : trouver la lettre la plus fréquente
        char rep = lettreFrequent(code_chifre);
        System.out.println("\nLa lettre la plus fréquente : " + rep);

        // Étape 2 : calculer le décalage supposé (vers 'E')
        int dec = decalage(rep);
        System.out.println("\nLe décalage supposé : " + dec);

        // Étape 3 : déchiffrer le texte
        String code_dechifre = decodage(code_chifre, dec);
        System.out.println("\nTexte déchiffré : " + code_dechifre);
    }
}
