package Lab7;

class Display {

    // Class-level lock
     public void m(String s) {
        synchronized(this){
        for (int i = 0; i < 5; i++) {
            System.out.println("Object Lock: " + s);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {}
        }}
    }

    // Object-level lock
    public void m2(String s) {
        synchronized(Display.class){
        for (int i = 0; i < 5; i++) {
            System.out.println("Class Lock: " + s);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {}
        }}
    }
}

class MyThread extends Thread {
    Display d;
    String name;

    MyThread(Display d, String name) {
        this.d = d;
        this.name = name;
    }

    public void run() {
        d.m(name);   // static synchronized
        d.m2(name);  // normal synchronized
    }
}

class ques1 {
    public static void main(String[] args) {
        Display d = new Display();
        Display d1 = new Display();

        MyThread t1 = new MyThread(d, "Hello");
        MyThread t2 = new MyThread(d1, "Hii");

        t1.start();
        t2.start();
    }
}