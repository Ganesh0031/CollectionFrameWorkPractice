package ListPracticeSession;

import java.util.ArrayDeque;

public class ArrayDequePratice {
    public static void main(String[] args) {
        ArrayDeque ad=new ArrayDeque();
        ad.add(10);
        ad.add(20);
        ad.add(40);
        ad.addFirst(8);
        ad.addLast(12);
        System.out.println(ad);
    }
}
