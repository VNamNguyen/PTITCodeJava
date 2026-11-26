class J04001Point {
    private double x, y;
    public J04001Point() {
        this.x = 0.0;
        this.y = 0.0;
    }
    
    J04001Point(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    public J04001Point(J04001Point p) {
       this.x = p.x;
       this.y = p.y;
    }
    
    public double getX() {
        return this.x;
    }
    
    public double getY() {
        return this.y;
    }
    
    public static double distance(J04001Point p1, J04001Point p2) {
        double a = (p2.x - p1.x) * (p2.x - p1.x);
        double b = (p2.y - p1.y) * (p2.y - p1.y);
        return Math.sqrt(a + b);
    }
    
    public double distance(J04001Point p) {
        double a = (this.x - p.x) * (this.x - p.x);
        double b = (this.y - p.y) * (this.y - p.y);
        return Math.sqrt(a + b);
    }
    
    @Override
    public String toString() {
        return "(" + x + ", " + y + ")"; 
    }
}
