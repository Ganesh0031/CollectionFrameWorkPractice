package ListPracticeSession;

import java.util.Enumeration;
import java.util.Vector;

public class VictoryClass {
    public static void main(String[] args) {
        Vector v=new Vector();
        v.add(10);
        v.add(20);
        v.add(40);
        v.add(50);
        Enumeration em=v.elements();
        while(em.hasMoreElements()){
            System.out.println(em.nextElement());
        }
    }
}
