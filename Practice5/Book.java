public class Book {
    public String title;
    public int releaseYear;
    public Author author;
    public int page;

    public String toString(){
        return "Название книги: " + title +
                "\nГод выпуска: " + releaseYear +
                "\nИмя Автора: " + author.name +
                "\nФамилия автора: " + author.surname +
                "\nКоличество страниц: " + page;
    }

    public Book(String title, int releaseYear, Author author, int page){
        this.title = title;
        this.releaseYear = releaseYear;
        this.author = author;
        this.page = page;
    }

    public boolean isBig() {
        if (page > 500) {
            return true;
        } else {
            return false;
        }
    }

    public boolean matches(String word){
        return title.contains(word) || author.name.contains(word) || author.surname.contains(word);
    }

    public int estimatePrice(){
        return Math.max((int)Math.floor(page * 3 * Math.sqrt(author.rating)), 250);
    }
}


