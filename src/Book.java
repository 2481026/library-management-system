import java.time.Year;

public class Book {
    private String bookId;
    private String title;
    private String author;
    private String category;
    private int publicationYear;
    private boolean isAvailable;
    private int totalCopies;
    private int availableCopies;

    private static int totalBooks = 0;

    private static final String[] VALID_CAT =
            {"Fiction", "Non-Fiction", "Science", "Technology", "History"};

    public Book() {
        totalBooks++;
        this.bookId = String.format("BK%03d", totalBooks);
    }

    public Book(String title, String author, String category, int publicationYear, int totalCopies) {
        this();
        setTitle(title);
        setAuthor(author);
        setCategory(category);
        setPublicationYear(publicationYear);
        setTotalCopies(totalCopies);
        this.availableCopies = totalCopies;
        this.isAvailable = totalCopies > 0;
    }

    public void displayBookInfo() {
        System.out.println("[" + bookId + "] " + title);
        System.out.println("Penulis       : " + author);
        System.out.println("Kategori      : " + category);
        System.out.println("Tahun Terbit  : " + publicationYear);
        System.out.println("Umur Buku     : " + getBookAge() + " tahun");
        System.out.println("Total Copy    : " + totalCopies + " eksemplar");
        System.out.println("Tersedia      : " + availableCopies + " eksemplar | Status: " + getAvailabilityStatus());
    }

    public boolean borrowBook() {
        if (availableCopies > 0) {
            availableCopies--;
            return true;
        }
        return false;
    }

    public void returnBook() {
        if (availableCopies < totalCopies) availableCopies++;
    }

    public int getBookAge() {
        return Year.now().getValue() - publicationYear;
    }

    public boolean isNewRelease() {
        return getBookAge() <= 2;
    }

    public String getAvailabilityStatus() {
        if (availableCopies == 0) return "Tidak Tersedia";
        if (availableCopies <= 5) return "Terbatas";
        return "Banyak Tersedia ✓";
    }

    public static int getTotalBooks() {
        return totalBooks;
    }

    public void setTitle(String title) {
        if (title.isEmpty()) throw new IllegalArgumentException("Judul tidak boleh kosong");
        this.title = title;
    }

    public void setAuthor(String author) {
        if (author.isEmpty()) throw new IllegalArgumentException("Penulis tidak boleh kosong");
        this.author = author;
    }

    public void setCategory(String category) {
        for (String c : VALID_CAT)
            if (c.equals(category)) { this.category = category; return; }

        throw new IllegalArgumentException("Kategori tidak valid");
    }

    public void setPublicationYear(int year) {
        if (year < 1900 || year > 2025)
            throw new IllegalArgumentException("Tahun terbit tidak valid");
        this.publicationYear = year;
    }

    public void setTotalCopies(int copies) {
        if (copies < 0) throw new IllegalArgumentException("Total copies tidak boleh negatif");
        this.totalCopies = copies;
    }

    public String getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getCategory() { return category; }
    public int getPublicationYear() { return publicationYear; }
    public int getTotalCopies() { return totalCopies; }
    public int getAvailableCopies() { return availableCopies; }
}
