class train
{
    void tester(){
        System.out.println("Testing train");
    }
}
class metro extends train
{
    void tester(){
        System.out.println("Testing metro");
    }
}
class a2{
    public static void main(String[] args){
        train t = new metro();//this is upcasting
        t.tester();
    }
}
//in the case of same name give....it will override the method of superclass and call the method of subclass.
