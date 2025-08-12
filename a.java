public class abs abstractClass {
    public void func1(){
        System.out.println("hello from Func1");
    }
    public void func2(){
        System.out.println("hello from Func2");
    }
    public abstract void func3(){
        System.out.println("hello from Func3");
    }
    public static void main(String [] args){
        abstractClass ab= new abstractClass();
        ab.func1();
        ab.func2();
        ab.func3();
    }

}
