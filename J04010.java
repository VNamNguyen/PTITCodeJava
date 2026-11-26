
import java.util.Scanner;

class Point {

    private double x, y;

    public Point() {
        this.x = 0.0;
        this.y = 0.0; 
    }

    public Point(double x, double y) {
        this.x = x;   
        this.y = y;
    }

    public Point(Point p) {
        this.x = p.x;
        this.y = p.y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double distance(Point p) {
        double dx = this.x - p.x;
        double dy = this.y - p.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    public static double distance(Point p1, Point p2) {
        double dx = p1.x - p2.x;   
        double dy = p1.y - p2.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
                          
    @Override
    public String toString() {
        return x + " " + y;
    }
}

public class J04010 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        while (t-- > 0) {
            Point p1 = new Point(sc.nextDouble(), sc.nextDouble());
            Point p2 = new Point(sc.nextDouble(), sc.nextDouble());
            Point p3 = new Point(sc.nextDouble(), sc.nextDouble());

            double d = (p1.getX() - p2.getX()) * (p2.getY() - p3.getY()) - (p2.getX() - p3.getX()) * (p1.getY() - p2.getY());
            double e = 1e-9;
            if (Math.abs(d) > e) {
                double R = Point.distance(p1, p2) * Point.distance(p1, p3) * Point.distance(p3, p2) / (2 * Math.abs(d));
                System.out.printf("%.3f\n", Math.PI * R * R);
            } else {
                System.out.println("INVALID");
            }
        }
    }
}
