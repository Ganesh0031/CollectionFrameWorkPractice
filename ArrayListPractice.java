package ListPracticeSession;

import java.util.ArrayList;

public class ArrayListPractice {
    public static void main(String[] args) {
        ArrayList a=new ArrayList();
        a.add(20);
        a.add(320);
        a.add(22);
        a.add(50);
        System.out.println(a.contains(29));
        System.out.println(a.indexOf(50));
        System.out.println(a.isEmpty());
        System.out.println(a.size());
    }
}
