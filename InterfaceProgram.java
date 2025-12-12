package ListPracticeSession;
interface Inf1{
 void teacher();
 void writeCode();
 default  void disp(){
     dance();
     System.out.println("Normal");
 }
 static void play(){


     System.out.println("static in interface");
 }
 private void dance(){
     System.out.println("Display songs");
 }

}
class Program implements  Inf1{

    @Override
    public void teacher() {
        System.out.println("This Is Teacher ");
    }

    @Override
    public void writeCode() {
        System.out.println("Write the Code");
    }



}

public class InterfaceProgram {
    public static void main(String[] args) {
        Inf1 inf=new Program();
        inf.disp();
        Inf1.play();
        inf.writeCode();
        inf.teacher();

    }
}
