interface demo{//we can not create class for interface
    abstract void disp();
    abstract void test();
}
abstract class surya implements demo{
    public void disp(){
        System.out.println("I am display");
    }
}
class python extends surya{
    public void test(){
        System.out.println("I am test");
    }
}
class a6{
    public static void main(String[] args){
        surya s1 = new surya();
        s1.disp();
        s1.test();
    }
}