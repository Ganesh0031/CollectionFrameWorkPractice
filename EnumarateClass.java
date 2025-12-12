package ListPracticeSession;
enum Result{
    PASS,FAIL,NA;
    Result(){
        System.out.println("Constructor is called");
    }
}
interface  interf{
    public void m1(int i);
}
class Test{
    public void m2(int i){
        System.out.println(i*i);
        System.out.println("This Logic from method reference");
    }
}
public class EnumarateClass {
    public static void main(String[] args) {
      Test t=new Test();
      t.m2(29);
        System.out.println();
    }
}
