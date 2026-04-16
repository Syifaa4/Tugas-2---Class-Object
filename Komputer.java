public class Komputer { //1. Deklarasi class dengan nama Komputer
    //2. Atribut(variabel Instance) dari class 
    // Deklarasi variabel dengan tipe data String untuk menyimpan jenis komputer dan merk komputer
    String Jenis_Komputer;
    private String merk;

    //3. Method setter untuk mengisisi nilai atribut
    public void setDataKomputer (String jenis, String merk){
        Jenis_Komputer = jenis;
        this.merk = merk;        
    }
    //4. Method getter untuk mengambil nilai atribut
    public String getJenis(){
        return Jenis_Komputer;
    }
    //5. Method getter untuk mengambil nilai atribut merk
    public String getMerk(){
        return merk;
    }

    public static void main(String[] args) {
        Komputer mykom = new Komputer(); //6. Membuat objek(instansiasi) dari class Komputer dengan nama mykom
        mykom.setDataKomputer("LAPTOP", "MACBOOK"); //7. Mengisi data ke dalam objek menggunakan method setter setDataKomputer dengan parameter jenis "LAPTOP" dan merk "MACBOOK"
        System.out.println(mykom.getJenis()); //8. Menampilkan jenis komputer ke layar
        System.out.println(mykom.getMerk()); //9. Menampilkan merk komputer ke layar
    }
}    