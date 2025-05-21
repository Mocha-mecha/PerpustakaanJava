import java.util.*;

class Buku {
    String judul, penulis, kategori;
    boolean tersedia;

    Buku(String judul, String penulis, String kategori) {
        this.judul = judul;
        this.penulis = penulis;
        this.kategori = kategori;
        this.tersedia = true;
    }

    void tampilkanInfo() {
        System.out.println("Judul: " + judul + ", Penulis: " + penulis + ", Kategori: " + kategori + ", Status: " + (tersedia ? "Tersedia" : "Dipinjam"));
    }
}

public class PerpustakaanJava {
    static Scanner input = new Scanner(System.in);
    static ArrayList<Buku> daftarBuku = new ArrayList<>();
    static ArrayList<Buku> bukuDipinjam = new ArrayList<>();

    public static void main(String[] args) {
        inisialisasiBuku();
        int pilihan;
        do {
            System.out.println("\n===== Menu Perpustakaan =====");
            System.out.println("1. Lihat Daftar Buku");
            System.out.println("2. Pinjam Buku");
            System.out.println("3. Kembalikan Buku");
            System.out.println("4. Admin (Kelola Buku)");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine();
            switch (pilihan) {
                case 1: tampilkanDaftarBuku(); break;
                case 2: pinjamBuku(); break;
                case 3: kembalikanBuku(); break;
                case 4: menuAdmin(); break;
                case 5: System.out.println("Terima kasih telah menggunakan layanan perpustakaan."); break;
                default: System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 5);
    }

    static void inisialisasiBuku() {
        daftarBuku.add(new Buku("Laskar Pelangi", "Andrea Hirata", "Fiksi"));
        daftarBuku.add(new Buku("Dilan", "Pidi Baiq", "Fiksi"));
        daftarBuku.add(new Buku("Atomic Habits", "James Clear", "Non-Fiksi"));
        daftarBuku.add(new Buku("Sapiens", "Yuval Harari", "Non-Fiksi"));
        daftarBuku.add(new Buku("Java Programming", "Herbert Schildt", "Teknologi"));
        daftarBuku.add(new Buku("Clean Code", "Robert Martin", "Teknologi"));
        daftarBuku.add(new Buku("Sejarah Dunia", "E.H. Gombrich", "Sejarah"));
        daftarBuku.add(new Buku("Perang Dunia II", "Winston Churchill", "Sejarah"));
    }

    static void tampilkanDaftarBuku() {
        System.out.println("\n===== Daftar Buku =====");
        for (Buku b : daftarBuku) {
            b.tampilkanInfo();
        }
    }

    static void pinjamBuku() {
        while (true) {
            tampilkanDaftarBuku();
            System.out.print("Masukkan judul buku yang ingin dipinjam (ketik 'selesai' untuk berhenti): ");
            String judul = input.nextLine();
            if (judul.equalsIgnoreCase("selesai")) break;
            boolean ditemukan = false;
            for (Buku b : daftarBuku) {
                if (b.judul.equalsIgnoreCase(judul)) {
                    ditemukan = true;
                    if (b.tersedia) {
                        b.tersedia = false;
                        bukuDipinjam.add(b);
                        System.out.println("Buku berhasil dipinjam.");
                    } else {
                        System.out.println("Buku sedang dipinjam, coba judul lain.");
                    }
                    break;
                }
            }
            if (!ditemukan) System.out.println("Buku tidak ditemukan.");
        }
    }

    static void kembalikanBuku() {
        System.out.print("Masukkan judul buku yang dikembalikan: ");
        String judul = input.nextLine();
        for (Buku b : bukuDipinjam) {
            if (b.judul.equalsIgnoreCase(judul)) {
                System.out.print("Masukkan jumlah hari keterlambatan: ");
                int hari = input.nextInt();
                input.nextLine();
                b.tersedia = true;
                bukuDipinjam.remove(b);
                int denda = (hari > 7) ? (hari - 7) * 5000 : 0;
                System.out.println("Buku berhasil dikembalikan.");
                System.out.println("Struk Pengembalian:");
                System.out.println("Judul: " + b.judul);
                System.out.println("Status: " + (b.tersedia ? "Tersedia" : "Dipinjam"));
                System.out.println("Total Denda: Rp. " + denda);
                return;
            }
        }
        System.out.println("Buku tidak ditemukan dalam daftar peminjaman.");
    }

    static void menuAdmin() {
        int pilihan;
        do {
            System.out.println("\n===== Menu Admin =====");
            System.out.println("1. Tambah Buku");
            System.out.println("2. Ubah Buku");
            System.out.println("3. Hapus Buku");
            System.out.println("4. Kembali ke Menu Utama");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine();
            switch (pilihan) {
                case 1: tambahBuku(); break;
                case 2: ubahBuku(); break;
                case 3: hapusBuku(); break;
                case 4: return;
                default: System.out.println("Pilihan tidak valid.");
            }
        } while (true);
    }

    static void tambahBuku() {
        System.out.print("Judul: ");
        String judul = input.nextLine();
        System.out.print("Penulis: ");
        String penulis = input.nextLine();
        System.out.print("Kategori: ");
        String kategori = input.nextLine();
        daftarBuku.add(new Buku(judul, penulis, kategori));
        System.out.println("Buku berhasil ditambahkan.");
    }

    static void ubahBuku() {
        System.out.print("Masukkan judul buku yang ingin diubah: ");
        String judul = input.nextLine();
        for (Buku b : daftarBuku) {
            if (b.judul.equalsIgnoreCase(judul)) {
                System.out.print("Judul baru: ");
                b.judul = input.nextLine();
                System.out.print("Penulis baru: ");
                b.penulis = input.nextLine();
                System.out.print("Kategori baru: ");
                b.kategori = input.nextLine();
                System.out.println("Buku berhasil diubah.");
                return;
            }
        }
        System.out.println("Buku tidak ditemukan.");
    }

    static void hapusBuku() {
        System.out.print("Masukkan judul buku yang ingin dihapus: ");
        String judul = input.nextLine();
        Iterator<Buku> iterator = daftarBuku.iterator();
        while (iterator.hasNext()) {
            Buku b = iterator.next();
            if (b.judul.equalsIgnoreCase(judul)) {
                System.out.print("Yakin ingin menghapus buku ini? (y/n): ");
                String konfirmasi = input.nextLine();
                if (konfirmasi.equalsIgnoreCase("y")) {
                    iterator.remove();
                    System.out.println("Buku berhasil dihapus.");
                } else {
                    System.out.println("Penghapusan dibatalkan.");
                }
                return;
            }
        }
        System.out.println("Buku tidak ditemukan.");
    }
}
