public class CircleTest {
    public static void main(String[] args) {
        Circle c = new Circle();
        System.out.println(c);

        c = new Circle(3);
        System.out.println(c);

        c = new Circle(2.5,"red");
        System.out.println(c);
    }
}
