package Lab8;

class HelloThread extends Thread {
    public void run() {
        System.out.println("Hello");
    }
}

class WorldThread extends Thread {
    public void run() {
        System.out.println("World");
    }
}

public class temp {
    public static void main(String[] args) {
        HelloThread t1 = new HelloThread();
        WorldThread t2 = new WorldThread();
        synchronized (t1) {
            t1.start();
            t2.start();
    }
}
}