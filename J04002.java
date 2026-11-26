import java.util.Scanner;

class Rectange {
    private double width, height;
    private String color; 

    public Rectange() {
        this.width = 1;
        this.height = 1;
        this.color = "";
    }

    public Rectange(double width, double height, String color) {
        this.width = width;
        this.height = height;
        this.color = color;
    }

    public double getWidth() {
        return this.width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getHeight() {
        return this.height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public String getColor() {
        if (color == null || color.isEmpty()) return "";
        return color.substring(0, 1).toUpperCase() + color.substring(1).toLowerCase();
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double findArea() {
        return this.width * this.height;
    }

    public double findPerimeter() {
        return (this.width + this.height) * 2;
    }
}

public class J04002 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        double width = sc.nextDouble();
        double height = sc.nextDouble();
        String color = sc.next();
        Rectange hcn = new Rectange(width, height, color);
        
        if(width > 0 && height > 0) {
            System.out.printf("%d %d %s\n", (long) hcn.findPerimeter(), (long) hcn.findArea(), hcn.getColor());
        }else {
            System.out.println("INVALID");
        }
    }
}
