public class Main {

    public static void main(String[] args) {
        Point p1 = new Point(1, 2);
        Point p2 = new Point(3, 4);
        Point p3 = new Point(5, 6);

        Measurable closedLine = new ClosedPolyLine(p1, p2, p3);
        Measurable openLine = new PolyLine(p1, p2, p3);

        System.out.println("Замкнутая линия: " + closedLine.getLength());
        System.out.println("Открытая линия: " + openLine.getLength());
    }
}

interface Measurable {
    double getLength();
}
