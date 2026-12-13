package Ecole;
public class Main {
    public static void main(String[] args) {

        // Création des étudiants

        Etudiant e1 = new Etudiant(
            "Ali", "Ben Salah", "ali@gmail.com", "E001");
        Etudiant e2 = new Etudiant(
            "Sara", "Ahmed", "sara@gmail.com", "E002");
        // Ajout des notes

        e1.ajouterNote(15);

        e1.ajouterNote(17);

        e2.ajouterNote(12);
        e2.ajouterNote(14);
        // Création des enseignant
        Enseignant ens1 = new Enseignant(
            "Ahmed", "Trabelsi", "ahmed@gmail.com",
            "Java", 20);
        Enseignant ens2 = new Enseignant(
            "Mouna", "Ben Ali", "mouna@gmail.com",
            "Python", 18);
        // Tableau polymorphique
        Personne[] personnes = 
        	{ e1, e2, ens1, ens2} ;
        // Affichage des informations
        for (Personne p : personnes) {
            System.out.println("----------------------");
            p.afficherInfos();
            System.out.println();}}}
