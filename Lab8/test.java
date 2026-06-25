package Lab8;

public class test {
    public static void main(String[] args){
        ThreadGroup system = Thread.currentThread().getThreadGroup().getParent();
        int s = system.activeCount();
        Thread[] t = new Thread[s];
        system.enumerate(t);
        for(int i=0; i<s; i++){
            System.out.println("name : "+t[i].getName());
            System.out.println("priority : "+t[i].getPriority());
            System.out.println("daemon : "+t[i].isDaemon());
            System.out.println("...........");
        }
    }
} 
