package ListPracticeSession;

import java.util.TreeSet;

public class TreeSetPractice {
    public static void main(String[] args) {
        TreeSet ts=new TreeSet();
        ts.add(100);
        ts.add(50);
        ts.add(90);
        System.out.println(ts);
        System.out.println(ts.ceiling(40));
        System.out.println(ts.higher(50));
        System.out.println(ts.floor(50));
        System.out.println(ts.lower(8));
    }
}
