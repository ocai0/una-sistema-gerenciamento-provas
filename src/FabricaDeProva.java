class FabricaDeProva {
    public static Prova gerar() {
        Prova prova = new Prova("Prova simples de lógica");
        prova.adicionarQuestao(new QuestaoMultiplaEscolha("Quanto são 2+2?", {"3", "6", "4", "22", "2"}, 2));
        prova.adicionarQuestao(new QuestaoVerdadeitoFalso("\"2³ = 8\", verdadeiro ou falso?", true));
        return prova;
    }
}