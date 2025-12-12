package ListPracticeSession;

import java.util.ArrayList;

public class ArrayListProblem {
    //why introduce Generic
    public static void main(String[] args) {
        ArrayList al=new ArrayList();
        al.add(10);//al.add(new Integer(10));
        al.add("Shreyan");
        al.add(30);
        al.add('c');
        al.add(10.4f);
        System.out.println(al);

    }
}
