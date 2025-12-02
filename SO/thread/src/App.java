public class App {
    public static void main(String[] args) throws Exception {
        //System.out.println("Início da aplicação");

        GeradorRelatorio relatorio = new GeradorRelatorio();
        BarraDeProgresso barra = new BarraDeProgresso();
        CestaFrutas salada = new CestaFrutas();

        Thread threadRelatorio = new Thread(relatorio);
        //threadRelatorio.start();

        Thread threadBarra = new Thread(barra);
        //threadBarra.start();
        
        Thread threadSalada = new Thread(salada);
        threadSalada.start();

        //System.out.println("Fim da aplicação");

    }
}
