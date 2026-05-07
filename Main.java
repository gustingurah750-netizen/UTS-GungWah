//I Gusti Ngurah Agung Wahyu Suputra
//2515101025
public class Main {
    public static void main(String[] args) {


        BukuCerita bf = new BukuCerita(
                "Kancil dan Buaya",
                "Buku Cerita",
                "Novel Petualangan",
                101,
                "Fantasy"
        );

        BukuNovel nv = new BukuNovel(
                "Laskar Pelangi",
                "Buku Cerita",
                "Novel Pendidikan",
                202,
                "Andrea Hirata"
        );

       
        Transaksi tr = new Transaksi(
                "Wahyu",
                "M-Banking",
                150000
        );

        
        System.out.println("===== DATA BUKU FIKSI =====");
        bf.tampilInfo();

        System.out.println();

        System.out.println("===== DATA NOVEL =====");
        nv.tampilInfo();

        System.out.println();

        System.out.println("===== DATA TRANSAKSI =====");
        tr.tampilTransaksi();
    }
}
