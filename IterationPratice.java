package ListPracticeSession;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

class Information{
    private String name;
    private String age;
    private String city;

    public Information(String name, String age, String city) {
        this.name = name;
        this.age = age;
        this.city = city;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
}

public class IterationPratice {
    public static void main(String[] args) {
      Information info=new Information("Ganesh","22","AKOLA");
      Information info2=new Information("Shyam","78","Buldhana");
      Information infor3=new Information("Karan","89","Washim");
      HashMap hm=new HashMap();
      hm.put(00,info);
      hm.put(11,info2);
      hm.put(12,infor3);
        Set set=hm.entrySet();
        Iterator itr=set.iterator();
        while(itr.hasNext()){
            Map.Entry password=(Map.Entry) itr.next();
            System.out.println("pass num "+password.getKey()+" data "+password.getValue());
        }
    }
}
