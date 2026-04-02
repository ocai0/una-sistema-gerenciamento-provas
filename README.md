## Sistema de gerenciamento de provas
Só um pequeno exercício de Java

### Qual a ideia aqui
Criar uma aplicação de terminal que atue como prova simples e que seja corrigida automaticamente. Ela precisa ter:
- Interface `Corrigivel`, que todas as questões devem herdar, e:
    - Com método `double corrigir(String)`;
- Classe abstrata `Questao`, que implementa `Corrigivel`, e:
    - Possui atributo `String enunciado`;
    - Possui atributo `double peso`;
- Classe `QuestaoMultiplaEscolha`, que herda de `Questao`, e:
    - Possui atributo `List alternativas`;
    - Possui atributo `String gabarito`;
    - Se resposta escolhida == gabarito, então retorna peso. Do contrário, retorne 0;
- Classe `QuestaoVerdadeiroFalso`, que herda de `Questao`, e:
    - Possui atributo `boolean gabarito`;
    - *É esperado que aceite as seguintes entradas = ["V", "F", "true", "false"]
    - Se resposta escolhida == gabarito, então retorna peso. Do contrário, retorne 0;
- Classe Prova, e:
    - Possui atributo `String titulo`;
    - Possui atributo `List questoes`;
    - Possui método `void adicionarQuestao(Questao)`;
    - Possui método `double valorTotal()`, que retorna a pontuação máxima da prova;
    - Possui método `double corrigirProva(List respostas)`, onde o número de respostas deve ser igual o número de questões;
- Classe `ProvasApp`, com o `main` e um menu, com as seguintes opções:
    1. Listar questões
    2. Responder e corrigir prova
    3. Sair

#### Regras:
- A prova deve ser criada e preenchida automaticamente com pelo menos uma questão de cada tipo previamente criado
- Ao escolher `Responder e corrigir prova`, o programa deve pedir a resposta do aluno para cada questão e ao final, exibir:
    - Nota por questão
    - Nota total
    - Valor total da prova

