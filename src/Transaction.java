import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Transaction {
    private String transactionId;
    private Member member;
    private Book book;

    private String borrowDate;
    private String dueDate;
    private String returnDate;

    private int daysLate;
    private double lateFee;

    private static int totalTransactions = 0;
    public static final double LATE_FEE_PER_DAY = 2000.0;

    private final DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    // Constructor
    public Transaction(Member member, Book book, String borrowDate, int borrowDurationDays) {
        totalTransactions++;
        this.transactionId = String.format("TRX%03d", totalTransactions);

        this.member = member;
        this.book = book;

        validateDate(borrowDate);
        this.borrowDate = borrowDate;

        LocalDate bDate = LocalDate.parse(borrowDate, format);
        this.dueDate = bDate.plusDays(borrowDurationDays).format(format);

        this.returnDate = null;
        this.daysLate = 0;
        this.lateFee = 0.0;

        book.borrowBook();
    }

    // Validate date input
    private void validateDate(String date) {
        try {
            LocalDate.parse(date, format);
        } catch (Exception e) {
            throw new IllegalArgumentException("Format tanggal harus DD-MM-YYYY");
        }
    }

    // Process return
    public void processReturn(String returnDate) {
        validateDate(returnDate);

        LocalDate rDate = LocalDate.parse(returnDate, format);
        LocalDate bDate = LocalDate.parse(borrowDate, format);

        if (rDate.isBefore(bDate))
            throw new IllegalArgumentException("Tanggal kembali tidak boleh sebelum tanggal pinjam");

        this.returnDate = returnDate;

        LocalDate dDate = LocalDate.parse(dueDate, format);
        daysLate = (int) ChronoUnit.DAYS.between(dDate, rDate);

        if (daysLate < 0) daysLate = 0;

        calculateLateFee();
        book.returnBook();
    }

    // Calculate late fee
    public void calculateLateFee() {
        lateFee = daysLate * LATE_FEE_PER_DAY * (1 - member.getMembershipDiscount());
    }

    // Check overdue
    public boolean isOverdue(String currentDate) {
        validateDate(currentDate);

        if (returnDate != null) return false;

        LocalDate now = LocalDate.parse(currentDate, format);
        LocalDate dDate = LocalDate.parse(dueDate, format);

        return now.isAfter(dDate);
    }

    public String getTransactionStatus() {
        if (returnDate != null) return "Selesai";
        if (isOverdue(LocalDate.now().format(format))) return "Terlambat";
        return "Aktif";
    }

    public void displayTransaction() {
        System.out.println("[" + transactionId + "] " + getTransactionStatus().toUpperCase());
        System.out.println("Peminjam      : " + member.getName() + " (" + member.getMemberId() + ") - " + member.getMembershipType());
        System.out.println("Buku          : " + book.getTitle() + " (" + book.getBookId() + ")");
        System.out.println("Tgl Pinjam    : " + borrowDate);
        System.out.println("Tgl Tempo     : " + dueDate);

        if (returnDate != null) {
            System.out.println("Tgl Kembali   : " + returnDate);
            System.out.println("Terlambat     : " + daysLate + " hari");
            System.out.println("Denda         : Rp " + (int) lateFee);
        }
    }

    public static int getTotalTransactions() {
        return totalTransactions;
    }

    public String getTransactionId() { return transactionId; }
    public Member getMember() { return member; }
    public Book getBook() { return book; }
    public String getBorrowDate() { return borrowDate; }
    public String getDueDate() { return dueDate; }
    public String getReturnDate() { return returnDate; }
    public int getDaysLate() { return daysLate; }
    public double getLateFee() { return lateFee; }
}
