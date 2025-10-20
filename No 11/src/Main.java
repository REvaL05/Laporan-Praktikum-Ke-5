public class Main {
    public static void main(String[] args) {
        Mahasiswa[] mhs = {
            new Mahasiswa("King Zaki", 95),
            new Mahasiswa("Prince Ardi", 85),
            new Mahasiswa("Ajudan Farrash", 60)
        };

        for (Mahasiswa m : mhs) {
            System.out.println("Nama: " + m.getNama() + " - Nilai: " + m.getNilai());
        }

        Mahasiswa tertinggi = mhs[0];
        for (Mahasiswa m : mhs) {
            if (m.getNilai() > tertinggi.getNilai()) {
                tertinggi = m;
            }
        }

        System.out.println("Mahasiswa dengan nilai tertinggi: " + tertinggi.getNama() + " (" + tertinggi.getNilai() + ")");
    }
}