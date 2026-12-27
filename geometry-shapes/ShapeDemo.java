public class ShapeDemo {

    public static void main(String[] args) {

        Shape[] shapes = {
            new Circle(3),
            new Square(4),
            new Triangle(5,6),
            new Sphere(3),
            new Cube(2),
            new Cylinder(2,5)
        };

        for(Shape s : shapes) {

            System.out.println("\n" + s.describe());

            if (s instanceof TwoDimensionalShape) {
                System.out.println("Type = Two Dimensional");
                System.out.println("Area = " + s.getArea());
            }
            else if (s instanceof ThreeDimensionalShape) {

                ThreeDimensionalShape t =
                        (ThreeDimensionalShape) s;
                System.out.println("Type = Three Dimensional");
                System.out.println("Surface Area = " + t.getArea());
                System.out.println("Volume = " + t.getVolume());
            }
        }
    }
}
