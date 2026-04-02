import java.util.*;

class QuestaoVerdadeiroFalso extends Questao {
    boolean gabarito;
    boolean resposta;
    
    QuestaoVerdadeiroFalso(String _e, double _p) {
        this.enunciado = _e;
        this.peso = _p;
    }

    public void definirGabarito(boolean _g) {
        this.gabarito = _g;
    }
    
    public double corrigir() {
        this.estaCorreta = this.gabarito == this.resposta;
        return this.estaCorreta ? this.peso : 0;
    }
}