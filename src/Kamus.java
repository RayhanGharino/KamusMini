import java.util.HashMap;

/** Data kamus Inggris -> Indonesia yang disimpan di HashMap. */
public class Kamus {
    private final HashMap<String, String> data = new HashMap<>();

    private static final String KOSAKATA =
        "apple=apel;banana=pisang;orange=jeruk;mango=mangga;grape=anggur;watermelon=semangka;"
      + "pineapple=nanas;coconut=kelapa;rice=nasi;bread=roti;egg=telur;milk=susu;water=air;"
      + "coffee=kopi;tea=teh;sugar=gula;salt=garam;meat=daging;fish=ikan;chicken=ayam;"
      + "cat=kucing;dog=anjing;cow=sapi;goat=kambing;horse=kuda;bird=burung;elephant=gajah;"
      + "tiger=harimau;lion=singa;monkey=monyet;snake=ular;rabbit=kelinci;mouse=tikus;"
      + "house=rumah;door=pintu;window=jendela;roof=atap;floor=lantai;wall=dinding;"
      + "table=meja;chair=kursi;bed=tempat tidur;kitchen=dapur;bathroom=kamar mandi;"
      + "book=buku;pen=pulpen;pencil=pensil;paper=kertas;bag=tas;school=sekolah;"
      + "teacher=guru;student=murid;lesson=pelajaran;library=perpustakaan;exam=ujian;"
      + "father=ayah;mother=ibu;brother=saudara laki-laki;sister=saudara perempuan;"
      + "child=anak;friend=teman;family=keluarga;doctor=dokter;farmer=petani;"
      + "head=kepala;hair=rambut;eye=mata;nose=hidung;mouth=mulut;ear=telinga;hand=tangan;"
      + "foot=kaki;tooth=gigi;heart=jantung;"
      + "red=merah;blue=biru;green=hijau;yellow=kuning;black=hitam;white=putih;"
      + "one=satu;two=dua;three=tiga;four=empat;five=lima;six=enam;seven=tujuh;"
      + "eight=delapan;nine=sembilan;ten=sepuluh;"
      + "eat=makan;drink=minum;sleep=tidur;walk=berjalan;run=berlari;read=membaca;"
      + "write=menulis;speak=berbicara;listen=mendengarkan;see=melihat;buy=membeli;"
      + "sell=menjual;open=membuka;close=menutup;study=belajar;work=bekerja;swim=berenang;"
      + "big=besar;small=kecil;hot=panas;cold=dingin;new=baru;old=tua;good=baik;bad=buruk;"
      + "happy=senang;sad=sedih;fast=cepat;slow=lambat;"
      + "sun=matahari;moon=bulan;star=bintang;sky=langit;rain=hujan;wind=angin;tree=pohon;"
      + "flower=bunga;mountain=gunung;river=sungai;sea=laut;fire=api;stone=batu";

    public Kamus() {
        for (String pasangan : KOSAKATA.split(";")) {
            String[] kv = pasangan.split("=");
            data.put(kv[0], kv[1]);
        }
    }

    /** Mencari arti kata. Huruf besar/kecil dan spasi di tepi diabaikan. */
    public String terjemahkan(String kata) throws KataTidakDitemukanException {
        String arti = data.get(kata.trim().toLowerCase(java.util.Locale.ROOT));
        if (arti == null) {
            throw new KataTidakDitemukanException();
        }
        return arti;
    }

    public int jumlahKata() {
        return data.size();
    }
}
