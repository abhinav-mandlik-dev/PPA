class Demo extends Thread
{
    public void run()
    {
        try
        {
        int i = 0;

        for(i = 1; i <= 1; i++)
        {
        System.out.println("Loding..."+getName()+" "+i);
        Thread.sleep(50000);
        }
    }
        catch(Exception eobj)
        {}
    }
}

class practice
{
    public static void main(String A[]) throws Exception
    {
        System.out.println("Inside main thread");

        Demo dobj1 = new Demo();
        
        dobj1.setName("Loading.");
        dobj1.setName(".");
        dobj1.setName(".");
        dobj1.setName(".");        

        
        dobj1.start();          
        
        dobj1.join();
        
        System.out.println("Successfully in the file.");        
    }
}