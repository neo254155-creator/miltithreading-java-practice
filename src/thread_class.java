class THR extends Thread {
    public void run() {
        int i = 1;
        while (true) {
            System.out.println("hello");
            i++;
        }
    }
        public static void main (String args[]){
            THR t = new THR();
            t.start();

            int i = 1;
            while (true) {
                System.out.println("World");
                i++;
            }
        }
    }


