import java.util.*;
class Main{
    static int front =-1;
    static int rear=-1;
   static int[] queue;
    static void enqueue(int value)
    {
        if(rear==queue.length-1)
        {
            System.out.println("Queue is full");
        }
        if(front==-1)
        front++;
        
        rear++;
        queue[rear]=value;
    }
    static void dequeue()
    {
        if(rear==-1)
        {
            System.out.println("Queue is empty ");
        }
        front++;
    }
    static void display()
    {
        System.out.println(queue[front]);
        for(int i=front;i<=rear;i++)
        {

            System.out.print(queue[i]+"  ");
        }
                    
    }
    public static void main(String[]args)
    {
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        queue=new int[n];
        for(int i=0;i<n;i++)
        {
            enqueue(in.nextInt());
        }
        dequeue();
        dequeue();
        display();
    }
}
