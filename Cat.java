public class Cat extends Animal {
    private static final int MAX_RUN_DISTANCE = 200;
    private static int catCount = 0;
    private boolean isFull;

    public Cat(String name) {
        super(name);
        this.isFull = false;
        catCount++;
    }

    @Override
    public void run(int distance) {
        if (distance > 0 && distance <= MAX_RUN_DISTANCE) {
            System.out.println(name + " пробежал " + distance + " м.");
        } else {
            System.out.println(name + " не может пробежать " + distance + " м. (лимит: " + MAX_RUN_DISTANCE + " м.)");
        }
    }

    @Override
    public void swim(int distance) {
        System.out.println(name + " не умеет плавать.");
    }

    public void eat(Bowl bowl, int appetite) {
        if (isFull) {
            System.out.println(name + " уже сыт.");
            return;
        }
        if (bowl.decreaseFood(appetite)) {
            isFull = true;
            System.out.println(name + " покушал (" + appetite + " еды) и теперь сыт.");
        } else {
            System.out.println(name + " не стал кушать: в миске мало еды (нужно " + appetite + ", а есть " + bowl.getFood() + ").");
        }
    }

    public boolean isFull() {
        return isFull;
    }

    public String getName() {
        return name;
    }

    public static int getCatCount() {
        return catCount;
    }
}
