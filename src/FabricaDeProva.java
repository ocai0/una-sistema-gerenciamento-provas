class FabricaDeProva {
    public static Prova gerar() {
        Prova prova = new Prova("Prova simples de lógica");
        try {
            prova.adicionarQuestao(new QuestaoMultiplaEscolha("Quanto são 2+2?", new String[]{"3", "6", "4", "22", "2"}, "2", 2));
            prova.adicionarQuestao(new QuestaoVerdadeiroFalso("\"2³ = 8\", verdadeiro ou falso?", true, 2));
        }
        catch(Exception e) {
            System.out.println(e);
        }
        return prova;
    }
}