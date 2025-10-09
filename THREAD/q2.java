class Task {
    synchronized public void m1(){
        for(int i = i ; i<5 ; i++){
            System.out.println(Thread.currentThread().getName()+"Synchronized m1 is executing...");
            try{
                Thread.sleep(500);
            }
            catch(Exception e){e.printStackTrace();}
        }
    }
     synchronized public void m2 (){
            for(int i = 1 ; i<5 ; i++){
                   System.out.println(Thread.currentThread().getName()+"Synchronized m2 is executing...");
            try{
                Thread.sleep(500);
            }
            catch(Exception e){e.printStackTrace();} 
            }
     }
}

class Test{
    public static void main(String args[]){
        Task task = new Task();
        First t1 = new First(task);
        Second t2 = new Second(task);

        t1.start();
        t2.start();
    }
}