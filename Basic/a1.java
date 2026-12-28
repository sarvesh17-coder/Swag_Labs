//upcasting is the process of converting a subclass type to a superclass type. It is done implicitly in Java. In this example, we have a superclass `animal` and a subclass `bird`. We create an object of the subclass `bird` and assign it to a reference variable of the superclass `animal`. This is known as upcasting.
class animal{
    void cat(){
        System.out.println("cat voice");
    }
}
class bird extends animal{
    void chick(){
        System.out.println("chicken voice");
    }
}
class a1{
    public static void main(String[] args){
        animal b = new bird();//this is upcasting
        b.cat();
    }
}