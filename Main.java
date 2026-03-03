import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        BukuDAO dao = new BukuDAO();

        int pilih = 0;

        // Perulangan menu agar program bisa dijalankan terus
        // sampai user memilih menu keluar (4)
        while (pilih != 4) {

            System.out.println("\n=== SISTEM PERPUSTAKAAN ===");
            System.out.println("1. Tambah Buku");
            System.out.println("2. Tampilkan Buku");
            System.out.println("3. Hapus Buku");
            System.out.println("4. Keluar");
            System.out.print("Pilih: ");

            pilih = input.nextInt();
            input.nextLine();

            // Menu tambah buku
            if (pilih == 1) {

                System.out.print("Judul: ");
                String j = input.nextLine();

                System.out.print("Penulis: ");
                String p = input.nextLine();

                System.out.print("Tahun: ");
                int t = input.nextInt();
                input.nextLine();

                dao.tambahBuku(new Buku(j, p, t));

            }
            // Menu menampilkan buku
            else if (pilih == 2) {

                dao.tampilkanBuku();

            }
            // Menu menghapus buku berdasarkan ID
            else if (pilih == 3) {

                // User memasukkan ID buku yang ingin dihapus
                System.out.print("Masukkan ID buku yang akan dihapus: ");
                int id = input.nextInt();
                input.nextLine();

                // Memanggil method hapusBuku() dari BukuDAO
                dao.hapusBuku(id);

            }
            // Menu keluar program
            else if (pilih == 4) {

                System.out.println("Program selesai.");

            }
            // Jika input tidak sesuai menu
            else {

                System.out.println("Pilihan tidak valid!");

            }
        }

        input.close();
    }
}