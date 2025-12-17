public class test {
    public static void main(String[] args) {
        Circle c = new Circle(2.0,"red");
        System.out.println(c);
        System.out.println("area = "+c.getArea());

        Cylinder cy1 = new Cylinder(2.0, "green", 5.0);
        System.out.println(cy1);
        System.out.println("Volume = " + cy1.getVolume());
    }
}
