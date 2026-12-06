package p9;

class No4Hewan {
    String nama;

    public No4Hewan(String nama) {
        this.nama = nama;
    }
    
    public void makan() {
        System.out.println(" MAKANNNNNN");
    }
}

class Kucing extends No4Hewan {

    public Kucing(String nama) {
        super(nama);
    }
    String display() {
        return this.nama;
    }
}