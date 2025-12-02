public class GeradorRelatorio implements Runnable{
    public void run(){
        for(int i = 0; i < 50; i++){
        System.out.println("Linha: " + i);
        }
    }

}
