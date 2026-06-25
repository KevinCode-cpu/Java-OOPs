class Test {
    public static void main(String[] args){
        Demo d = new Demo();
        d.a = 5 ;
        d.b = 8 ;
        d.show(d.a, d.b);
    }
    }
class Demo{
    int a = 1;
    int b = 2;
    public void show(int x , int y){
        a = x ;
        b = y ;
        System.out.println("a : " +a);
        System.out.println("b : " +b);
    }
}
