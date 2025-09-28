package uvsq.info.m1;

public class Main {
    public static void main(String[] args) {
        // Assertions pour les constructeurs
        Fraction f1 = new Fraction(3, 4);
        assert f1.toString().equals("3/4");

        Fraction f2 = new Fraction(5);
        assert f2.toString().equals("5/1");

        Fraction f3 = new Fraction();
        assert f3.toString().equals("0/1");

        // Conversion en double
        Fraction f4 = new Fraction(3, 2);
        assert f4.doubleValue() == 1.5;

        // Addition
        Fraction f5 = new Fraction(1, 2);
        Fraction f6 = new Fraction(1, 3);
        Fraction somme = f5.add(f6);
        assert somme.equals(new Fraction(5, 6));

        // Égalité
        Fraction f7 = new Fraction(2, 4);
        Fraction f8 = new Fraction(2, 4);
        assert f7.equals(f8);

        // Comparaison
        Fraction f9 = new Fraction(1, 3);
        Fraction f10 = new Fraction(2, 3);
        assert f9.compareTo(f10) < 0;
        assert f10.compareTo(f9) > 0;

        // Vérification Number
        Number aNumber = java.math.BigDecimal.ONE;
        Number anotherNumber = new Fraction(1, 2);
        assert Math.abs(aNumber.doubleValue() + anotherNumber.doubleValue() - 1.5) < 1E-8;

        System.out.println("Tous les tests sont passés !");
    }
}
