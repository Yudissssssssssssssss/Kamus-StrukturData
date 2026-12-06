import java.util.HashMap;

public class KamusData {
    public static HashMap<String, String> buatKamus() {
        HashMap<String, String> data = new HashMap<>();

        String[][] entri = {
                {"apple", "apel"}, {"book", "buku"}, {"cat", "kucing"}, {"dog", "anjing"},
                {"house", "rumah"}, {"water", "air"}, {"food", "makanan"}, {"school", "sekolah"},
                {"teacher", "guru"}, {"student", "siswa"}, {"friend", "teman"}, {"family", "keluarga"},
                {"mother", "ibu"}, {"father", "ayah"}, {"brother", "saudara laki-laki"}, {"sister", "saudara perempuan"},
                {"child", "anak"}, {"man", "pria"}, {"woman", "wanita"}, {"person", "orang"},
                {"world", "dunia"}, {"country", "negara"}, {"city", "kota"}, {"village", "desa"},
                {"road", "jalan"}, {"car", "mobil"}, {"bus", "bus"}, {"train", "kereta"},
                {"bicycle", "sepeda"}, {"airplane", "pesawat"}, {"boat", "perahu"}, {"computer", "komputer"},
                {"phone", "telepon"}, {"table", "meja"}, {"chair", "kursi"}, {"door", "pintu"},
                {"window", "jendela"}, {"room", "kamar"}, {"bed", "tempat tidur"}, {"kitchen", "dapur"},
                {"bathroom", "kamar mandi"}, {"garden", "taman"}, {"tree", "pohon"}, {"flower", "bunga"},
                {"leaf", "daun"}, {"grass", "rumput"}, {"sun", "matahari"}, {"moon", "bulan"},
                {"star", "bintang"}, {"sky", "langit"}, {"cloud", "awan"}, {"rain", "hujan"},
                {"wind", "angin"}, {"fire", "api"}, {"earth", "bumi"}, {"sea", "laut"},
                {"river", "sungai"}, {"mountain", "gunung"}, {"beach", "pantai"}, {"animal", "hewan"},
                {"bird", "burung"}, {"fish", "ikan"}, {"horse", "kuda"}, {"cow", "sapi"},
                {"chicken", "ayam"}, {"egg", "telur"}, {"bread", "roti"}, {"rice", "nasi"},
                {"milk", "susu"}, {"coffee", "kopi"}, {"tea", "teh"}, {"fruit", "buah"},
                {"vegetable", "sayuran"}, {"orange", "jeruk"}, {"banana", "pisang"}, {"mango", "mangga"},
                {"grape", "anggur"}, {"sugar", "gula"}, {"salt", "garam"}, {"morning", "pagi"},
                {"afternoon", "siang"}, {"evening", "sore"}, {"night", "malam"}, {"day", "hari"},
                {"week", "minggu"}, {"month", "bulan"}, {"year", "tahun"}, {"time", "waktu"},
                {"today", "hari ini"}, {"tomorrow", "besok"}, {"yesterday", "kemarin"}, {"happy", "bahagia"},
                {"sad", "sedih"}, {"angry", "marah"}, {"tired", "lelah"}, {"hungry", "lapar"},
                {"thirsty", "haus"}, {"big", "besar"}, {"small", "kecil"}, {"long", "panjang"},
                {"short", "pendek"}, {"good", "baik"}, {"bad", "buruk"}, {"new", "baru"},
                {"old", "tua atau lama"}, {"hot", "panas"}, {"cold", "dingin"}, {"fast", "cepat"},
                {"slow", "lambat"}, {"beautiful", "indah"}, {"clean", "bersih"}, {"dirty", "kotor"},
                {"easy", "mudah"}, {"difficult", "sulit"}, {"read", "membaca"}, {"write", "menulis"},
                {"speak", "berbicara"}, {"listen", "mendengarkan"}, {"eat", "makan"}, {"drink", "minum"}
        };

        for (String[] pasangan : entri) {
            data.put(pasangan[0], pasangan[1]);
        }

        return data;
    }
}