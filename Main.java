
package p9;

public class Main {
    public static void main(String[] args) {
        System.out.println("no1");
        HewanKakidua ayam=new HewanKakidua("Ayam");
        HewanKakiEmpat musang=new HewanKakiEmpat("musang");
        HewanKakiEnam kalajengking=new HewanKakiEnam("kalajengking");
        HewanKakiDelapan laba_laba=new HewanKakiDelapan("laba laba");
        
        System.out.println("\n\nNo2");
        No2Segitiga s=new No2Segitiga(6, 9);
        System.out.println("luas segitiga:"+s.hitungLuas());
        
        System.out.println("\n\nNo3");
        No3Kubus k=new No3Kubus(6);
        System.out.println("volume kubus:"+k.hitungVolume());
        
        
        System.out.println("\n\nNo4");
        Kucing kc=new Kucing("tompel");
        kc.makan();
        System.out.println("Nama kucing:"+kc.display());
        
        System.out.println("\n\nNo5");
        Komik km=new Komik("Naruto", "Masashi Kishimoto");
        km.getInfoProduk();        
        Games g=new Games("GTA V", "Rockstar");
        g.getInfoProduk();
        
        
        System.out.println("\n\nNo6");
        No6Komik komik6 = new No6Komik(100, "One Piece", "Eiichiro Oda");
        komik6.getInfoProduk();
        
        No6Games games6 = new No6Games("100 Jam", "Minecraft", "Mojang");
        games6.getInfoProduk();
    }
}
