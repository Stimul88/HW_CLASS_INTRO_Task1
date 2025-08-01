public class Book {
    public String title;
    public int releaseYear;
    public Author author;
    public int pages;

    public Book (String title, int releaseYear, Author author, int pages) {
        this.title = title;
        this.releaseYear = releaseYear;
        this.author = author;
        this.pages = pages;
    }

    public boolean isBig() {
        return pages > 500;
    }

    public boolean matches(String word) {
        return title.contains(word) || author.name.contains(word) || author.surname.contains(word);
    }

    public int estimatePrice() {
        if (pages * 3 > 250 ) {
            return (int) Math.floor(Math.sqrt(pages * 3));
        } else {
            return 250;
        }
    }
}
