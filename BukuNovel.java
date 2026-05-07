public class BukuNovel extends Produk {

    private String penulis;

    public BukuNovel(String NamaProduk, String BukuCerita, String BukuNovel, int kodeBuku, String penulis) {
        super(NamaProduk, BukuCerita, BukuNovel, kodeBuku);
        this.penulis = penulis;
    }

    public String getPenulis() {
        return penulis;
    }

    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }

    public void tampilInfo() {
        System.out.println("Nama Produk  : " + getNamaProduk());
        System.out.println("Buku Cerita  : " + getBukuCerita());
        System.out.println("Novel        : " + getBukuNovel());
        System.out.println("Kode Buku    : " + getkodeBuku());
        System.out.println("Penulis      : " + penulis);
    }
}