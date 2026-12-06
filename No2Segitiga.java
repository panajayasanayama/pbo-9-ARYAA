package p9;

public class No2Segitiga {
    protected double alas;
    protected double tinggi;

    public No2Segitiga(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }

    public double hitungLuas() {
        return 0.5 * this.alas * this.tinggi;
    }
}