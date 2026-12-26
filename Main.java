public class Main {
    public static void main(String[] args) {
        System.out.println("=== ЗАДАНИЕ 1: ЖИВОТНЫЕ И МИСКА ===");
        Dog dogBobik = new Dog("Бобик");
        dogBobik.run(150);
        dogBobik.run(600);
        dogBobik.swim(5);
        dogBobik.swim(15);

        Cat catBarsik = new Cat("Барсик");
        catBarsik.run(150);
        catBarsik.run(250);
        catBarsik.swim(5);

        System.out.println("\n--- Кормление котов из миски ---");
        Bowl bowl = new Bowl(25);
        Cat[] cats = {
                catBarsik,
                new Cat("Мурзик"),
                new Cat("Рыжик")
        };

        int appetite = 10;
        for (Cat cat : cats) {
            cat.eat(bowl, appetite);
        }

        System.out.println("\nСтатус сытости котов:");
        for (Cat cat : cats) {
            System.out.println(cat.getName() + " — сытость: " + cat.isFull());
        }

        bowl.addFood(15);
        cats[2].eat(bowl, appetite);
        System.out.println(cats[2].getName() + " — сытость после добавки: " + cats[2].isFull());

        System.out.println("\n--- Статистика созданных животных ---");
        System.out.println("Всего животных: " + Animal.getAnimalCount());
        System.out.println("Всего котов: " + Cat.getCatCount());
        System.out.println("Всего собак: " + Dog.getDogCount());

        System.out.println("\n=== ЗАДАНИЕ 2: ГЕОМЕТРИЧЕСКИЕ ФИГУРЫ ===");
        Shape circle = new Circle(5.0, "Красный", "Чёрный");
        Shape rectangle = new Rectangle(4.0, 6.0, "Синий", "Белый");
        Shape triangle = new Triangle(3.0, 4.0, 5.0, "Зелёный", "Жёлтый");

        circle.printCharacteristics();
        rectangle.printCharacteristics();
        triangle.printCharacteristics();
    }
}
