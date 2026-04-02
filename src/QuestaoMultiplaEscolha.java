import java.util.*;

class QuestaoMultiplaEscolha extends Questao {
    ArrayList<String> alternativas = new ArrayList();
    String gabarito;
    String resposta;

    QuestaoMultiplaEscolha(String _e, double _p) {
        this.enunciado = _e;
        this.peso = _p;
    }

    public void adicionarOpcoes(String[] opcoes) {
        for(String opcao : opcoes) {
            this.alternativas.add(opcao);
        }
    }

    public double corrigir() {
        this.estaCorreta = this.gabarito.equalsIgnoreCase(this.resposta);
        return this.estaCorreta ? this.peso : 0;
    }

    public void definirGabaritoPorIndice(int indice) {
        this.gabarito = this.alternativas.get(indice);
    }
}