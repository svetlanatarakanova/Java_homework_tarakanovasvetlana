public interface Shape {
    double getPerimeter();
    double getArea();
    String getFillColor();
    String getBorderColor();

    default double calculatePolygonPerimeter(double... sides) {
        double sum = 0;
        for (double side : sides) {
            sum += side;
        }
        return sum;
    }

    default void printCharacteristics() {
        System.out.printf("Фигура: %s | Периметр: %.2f | Площадь: %.2f | Цвет фона: %s | Цвет границ: %s%n",
                this.getClass().getSimpleName(),
                getPerimeter(),
                getArea(),
                getFillColor(),
                getBorderColor());
    }
}
