import java.util.Scanner;

class SoPhuc{
    private int xC, yC, xD, yD;
    
    public SoPhuc(int xA, int yA, int xB, int yB) {
        xC = (xA + xB) * xA - (yA + yB) * yA;
        yC = (yA + yB) * xA + (xA + xB) * yA;
        xD = (xA + xB) * (xA + xB) - (yA + yB) * (yA + yB);
        yD = 2 * (xA + xB) * (yA + yB);
    }
    
    @Override
    public String toString() {
        StringBuilder res = new StringBuilder();
        res.append(xC);
        if(yC < 0) {
            res.append(" - ").append(-yC).append("i, ").append(xD);
        }else {
            res.append(" + ").append(yC).append("i, ").append(xD);
        }
        
        if(yD < 0) {
            res.append(" - ").append(-yD).append("i");
        }else {
            res.append(" + ").append(yD).append("i");
        }
        
        return res.toString();
    }
}

public class J04018 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int t = sc.nextInt();
        while(t-- > 0) {
            SoPhuc sp = new SoPhuc(sc.nextInt(), sc.nextInt(), sc.nextInt(), sc.nextInt());
            System.out.println(sp.toString());
        }
    }
}
