public class Main {
    public static void main(String[] args) {
        Author author1 = new Author("Aleksandr", "Pushkin", 10);
        Book book1 = new Book("Alice", 1990, author1, 200);

        System.out.println(book1);

        System.out.println("Большая книга: " + book1.isBig());
        System.out.println("Цена: " + book1.estimatePrice());
        System.out.println("Содержился ли в описании:" + book1.matches("Pushkin"));
    }
}
