public class BukuCerita extends Produk {

    private String genre;

    public BukuCerita(String NamaProduk, String BukuCerita, String BukuNovel, int kodeBuku, String genre) {
        super(NamaProduk, BukuCerita, BukuNovel, kodeBuku);
        this.genre = genre;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void tampilInfo() {
        System.out.println("Nama Produk  : " + getNamaProduk());
        System.out.println("Buku Cerita  : " + getBukuCerita());
        System.out.println("Novel        : " + getBukuNovel());
        System.out.println("Kode Buku    : " + getkodeBuku());
        System.out.println("Genre        : " + genre);
    }
}