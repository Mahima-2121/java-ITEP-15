class SharedResource {
    // instance synchronized
    public synchronized void instanceSync(String threadName) {
        for (int i = 1; i <= 3; i++) {
            System.out.println(threadName + " in instanceSync -> " + i);
            try { Thread.sleep(500); } catch (InterruptedException e) { e.printStackTrace(); }
        }
    }

    // static synchronized
    public static synchronized void staticSync(String threadName) {
        for (int i = 1; i <= 3; i++) {
            System.out.println(threadName + " in staticSync -> " + i);
            try { Thread.sleep(500); } catch (InterruptedException e) { e.printStackTrace(); }
        }
    }
}

class ThreadA extends Thread {
    SharedResource resource;
    ThreadA(SharedResource resource) { this.resource = resource; }
    public void run() { resource.instanceSync("ThreadA"); }
}

class ThreadB extends Thread {
    SharedResource resource;
    ThreadB(SharedResource resource) { this.resource = resource; }
    public void run() { SharedResource.staticSync("ThreadB"); }
}

class StaticSyncDemo {
    public static void main(String[] args) {
        SharedResource obj1 = new SharedResource();
        SharedResource obj2 = new SharedResource();

        ThreadA t1 = new ThreadA(obj1); 
        ThreadA t2 = new ThreadA(obj2); 
        ThreadB t3 = new ThreadB(obj1); 
        ThreadB t4 = new ThreadB(obj2);

        t1.start();
        t2.start();
        t3.start();
        t4.start();
    }
}