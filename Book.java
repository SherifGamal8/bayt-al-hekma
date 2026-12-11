public class Book extends LibraryItem {
    private String author;

    public Book(int id, String title, String author) {
        super(id, title, "Book", 0.50);
        this.author = author;
    }

    @Override
    public String getExtraDetail() {
        return "Author: " + author;
    }

    @Override
    public boolean isValid() {
        return super.isValid() && author != null && !author.trim().isEmpty();
    }

    public String getAuthor() {
        return author;
    }
}
