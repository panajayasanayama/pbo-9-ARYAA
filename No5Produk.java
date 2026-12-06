package p9;

public class No5Produk {
    String judul;
    String penulis;

    public No5Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public void getInfoProduk() {
        System.out.println("Judul: " + judul);
        System.out.println("Penulis: " + penulis);
    }
}

class Komik extends No5Produk {
    public Komik(String judul, String penulis) {
        super(judul, penulis);
    }
}

class Games extends No5Produk {
    public Games(String judul, String penulis) {
        super(judul, penulis);
    }
}