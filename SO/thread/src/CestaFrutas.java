public class CestaFrutas implements Runnable {
    public void run(){
        String [] ingredientes = {"Banana", "Mamão", "Maçã", "Abacate"};
        
        System.out.println("Inicio do Run()");

        for(String fruta : ingredientes){
            System.out.println(fruta);

            try {
                Thread.sleep(3*1000);
            } catch(InterruptedException e) {
                e.printStackTrace();
            }

        }

        System.out.println("Fim do run()");
    }
}
