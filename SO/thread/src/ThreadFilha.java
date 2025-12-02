public class ThreadFilha extends Thread {
    public void run(){
        for(int i = 0; i < 50; i++){
            System.out.println("Linha: " + i);
        }
    }

    public static void main(String[] args) {
        new ThreadFilha().start();
    }
}
