package p9;

class No6Produk {
    String judul;
    String penulis;

    public No6Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public void getInfoProduk() {
        System.out.println("Judul: " + judul);
        System.out.println("Penulis: " + penulis);
    }
}

class No6Komik extends No6Produk {
    int jumlahHalaman;

    public No6Komik(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis); 
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public void getInfoProduk() {
        super.getInfoProduk();
        System.out.println("Jumlah Halaman: " + jumlahHalaman);
    }
}

class No6Games extends No6Produk {
    String waktuMain;

    public No6Games(String waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    public void getInfoProduk() {
        super.getInfoProduk();
        System.out.println("Waktu Main: " + waktuMain);
    }
}