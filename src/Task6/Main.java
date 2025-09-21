package Task6;

public class Main {
    public static void main(String[] args) {
        Book[] books = {
                new Book("Cinayet ve Ceza", "Dostoevski", 1866),
                new Book("Ag Zanbaqlar Olkesi", "Qriqori Petrov", 1923),
                new Book("Varli Ata Kasıb Ata", "Robert Kiyosaki", 2001)
        };
        for (Book book : books) {
            System.out.print(book);
            System.out.println( book.isClassic() ? " Classic" : " New");



        }
    }
}
