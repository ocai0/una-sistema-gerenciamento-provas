import java.util.*;

public class ProvasApp {
    public static void main(String[] args) {
        Scanner entradaTerminal = new Scanner(System.in);
        Prova prova = ProvasApp.gerarProva();
        String opcaoSelecionada = ProvasApp.imprimirMenuPrincipal(entradaTerminal);
        switch(opcaoSelecionada) {
            case "1":
                ProvasApp.listarQuestoes(prova);
                break;
            case "2":
                ProvasApp.responderProva(prova, entradaTerminal);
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
        int totalDeQuestoes = prova.enunciado.size();

        do { System.out.println((numeroDaQuestao++) + ": " + questao.enunciado); } 
        while(numeroDaQuestao < totalDeQuestoes);
    }

    public static void responderProva(Prova prova, Scanner dispositivoEntrada) {
        //para cada pergunta
        // exibe a pergunta
        // cata a resposta
        // retorna resposta
    }

    public static void corrigirProva(Prova prova) {
        // pra cada pergunta
        // comapra respota com gabarito
        // contabiliza pontuacao
    }

    public static void exibirResultados(Prova prova) {
        // pra cada pergunta
            // exibir numero e nota obtida
        // valor Obtido na prova
        // valor maximo da prova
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