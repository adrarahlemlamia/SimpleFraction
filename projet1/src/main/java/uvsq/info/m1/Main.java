package uvsq.info.m1;

public class Main {
    public static void main(String[] args) {
        // Création d'une fraction 3/4
        Fraction f = new Fraction(3, 4);

        // Assertions pour tester les getters
        assert f.getNumerateur() == 3 : "Numérateur incorrect";
        assert f.getDenominateur() == 4 : "Dénominateur incorrect";

        // Affichage
        System.out.println("Fraction f : " + f); // Affiche 3/4

        System.out.println("Tous les tests sont passés !");
    }
}
