class SharedResource {
    
    public synchronized void syncMethod1(String threadName) {
        for (int i = 1; i <= 3; i++) {
            System.out.println(threadName + " is in syncMethod1 -> " + i);
            try { Thread.sleep(500); } catch (InterruptedException e) { e.printStackTrace(); }
        }
    }

    
    public synchronized void syncMethod2(String threadName) {
        for (int i = 1; i <= 3; i++) {
            System.out.println(threadName + " is in syncMethod2 -> " + i);
            try { Thread.sleep(500); } catch (InterruptedException e) { e.printStackTrace(); }
        }
    }

    public void asyncMethod(String threadName) {
        for (int i = 1; i <= 3; i++) {
            System.out.println(threadName + " is in asyncMethod -> " + i);
            try { Thread.sleep(500); } catch (InterruptedException e) { e.printStackTrace(); }
        }
    }
}


class ThreadA extends Thread {
    SharedResource resource;
    ThreadA(SharedResource resource) { this.resource = resource; }
    public void run() { resource.syncMethod1("ThreadA"); }
}

class ThreadB extends Thread {
    SharedResource resource;
    ThreadB(SharedResource resource) { this.resource = resource; }
    public void run() { resource.syncMethod2("ThreadB"); }
}

class ThreadC extends Thread {
    SharedResource resource;
    ThreadC(SharedResource resource) { this.resource = resource; }
    public void run() { resource.asyncMethod("ThreadC"); }
}

public class Test {
    public static void main(String[] args) {
        SharedResource obj = new SharedResource(); 

        ThreadA t1 = new ThreadA(obj);
        ThreadB t2 = new ThreadB(obj);
        ThreadC t3 = new ThreadC(obj);

        t1.start();
        t2.start();
        t3.start();
    }
}