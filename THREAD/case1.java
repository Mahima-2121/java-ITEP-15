class Frist implements Runnable{
    public void run(){
    Task t1 = new Task();
    for(int i = 0 ; i < 5 ; i++){
        t1.task();
    }
    }
}
class Task{
     private int x = 0 ;
     
     public Task(int x ){
        this.x=x;
     }
     public Task(){
        x=0;
     }
    public void task(){
       x++;
       System.out.println(x);
    }
}

class Test{
    public static void main(String args[] ){
        Runnable r1 = new Frist();
        new Thread(r1).start();
    }
}