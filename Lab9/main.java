package Lab9;

 class new_data_structure<T> {
    T data ;
    void set(T data){
        this.data = data ;
    }
    T get(){
        return data ;
    }
}
 class hello {
    static <T> void print(T data) {
        System.out.println(data) ;
    }
}

interface Demo<T> {
    void show(T data);
}

class Test implements Demo<String> {
    public void show(String data) {
        System.out.println(data);
    }
}
public class main {
    public static void main (String[] args) {
        new_data_structure<Integer> obj = new new_data_structure<>() ;
        obj.set(10) ;
        new_data_structure<String> obj1 = new new_data_structure<>() ;
        obj1.set("Satyam") ;

        hello.print("Number : " + obj.get()) ;
        hello.print("Hello : " + obj1.get()) ;

        Demo<String> demo = new Test() ;
        demo.show("Demo : " + obj1.get()) ;
    }
}