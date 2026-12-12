public class Book {
    private String title;
    private String author;
    private int year;
    private boolean isAvailable = true;
    private int rating;

    public Book(String title, String author, int year, int rating) {
        this.title = title;   // поле = параметр
        this.author = author;
        this.year = year;
        this.rating = rating;
    }

    public String getTitle() {
        return this.title;
    }

    public String getAuthor() {
        return this.author;
    }

    public int getYear() {
        return this.year;
    }

    public boolean getIsAvailable() {
        return this.isAvailable;
    }

    public int getRating() {
        return this.rating;
    }

    public void setTitle(String title) {
        if (title != null && !title.isEmpty()) {
            this.title = title;
        }
    }

    public void setAuthor(String author) {
        if (author != null && !author.isEmpty()) {
            this.author = author;
        }
    }

    public void setRating(int rating) {
        if (rating >= 1 && rating <= 5) {
            this.rating = rating;
        }
    }

    private void setIsAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    public boolean borrow() {
        if (this.isAvailable) {
            this.setIsAvailable(false);
            return false;
        } else {
            return true;
        }
    }

    public void returnBook() {
        this.setIsAvailable(true);
    }

    public String getInfo() {
        return ("\"" + this.title + "\" - " + this.author + " (" + this.year + ") [" + (this.isAvailable ? "Доступна" : "Выдана") + "]");
    }
}
