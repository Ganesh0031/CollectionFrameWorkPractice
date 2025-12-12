package ListPracticeSession;
class Box<P>{
    private P value;
    public P getValue(){
        return value;
    }
    public void setValue(P value){
        this.value=value;
    }
}

public class GenericClassFirst {
    public static void main(String[] args) {
        Box<Integer>box=new Box<>();
        box.setValue(10);
        System.out.println(box.getValue());
        Box<String>st=new Box<>();
        st.setValue("Ganesh");
        System.out.println(box.getValue());
        Box<Double>db=new Box<>();
        db.setValue(594.3);
        System.out.println(db.getValue());
        Box<Boolean>flage=new Box<>();
        flage.setValue(true);
        System.out.println(flage.getValue());
        Box<Character>ch=new Box<>();
        ch.setValue('c');
        System.out.println(ch.getValue());

    }
}
