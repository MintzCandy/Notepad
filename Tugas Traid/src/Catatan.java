public class Catatan {
    private final int id;
    private final String judul;
    private final String isi;

    public Catatan(int id, String judul, String isi) {
        this.id = id;
        this.judul = judul;
        this.isi = isi;
    }

    public int getId() {
        return id;
    }

    public String getJudul() {
        return judul;
    }

    public String getIsi() {
        return isi;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | " + judul;
    }
}
