class sample{//collection of concrete func is called concrete class
    void disp2(){//methord declaration
        System.out.println("Hello");//method definition
    }//concrete function
    void sam(){
        System.out.println("Sam");
    }
}
abstract class samples{//we can't use this directly
    abstract void disp();
    void add(){
        System.out.println(2+3);
    }
}

class imp extends samples{
    void disp(){
        System.out.println("Happy");
    }
}

class a3{
    public static void main(String[] args){
        imp m1 = new imp();
        m1.disp();
        m1.add();
    }
}