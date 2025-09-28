package uvsq.info.m1;

public class Fraction extends Number implements Comparable<Fraction> {
    // Déclaration des attributs
    private int numerateur;
    private int denominateur;

    // Constructeurs
    public Fraction(int numerateur, int denominateur) {
        this.numerateur = numerateur;
        this.denominateur = denominateur;
    }

    public Fraction(int numerateur) {
        this(numerateur, 1);
    }

    public Fraction() {
        this(0, 1);
    }

    // Constantes
    public static final Fraction ZERO = new Fraction(0, 1);
    public static final Fraction UN = new Fraction(1, 1);

    // Getters
    public int getNumerateur() { return numerateur; }
    public int getDenominateur() { return denominateur; }

    // Conversion en double
    @Override
    public double doubleValue() {
        return (double) numerateur / denominateur;
    }

    @Override
    public float floatValue() { return (float) doubleValue(); }

    @Override
    public int intValue() { return (int) doubleValue(); }

    @Override
    public long longValue() { return (long) doubleValue(); }

    // Addition
    public Fraction add(Fraction f) {
        int n = this.numerateur * f.denominateur + this.denominateur * f.numerateur;
        int d = this.denominateur * f.denominateur;
        return new Fraction(n, d);
    }

    // Equals
    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Fraction)) return false;
        Fraction f = (Fraction) obj;
        return this.numerateur == f.numerateur && this.denominateur == f.denominateur;
    }

    // Comparable
    @Override
    public int compareTo(Fraction f) {
        return Integer.compare(this.numerateur * f.denominateur, this.denominateur * f.numerateur);
    }

    // toString
    @Override
    public String toString() {
        return numerateur + "/" + denominateur;
    }
}
