package uvsq.info.m1;

public class Fraction {
    // Attributs représentant le numérateur et le dénominateur
    private int numerateur;
    private int denominateur;

    // Constructeur pour initialiser la fraction
    public Fraction(int numerateur, int denominateur) {
        if (denominateur == 0) {
            throw new IllegalArgumentException("Le dénominateur ne peut pas être zéro.");
        }
        this.numerateur = numerateur;
        this.denominateur = denominateur;
    }

    // Getters
    public int getNumerateur() {
        return numerateur;
    }

    public int getDenominateur() {
        return denominateur;
    }

    // Setter optionnel si besoin
    public void setNumerateur(int numerateur) {
        this.numerateur = numerateur;
    }

    public void setDenominateur(int denominateur) {
        if (denominateur == 0) {
            throw new IllegalArgumentException("Le dénominateur ne peut pas être zéro.");
        }
        this.denominateur = denominateur;
    }

    @Override
    public String toString() {
        return numerateur + "/" + denominateur;
    }
}
