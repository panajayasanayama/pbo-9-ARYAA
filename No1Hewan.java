
package p9;

public class No1Hewan{
    String nama;

    public No1Hewan(String nama) {
        this.nama = nama;
    }
       
    void HewanApa(){
        System.out.println();
    }
}
class HewanKakidua extends No1Hewan{

    public HewanKakidua(String nama) {
        super(nama);
        System.out.println("Hewan Kaki Dua:"+nama);
    }
    
}
class HewanKakiEmpat extends No1Hewan{

    public HewanKakiEmpat(String nama) {
        super(nama);
      System.out.println("Hewan Kaki empat:"+nama);
    }

}
class HewanKakiEnam extends No1Hewan{

    public HewanKakiEnam(String nama) {
        super(nama);
        System.out.println("Hewan Kaki Enam:"+nama);
    }
}
class HewanKakiDelapan extends No1Hewan{

    public HewanKakiDelapan(String nama) {
        super(nama);
        System.out.println("Hewan Kaki Delapan:"+nama);
    }
}
