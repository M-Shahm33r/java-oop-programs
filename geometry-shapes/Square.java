class Square extends TwoDimensionalShape {
    double side;

    Square(double s) {
         this.side = s; }

    public double getArea() {
        return side * side;
    }

    public String describe() {
        return "Square (side=" + side + ")";
    }
}
