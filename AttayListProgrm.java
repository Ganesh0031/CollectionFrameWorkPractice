package ListPracticeSession;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class AttayListProgrm {
    public static void main(String[] args) {
        ArrayList a1=new ArrayList();
        a1.add(10);
        a1.add(20);
        a1.add(30);
        a1.add(40);
        a1.add(50);
        a1.add(60);
        for(int i=0;i<a1.size();i++){
            System.out.print(a1.get(i)+" ");
        }
        System.out.println();
        for(Object ele:a1){
            System.out.print(ele+" ");
        }
        System.out.println();
        Iterator itr=a1.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
        }
        ListIterator liter=a1.listIterator(   a1.size());
        while (liter.hasPrevious()){
            System.out.println(liter.previous());
        }
    }
}
