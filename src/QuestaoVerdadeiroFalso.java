class QuestaoVerdadeiroFalso extends Questao {
    boolean gabarito;
    QuestaoVerdadeiroFalso() {}
    QuestaoVerdadeiroFalso(String _enunciado) {
        this.definirEnunciado(_enunciado);
    }
    QuestaoVerdadeiroFalso(double _peso) {
        this.definirPeso(_peso);
    }
    QuestaoVerdadeiroFalso(String _enunciado, double _peso) {
        super(_enunciado, _peso);
    }
    QuestaoVerdadeiroFalso(String _enunciado, boolean _gabarito, double _peso) {
        super(_enunciado, _peso);
        this.definirGabarito(_gabarito);
    }

    public void definirGabarito(boolean _gabarito) {
        if(this.gabarito == true || this.gabarito == false) return;
        this.gabarito = _gabarito;
    }

    public double corrigir(String resposta) {
        boolean respostaConvertida = false;
        switch(resposta.toLowerCase()) {
            case "v":
            case "true":
                respostaConvertida = true;
            case "f":
            case "false":
                respostaConvertida = false;
        }
        if(this.gabarito == respostaConvertida) return 0;
        return this.obterPeso();
    }

}