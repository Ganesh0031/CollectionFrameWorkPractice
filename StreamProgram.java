package ListPracticeSession;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class StreamProgram {
    public static void main(String[] args) {
        ArrayList <Integer>al=new ArrayList<>();
        al.add(0);
        al.add(1);
        al.add(2);
        al.add(3);
        al.add(4);
        al.add(5);
        al.add(6);
        al.add(7);
        System.out.println(al);
        ArrayList<Integer>doubleList=new ArrayList<>();
        for(Integer i :al){
            doubleList.add(i*2);
        }
        System.out.println(doubleList);
        List<Integer>streamList=al.stream().map(
                obj->obj*2
        ).collect(Collectors.toList());
        System.out.println(streamList);
        streamList.forEach(i-> System.out.println(i));
        System.out.println();

    }
}
