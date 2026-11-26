
import java.util.Scanner;

class Point3D{
    private int x, y, z;
    public Point3D() {
        x = 0; y = 0; z = 0;
    }
    
    public Point3D(int x, int y, int z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }
    
    public static boolean check(Point3D p1, Point3D p2, Point3D p3, Point3D p4) {
        long ux = p1.x - p2.x, uy = p1.y - p2.y, uz = p1.z - p2.z;
        long vx = p1.x - p3.x, vy = p1.y - p3.y, vz = p1.z - p3.z;
        long wx = p1.x - p4.x, wy = p1.y - p4.y, wz = p1.z - p4.z;
        
        long nx = uy * vz  - vy * uz, ny = uz * vx - vz * ux, nz = ux * vy - vx * uy;
        return nx * wx + ny * wy + nz * wz == 0;
    }
}

public class J04011 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            Point3D p1 = new Point3D(sc.nextInt(), sc.nextInt(), sc.nextInt());
            Point3D p2 = new Point3D(sc.nextInt(), sc.nextInt(), sc.nextInt());
            Point3D p3 = new Point3D(sc.nextInt(), sc.nextInt(), sc.nextInt());
            Point3D p4 = new Point3D(sc.nextInt(), sc.nextInt(), sc.nextInt());

            if (Point3D.check(p1, p2, p3, p4)) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}
