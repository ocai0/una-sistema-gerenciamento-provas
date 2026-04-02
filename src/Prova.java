import java.util.List;
import java.util.ArrayList;

class Prova {
    private String titulo = "";
    private List<Questao> questoes = new ArrayList<Questao>();
    double pontuacaoMaxima = .0f;
    
    Prova() {}
    
    Prova(String _titulo) {
        this.definirTitulo(_titulo);
    }
    
    public void definirTitulo(String _titulo) {
        this.titulo = _titulo;
    }
    
    public String obterTitulo() {
        return this.titulo;
    }

    public int adicionarQuestao(Questao novaQuestao) {
        this.questoes.add(novaQuestao);
        this.pontuacaoMaxima += novaQuestao.obterPeso();
        return this.questoes.size();
    }

    public double valorTotal() {
        return this.pontuacaoMaxima;
    }

    public double corrigirProva(List<String> respostas) {
        int indicePergunta = 0;
        double valorTotalObtido = .0f;
        for(String resposta : respostas) {
            Questao questao = this.questoes.get(indicePergunta++);
            double valorObtido = questao.corrigir(resposta);
            valorTotalObtido += valorObtido;
            System.out.println(String.format("Questão: \"%s\"\nResposta: %s\nGabarito: %f", questao.obterEnunciado(), resposta, valorObtido));
        }
        return valorTotalObtido;
    }

    public List<Questao> obterQuestoes() {
        return this.questoes;
    }
}