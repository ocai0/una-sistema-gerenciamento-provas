import java.util.*;

class Prova {
    private double valorMaximo = 0;
    String titulo;
    ArrayList<Questao> questoes = new ArrayList<Questao>();
    double valorObtido = 0;

    Prova(String _titulo) {
        this.titulo = _titulo;
    }

    void adicionarQuestao(Questao _questao) {
        this.questoes.add(_questao);
        this.valorMaximo += _questao.peso;

    }

    double valorTotal() {
        return this.valorMaximo;
    }

    double corrigirProva() {
        this.valorObtido = 0;
        for(Questao q : this.questoes) this.valorObtido += q.corrigir();
        return this.valorObtido;
    }
}