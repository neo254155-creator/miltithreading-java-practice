 class MT implements Runnable {
     public void run() {
         int i = 1;{}
         while (true) {
             System.out.println("hello");
             i++;

         }
     }}

     public static void main(String args[]) {
         MT m = new MT();
         Thread t = new Thread(m);
         t.start();
         int i = 1;
         while (true) {

             System.out.println("world");
             i++;

         }
     }
 }
