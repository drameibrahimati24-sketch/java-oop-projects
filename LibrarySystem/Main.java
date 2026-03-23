public class Main {
    public static void main(String[] args) {

        // --- Printed Books ---
        PrintedBook pb1 = new PrintedBook("Java Programming", "James Smith", 2022, 250);
        PrintedBook pb2 = new PrintedBook("Clean Code", "Robert Martin", 2008, 464);

        // --- EBooks ---
        EBook eb1 = new EBook("AI Basics", "Sarah Lee", 2023, 40);
        EBook eb2 = new EBook("Data Science Handbook", "John Doe", 2021, 75);

        // --- Display PrintedBook info ---
        System.out.println("===== Printed Books =====");
        pb1.displayInfo();
        System.out.println();
        pb2.displayInfo();

        // --- Display EBook info + download time ---
        System.out.println("\n===== EBooks =====");
        eb1.displayInfo();
        eb1.downloadTime(10);
        System.out.println();
        eb2.displayInfo();
        eb2.downloadTime(5);
    }
}
