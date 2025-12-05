public class Main {
   public static void main(String[]args){

        System.out.println("============================");
        System.out.println("LIBRARY MANAGEMENT SYSTEM");
        System.out.println("============================\n");

        System.out.println("=== REGISTRASI ANGGOTA ===");

        Member m1 = new Member("Alice Johnson", "alice.j@email.com",
                "081234567890", 2020, "Platinum");
        Member m2 = new Member("Bob Smith", "bob.smith@email.com",
                "081298765432", 2022, "Gold");
        Member m3 = new Member("Charlie Brown", "charlie.b@email.com",
                "081223456789", 2024, "Silver");
        Member m4 = new Member("Diana Prince", "diana.p@email.com",
                "081287654321", 2021, "Gold");

       Member[] members = {m1,m2,m3,m4};

        for (Member m : members)
            System.out.println("Anggota berhasil ditambahkan: " +
                    m.getMemberId() + " - " + m.getName() +
                    " (" + m.getMembershipType() + ")");

        System.out.println("\n=== REGISTRASI BUKU ===");

        Book b1 = new Book("The Great Gatsby", "F. Scott Fitzgerald", "Fiction", 1925, 5);
        Book b2 = new Book("Clean Code", "Robert C. Martin", "Technology", 2008, 8);
        Book b3 = new Book("Sapiens", "Yuval Noah Harari", "History", 2011, 6);
        Book b4 = new Book("1984", "George Orwell", "Fiction", 1949, 4);
        Book b5 = new Book("The Pragmatic Programmer", "Hunt & Thomas", "Technology", 1999, 3);
        Book b6 = new Book("Atomic Habits", "James Clear", "Non-Fiction", 2018, 10);

        Book[] books = {b1, b2, b3, b4, b5, b6};

        for (Book b : books)
            System.out.println("Buku berhasil ditambahkan: " +
                    b.getBookId() + " - \"" + b.getTitle() +
                    "\" by " + b.getAuthor());

        System.out.println("\n=== TRANSAKSI PEMINJAMAN ===");

        Transaction t1 = new Transaction(m1, b2, "01-12-2025", 14);
        Transaction t2 = new Transaction(m2, b1, "05-12-2025", 14);
        Transaction t3 = new Transaction(m3, b3, "10-11-2025", 14);
        Transaction t4 = new Transaction(m4, b4, "20-11-2025", 14);

        Transaction[] trx = {t1, t2, t3, t4};

        System.out.println("Peminjaman berhasil: " + m1.getName() + " meminjam \"Clean Code\"");
        System.out.println("Peminjaman berhasil: " + m2.getName() + " meminjam \"The Great Gatsby\"");
        System.out.println("Peminjaman berhasil: " + m3.getName() + " meminjam \"Sapiens\"");
        System.out.println("Peminjaman berhasil: " + m4.getName() + " meminjam \"1984\"");

        System.out.println("\n=== PENGEMBALIAN BUKU ===");

        t3.processReturn("04-12-2025");
        System.out.println( m3.getName() + " mengembalikan \"Sapiens\"");
        System.out.println("Terlambat: 10 hari | Denda: Rp " + (int)t3.getLateFee());

        t4.processReturn("03-12-2025");
        System.out.println(m4.getName() + " mengembalikan \"1984\"");
        System.out.println("Tepat Waktu | Denda: Rp " + (int)t4.getLateFee());

        System.out.println("\n============================");
        System.out.println("DAFTAR ANGGOTA PERPUSTAKAAN");
        System.out.println("==============================");

        for (Member m : members) m.displayInfo();

        System.out.println("Total Anggota Terdaftar: " + Member.getTotalMembers());

        System.out.println("\n====================");
        System.out.println("DAFTAR KOLEKSI BUKU");
        System.out.println("======================");

        for (Book b : books) b.displayBookInfo();

        System.out.println("Total Buku Terdaftar: " + Book.getTotalBooks());

        System.out.println("\n==========================");
        System.out.println("DAFTAR TRANSAKSI PEMINJAMAN");
        System.out.println("============================");

        for (Transaction t : trx) t.displayTransaction();

        System.out.println("Total Transaksi: " + Transaction.getTotalTransactions());

        System.out.println("\n=== TEST UPGRADE MEMBERSHIP ===");
        m3.upgradeMembership("Gold");

        System.out.println("\n=== TEST VALIDASI ===");
        try {
            new Member("Test", "invalidemail", "0812", 2030, "Wrong");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\n=================");
        System.out.println("PROGRAM SELESAI");
        System.out.println("=================");
    }
}
