import java.util.Scanner;
import java.util.NoSuchElementException;
import java.util.List;
import java.util.ArrayList;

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
                ArrayList<String> respostas = ProvasApp.responderProva(prova, entradaTerminal);
                ProvasApp.corrigirProva(prova, respostas);
                ProvasApp.exibirResultados(prova);
                break;
            case "3":
                ProvasApp.sair();
                break;
        }

        entradaTerminal.close();
    }

    public static void listarQuestoes(Prova prova) {
        int indiceDaQuestao = 0;
        List<Questao> questoes = prova.obterQuestoes();
        int totalDeQuestoes = questoes.size();

        do { 
            Questao questao = questoes.get(indiceDaQuestao);
            System.out.println((indiceDaQuestao + 1) + ": " + questao.obterEnunciado());
            indiceDaQuestao++;
        } 
        while(indiceDaQuestao < totalDeQuestoes);
    }

    public static ArrayList<String> responderProva(Prova prova, Scanner dispositivoEntrada) {
        ArrayList<String> respostas = new ArrayList<String>();
        for(Questao questao : prova.obterQuestoes()) {
            System.out.println(questao.obterEnunciado());
            if(questao instanceof QuestaoMultiplaEscolha) {
                String[] letras = {"a", "b", "c", "d", "e", "f"};
                int indiceDaOpcao = 0;
                QuestaoMultiplaEscolha questaoMultiplaEscolha = (QuestaoMultiplaEscolha) questao;
                for(String opcao : questaoMultiplaEscolha.obterOpcoes()) {
                    System.out.println(String.format("%s) %s", letras[indiceDaOpcao++], opcao));
                }
            }
            respostas.add(ProvasApp.obterEntrada(dispositivoEntrada));
        }
        return respostas;
    }

    public static void corrigirProva(Prova prova, ArrayList<String> respostas) {
        double pontosObtidos = prova.corrigirProva(respostas);
        System.out.println("Sua pontuação foi de: " + pontosObtidos);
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