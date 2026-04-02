abstract class Questao implements Corrigivel {
    private String enunciado;
    private double peso;

    Questao() {}
    Questao(String _enunciado, double _peso) {
        this.definirEnunciado(_enunciado);
        this.definirPeso(_peso);
    }

    public void definirEnunciado(String _enunciado) {
        this.enunciado = _enunciado;
    }

    public String obterEnunciado() {
        return this.enunciado;
    }
    
    public void definirPeso(double _peso) {
        this.peso = _peso;
    }

    public double obterPeso() {
        return this.peso;
    }

}