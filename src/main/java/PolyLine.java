class PolyLine implements Measurable {

    Point[] points;

    public PolyLine(Point... points) {
        this.points = points;
    }

    public double getLength() {
        double sum = 0, len1, len2;
        for (int i = 0; i < points.length - 1; i++) {
            len1 = points[i].x - points[i + 1].x;
            len2 = points[i].y - points[i + 1].y;
            sum += Math.sqrt(len1 * len1 + len2 * len2);
        }
        return sum;
    }
}

class ClosedPolyLine extends PolyLine {

    public ClosedPolyLine(Point... points) {
        super(points);
    }

    public double getLength() {
        // Используем длину из родительского класса (без замыкания)
        double baseLength = super.getLength();
        // Если меньше 2 точек, замкнутая длина тоже 0
        if (points.length < 2) {
            return baseLength;
        }

        // Добавляем расстояние от последней точки до первой для замыкания
        double lenX = points[points.length - 1].x - points[0].x;
        double lenY = points[points.length - 1].y - points[0].y;
        double closingLength = Math.sqrt(lenX * lenX + lenY * lenY);
        return baseLength + closingLength;
    }
}
