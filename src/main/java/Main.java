public class Main {

    public static void printLengths(Measurable... lines) {
        System.out.println("Длины линий:");
        for (int i = 0; i < lines.length; i++) {
            System.out.println((i + 1) + ". " + lines[i].getLength());
        }
    }

    public static void main(String[] args) {
        Point p1 = new Point(0, 0);
        Point p2 = new Point(4, 6);
        Point p3 = new Point(7, 0);
        Point p4 = new Point(0, 9);

        // Создаем объекты
        Measurable closedLine = new ClosedPolyLine(p1, p2, p3, p4);
        Measurable openLine = new PolyLine(p1, p2, p3);
        Measurable simpleLine = new Line(p1, p2);

        System.out.println("Замкнутая ломаная: " + closedLine.getLength());
        System.out.println("Открытая ломаная: " + openLine.getLength());
        System.out.println("Простая линия: " + simpleLine.getLength());
    }
}
