 class meth extends Thread {
     public meth(String name) {
         super(name);
         setPriority(Thread.MAX_PRIORITY);
     }
 }
     class T {
         public static void main(String args[])
         {
             meth t = new meth("adi");
             System.out.println(t.getPriority());
             System.out.println(t.getState());
             System.out.println(t.getName());
         }
     }






