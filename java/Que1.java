class Que1 {
    static int a=0;
                void increment(){
                    a++;
                    System.out.println("incremented: "+a);
                }
                void decrement(){
                    a--;
                    System.out.println("decrement: "+a);
                }

    public static void main(String[] args){
        Que1 q1= new Que1();
        Que1 q2= new Que1();
        q1.increment();
        q1.increment();
        q1.increment();
        q2.increment();
        q1.increment();
    }            
}