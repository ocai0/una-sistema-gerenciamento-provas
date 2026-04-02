import java.util.Scanner;
import java.util.NoSuchElementException;
import java.util.List;

public class ProvasApp {
    public static void main(String[] args) {
        Scanner entradaTerminal = new Scanner(System.in);
        Prova prova = FabricaDeProva.gerar();
        String opcaoSelecionada = ProvasApp.imprimirMenuPrincipal(entradaTerminal);
        switch(opcaoSelecionada) {
            case "1":
                ProvasApp.listarQuestoes(prova);
                break;
            case "2":
                ProvasApp.responderProva(prova);
                ProvasApp.corrigirProva(prova);
                ProvasApp.exibirResultados(prova);
                break;
            case "3":
                ProvasApp.sair();
                break;
        }

        entradaTerminal.close();
    }

    public static void listarQuestoes(Prova prova) {
        int numeroDaQuestao = 1;
        List<Questao> questoes = prova.obterQuestoes();
        int totalDeQuestoes = questoes.size();

        do { 
            Questao questao = questoes.get(numeroDaQuestao -1);
            System.out.println((numeroDaQuestao++) + ": " + questao.obterEnunciado());
        } 
        while(numeroDaQuestao < totalDeQuestoes);
    }

    public static void responderProva(Prova prova) {

    }

    public static void corrigirProva(Prova prova) {

    }

    public static void exibirResultados(Prova prova) {

    }

    public static void sair() {
        System.exit(0);
    }

    public static String imprimirMenuPrincipal(Scanner dispositivoEntrada) {
        String[] itensMenu = {"Listar questões", "Responder e corrigir prova", "Sair"};
        int index = 0;
        for(String item : itensMenu) System.out.println(++index + ". " + item);
        System.out.print("Digite a sua opção: ");
        try {
            return ProvasApp.obterEntrada(dispositivoEntrada);
        }
        catch(NoSuchElementException e) {
            Terminal.clear();
            System.out.println("Opção não reconhecida");
            return "";
        }
    }
    
    public static String obterEntrada(Scanner dispositivoEntrada) {
        return dispositivoEntrada.nextLine();
    }
}