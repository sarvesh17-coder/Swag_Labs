abstract class test{
    abstract void sub();
    abstract void add();
}
abstract class cool extends test{
    void sub(){
        System.out.println("Substraction");
    }
}
class imp1 extends cool{
    void add(){
        System.out.println("Addition");
    }
}
class a4{
    public static void main(String[] args){
        imp1 m2 = new imp1();
        m2.sub();
        m2.add();
    }
}