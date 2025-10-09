class Resource {
    String name;
    Resource(String name) {
        this.name = name;
    }
}

class Task1 extends Thread {
    private Resource r1;
    private Resource r2;

    Task1(Resource r1, Resource r2) {
        this.r1 = r1;
        this.r2 = r2;
    }

    public void run() {
        synchronized (r1) {
            System.out.println("Task1 locked: " + r1.name);

            try { Thread.sleep(100); } catch (Exception e) {}

            synchronized (r2) {
                System.out.println("Task1 locked: " + r2.name);
            }
        }
    }
}

class Task2 extends Thread {
    private Resource r1;
    private Resource r2;

    Task2(Resource r1, Resource r2) {
        this.r1 = r1;
        this.r2 = r2;
    }

    public void run() {
        synchronized (r2) {
            System.out.println("Task2 locked: " + r2.name);

            try { Thread.sleep(100); } catch (Exception e) {}

            synchronized (r1) {
                System.out.println("Task2 locked: " + r1.name);
            }
        }
    }
}

class Test {
    public static void main(String[] args) {
        Resource r1 = new Resource("Resource1");
        Resource r2 = new Resource("Resource2");

        Task1 t1 = new Task1(r1, r2);
        Task2 t2 = new Task2(r1, r2);

        t1.start();
        t2.start();
    }
}
