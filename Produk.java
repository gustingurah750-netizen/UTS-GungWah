public class Produk {
private String NamaProduk;
private String BukuCerita;
private String BukuNovel;
private int kodeBuku;
    
public Produk (String NamaProduk, String BukuCerita, String BukuNovel, int kodeBuku) {
this.NamaProduk= NamaProduk;
this.BukuCerita= BukuCerita;
this.BukuNovel= BukuNovel;
this.kodeBuku= kodeBuku;   
}
public String getNamaProduk (){
    return NamaProduk;
}
public void setNamaProduk (String NamaProduk) {
    this.NamaProduk= NamaProduk;
}

public String getBukuCerita (){
    return BukuCerita;
}
public void setBukuCerita (String BukuCerita){
    this.BukuCerita=BukuCerita;
}
public String getBukuNovel (){
    return BukuNovel;
}
public void setBukuNovel (String BukuNovel){
    this.BukuNovel=BukuNovel;

    
}public int getkodeBuku (){
   return kodeBuku;
}
public void setkodeBuku (int kodeBuku){
   this.kodeBuku=kodeBuku;
}

}