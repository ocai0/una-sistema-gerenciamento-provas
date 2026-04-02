import java.util.ArrayList;

class QuestaoMultiplaEscolha extends Questao {
    int gabarito = -1;
    ArrayList<String> opcoes = new ArrayList<>();

    QuestaoMultiplaEscolha() {
        super();
    }
    QuestaoMultiplaEscolha(String _enunciado) {
        this.definirEnunciado(_enunciado);
    }
    QuestaoMultiplaEscolha(double _peso) {
        this.definirPeso(_peso);
    }
    QuestaoMultiplaEscolha(String _enunciado, double _peso) {
        super(_enunciado, _peso);
    }
    QuestaoMultiplaEscolha(String _enunciado, String[] _opcoes, int _gabarito, double _peso) {
        super(_enunciado, _peso);
        for(String opcao : _opcoes) this.adicionarOpcao(opcao);
        this.definirGabarito(_gabarito);
    }
    QuestaoMultiplaEscolha(String _enunciado, String[] _opcoes, String _gabarito, double _peso) throws Exception {
        super(_enunciado, _peso);
        for(String opcao : _opcoes) this.adicionarOpcao(opcao);
        this.definirGabarito(_gabarito);
    }

    public void definirGabarito(int _gabarito) {
        if(this.gabarito != -1) return;
        this.gabarito = _gabarito;
    }

    public void definirGabarito(String opcao) throws Exception {
        int indiceDaOpcao = this.opcoes.indexOf(opcao);
        if(indiceDaOpcao == -1) throw new Exception("Opcao: \"" + opcao + "\" não foi cadastrado");
        this.gabarito = indiceDaOpcao;
    }

    public int adicionarOpcao(String _opcao) {
        this.opcoes.add(_opcao);
        return this.opcoes.size();
    }

    public ArrayList<String> obterOpcoes() {
        return this.opcoes;
    }

    public double corrigir(String resposta) {
        return .0f;
    }
}