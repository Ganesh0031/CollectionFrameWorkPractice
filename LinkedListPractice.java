package ListPracticeSession;

import java.util.LinkedList;

public class LinkedListPractice {
    public static void main(String[] args) {
        LinkedList l=new LinkedList();
        l.add(210);
        l.add(10);
        l.add(20);
        l.add(30);
        l.add(40);
        System.out.println(l.getFirst());
        System.out.println(l.getLast());
        System.out.println(l.peekFirst());
        System.out.println(l.peekLast());
        l.addFirst(10);
        l.addLast(49);
        System.out.println(l.peekFirst());
        System.out.println(l);
        System.out.println(l.pollFirst());
        System.out.println(l);
    }

}
