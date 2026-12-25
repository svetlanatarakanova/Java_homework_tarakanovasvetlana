public class Main {
    public static void main(String[] args) {
        System.out.println("=== Задание 2: Массив из 5 товаров ===");
        Product[] productsArray = new Product[5];

        productsArray[0] = new Product("Samsung S25 Ultra", "01.02.2025", "Samsung Corp.", "Korea", 5599, true);
        productsArray[1] = new Product("iPhone 16 Pro", "15.09.2024", "Apple Inc.", "USA", 4899, false);
        productsArray[2] = new Product("Sony PlayStation 5", "10.11.2023", "Sony Interactive", "Japan", 2499, true);
        productsArray[3] = new Product("Dyson V15 Detect", "20.05.2024", "Dyson Ltd.", "Malaysia", 3100, false);
        productsArray[4] = new Product("MacBook Air M3", "04.03.2024", "Apple Inc.", "China", 4200, true);

        for (int i = 0; i < productsArray.length; i++) {
            productsArray[i].printInfo();
        }

        System.out.println("=== Задание 3: Класс Park и внутренний класс ===");
        Park cityPark = new Park("Парк Горького");
        Park.Attraction rollerCoaster = cityPark.new Attraction("Американские горки", "10:00 - 22:00", 500);
        Park.Attraction ferrisWheel = cityPark.new Attraction("Колесо обозрения", "09:00 - 23:00", 350);

        rollerCoaster.printAttractionInfo();
        ferrisWheel.printAttractionInfo();
    }
}
