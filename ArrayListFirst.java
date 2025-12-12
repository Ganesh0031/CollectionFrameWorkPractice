package ListPracticeSession;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class ArrayListFirst {
    public static void main(String[] args) {
        ArrayList al=new ArrayList();
        al.add(10);
        al.add(20);
        al.add(30);
        al.add(40);
       // for(int i=0;i<al.size();i++){
         //   System.out.print(al.get(i)+" ");
            //al.add(40);
        //}
        System.out.println();
        Iterator itr=al.iterator();
       // while(itr.hasNext()){
       //     System.out.println(itr.next());
            //al.add(30);
       // }
        CopyOnWriteArrayList cal=new CopyOnWriteArrayList();
        cal.add(30);
        cal.add(40);
        cal.add(50);
        Iterator itr2=cal.iterator();
        while (itr2.hasNext()){
            System.out.println(itr2.next());
            cal.add(60);
        }


    }
}
