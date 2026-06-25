package Lab6;

class MyThread extends Thread {
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(Thread.currentThread().getName() + " is running: " + i);
            try { Thread.sleep(500); } catch (InterruptedException e) { }
        }
    }
}

public class ThreadCreationDemo {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        t1.setName("Thread-A");
        
        Thread t2 = new Thread(new Runnable() {
            public void run() {
                for (int i = 1; i <= 3; i++) {
                    System.out.println(Thread.currentThread().getName() + " is running: " + i);
                    try { Thread.sleep(500); } catch (InterruptedException e) { }
                }
            }
        });
        t2.setName("Thread-B");

        t1.start();
        t2.start();
    }
}