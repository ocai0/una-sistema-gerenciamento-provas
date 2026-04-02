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
        int indiceDaQuestao = 0;
        int totalDeQuestoes = prova.questoes.size();

        do { 
            Questao questao = prova.questoes.get(indiceDaQuestao);
            System.out.println((indiceDaQuestao + 1) + ": " + questao.enunciado);
            indiceDaQuestao++;
        } 
        while(indiceDaQuestao < totalDeQuestoes);
    }

    public static void responderProva(Prova prova, Scanner dispositivoEntrada) {
        //para cada pergunta
        for(Questao q : prova.questoes) {
            // exibe a pergunta
            System.out.println(q.enunciado);
            if(q instanceof QuestaoMultiplaEscolha) {
                QuestaoMultiplaEscolha qMultEscolha = (QuestaoMultiplaEscolha) q;
                int index = 0;
                for(String alternativa : qMultEscolha.alternativas) {
                    System.out.println(String.format("%d) %s", ++index, alternativa));
                }
                int indiceResposta = Integer.parseInt(ProvasApp.obterEntrada(dispositivoEntrada)) - 1;
                qMultEscolha.resposta = qMultEscolha.alternativas.get(indiceResposta);
            }

            if(q instanceof QuestaoVerdadeiroFalso) {
                QuestaoVerdadeiroFalso qVF = (QuestaoVerdadeiroFalso) q;
                String resposta = ProvasApp.obterEntrada(dispositivoEntrada);
                switch(resposta.toLowerCase()) {
                    case "v":
                    case "true":
                        qVF.resposta = true;
                        break;
                    case "f":
                    case "false":
                        qVF.resposta = false;
                        break;
                }
            }
            // retorna resposta
        }
    }

    public static void corrigirProva(Prova prova) {
        prova.corrigirProva();
    }

    public static void exibirResultados(Prova prova) {
        // pra cada pergunta
        int index = 0;
        for(Questao q : prova.questoes) {
            // exibir numero e nota obtida
            double pontuacaoObtida = q.estaCorreta ? q.peso : 0;
            System.out.println(String.format("Pontiuação obtida na questão %s: %.1f", index+1, pontuacaoObtida));
            index++;
        }
        // valor Obtido na prova
        System.out.println(String.format("Valor total da prova: %.1f", prova.valorTotal()));
        // valor maximo da prova
        System.out.println(String.format("Valor obtido: %.1f", prova.valorObtido));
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

    public static Prova gerarProva() {
        Prova prova = new Prova("Bora testar essa matemática ai");
        QuestaoMultiplaEscolha q1 = new QuestaoMultiplaEscolha("Quanto é 1+1?", 2);
        q1.adicionarOpcoes(new String[]{"1", "2"});
        q1.definirGabaritoPorIndice(1);
        prova.adicionarQuestao(q1);
        
        QuestaoVerdadeiroFalso q2 = new QuestaoVerdadeiroFalso("True é sim?", 1);
        q2.definirGabarito(true);
        prova.adicionarQuestao(q2);
        return prova;
    }
}