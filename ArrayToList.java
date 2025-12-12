package ListPracticeSession;

import java.util.Arrays;
import java.util.List;

public class ArrayToList {
    public static void main(String[] args) {
        String []str={"Apple","Banana","Ananas"};
        List<String>list= Arrays.asList(str);
        for(String ele:list){
            System.out.println(ele+" ");
        }
    }
}
