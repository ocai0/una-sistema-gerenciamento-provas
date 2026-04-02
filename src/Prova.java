import java.util.ArrayList;

class Prova {
    private String titulo = "";
    private List questoes = new ArrayList<Questao>();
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

    public adicionarQuestao(Questao novaQuestao) {
        this.questoes.add(novaQuestao);
        this.pontuacaoMaxima += novaQuestao.peso;
    }

    public double valorTotal() {
        return this.pontuacaoMaxima;
    }

    public double corrigirProva(List respostas) {
        throw new Exception("A fazer");
    }
}