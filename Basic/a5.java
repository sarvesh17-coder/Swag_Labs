interface demo{//we can not create class for interface
    abstract void disp();
    abstract void test();
}
class surya implements demo{
    public void disp(){
        System.out.println("I am display");
    }
    public void test(){
        System.out.println("I am test");
    }
}
class a5{
    public static void main(String[] args){
        surya s1 = new surya();
        s1.disp();
        s1.test();
    }
}