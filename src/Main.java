
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {

        // Cabeçalho do sistema
        System.out.println("======================================");
        System.out.println("          QUIZ DE CONHECIMENTOS       ");
        System.out.println("======================================");
        System.out.println("Aluno: Pedro de Paula Milhomem Amaral");
        System.out.println("Professor: Brenno Pimenta");
        System.out.println("Faculdade: UNIFAN ");
        System.out.println("======================================");
        System.out.println();

        // Lista que armazenara as 15 questoes
        List<Questões> questoes = new ArrayList<>();

        // Cadastro das questoes
        adicionarQuestao(questoes,
                "1. Qual desses campeões é top lanner?",
                "A) Lee Sin", "B) Aatrox", "C) Draven",
                "D) Zoe", "E) LeBlanc", "B");

        adicionarQuestao(questoes,
                "2. Qual desses campeões é mid lanner? ",
                "A) Akali", "B) Fiddlesticks", "C) Caitlyn",
                "D) Sejuani", "E) Leona", "A");

        adicionarQuestao(questoes,
                "3. Qual desses campeões é jungler?",
                "A) Kayle", "B) Urgot", "C) Kayn",
                "D) Yasuo", "E) Varus", "C");

        adicionarQuestao(questoes,
                "4. Qual desses campeões é ADC?",
                "A) Yuumi", "B) Rengar", "C) Kha'zix",
                "D) Aphelios", "E) Lissandra", "D");

        adicionarQuestao(questoes,
                "5. Qual desses campeões é suporte?",
                "A) Trundle", "B) Viego", "C) Mordekaiser",
                "D) Vayne", "E) Milio", "E");

        adicionarQuestao(questoes,
                "6. Qual é o jogador que mais ganhou Worlds?",
                "A) Faker", "B) Gumayusi", "C) Zeka",
                "D) ShowMaker", "E) BrTT", "A");

        adicionarQuestao(questoes,
                "7. Qual é o time com mais títulos de CBLOL?",
                "A) Pain Gaming", "B) INTZ", "C) Kabum",
                "D) Furia", "E) Loud", "B");

        adicionarQuestao(questoes,
                "8. Qual jogador fez a volta olímpica na final do CBLOL?",
                "A) BrTT", "B) 4Lan", "C) Mylon",
                "D) Tockers", "E) Revolta", "C");

        adicionarQuestao(questoes,
                "9. Qual o top lanner que mais ganhou CBLOL?",
                "A) Vvvert", "B) Zest", "C) Tay",
                "D) Robo", "E) Mylon", "D");

        adicionarQuestao(questoes,
                "10. Qual maior streamer de LoL brasileiro?",
                "A) Baiano", "B) Yetz",
                "C) Jukes", "D) Clovão Bengala", "E) Pato Papão", "A");

        adicionarQuestao(questoes,
                "11. Quem e a filho(a) da Ambessa Medarda?",
                "A) Darius", "B) Karma",
                "C) Mel", "D) katarina", "E) Talon", "C");

        adicionarQuestao(questoes,
                "12. Qual desses itens é um iten AP?",
                "A) Força da Trindade", "B) Eco de Ludén ", "C) Cutelo Negro", "D) Ruptor Divino", "E) Benção de Mikael", "B");

        adicionarQuestao(questoes,
                "13. Qual é a bota de Attack Speed?",
                "A) Botas Galvanizadas de Aço()", "B) Bota de Mercúrio()", "C) Botas da Rapidez()",
                "D) Botas de Graves()", "E) Botas de Ionia()", "D");

        adicionarQuestao(questoes,
                "14. Qual desses personagens usam energia?",
                "A) Seraphine", "B) Leona", "C) Sett",
                "D) Yasuo", "E) Zed", "E");

        adicionarQuestao(questoes,
                "15. Qual o mid lanner não sabe jogar de Katarina?",
                "A) Yoda", "B) Tockers", "C) Kami",
                "D) Takeshi", "E) Tutsz", "C");

        // Contador de respostas corretas
        int acertos = 0;

        System.out.println("O quiz possui "
                + questoes.size() + " questoes.");
        System.out.println("Digite A, B, C, D ou E.");
        System.out.println();

        // Percorre todas as questoes da lista
        for (int i = 0; i < questoes.size(); i++) {

            Questões questaoAtual = questoes.get(i);

            System.out.println("--------------------------------------");
            System.out.println("Questao " + (i + 1)
                    + " de " + questoes.size());
            System.out.println();

            // Exibe o enunciado e as alternativas
            questaoAtual.escrevaQuestao();

            // Le a resposta do usuario
            String resposta = questaoAtual.leiaResposta();

            // Verifica se a resposta esta correta
            if (questaoAtual.isCorreta(resposta)) {
                acertos++;
            }
        }

        // Calcula a porcentagem de acertos
        double porcentagem =
                (acertos * 100.0) / questoes.size();

        // Apresenta o resultado final
        System.out.println("======================================");
        System.out.println("           RESULTADO FINAL            ");
        System.out.println("======================================");
        System.out.println("Total de questoes: " + questoes.size());
        System.out.println("Quantidade de acertos: " + acertos);

        System.out.printf(
                Locale.forLanguageTag("pt-BR"),
                "Porcentagem de acertos: %.2f%%%n",
                porcentagem
        );

        System.out.println();
        System.out.println("Obrigado por participar do Quiz!");
        System.out.println("Esperamos que tenha se divertido!");
        System.out.println("======================================");
    }

    // Metodo auxiliar para criar e cadastrar uma questao
    private static void adicionarQuestao(
            List<Questões> lista,
            String pergunta,
            String opcaoA,
            String opcaoB,
            String opcaoC,
            String opcaoD,
            String opcaoE,
            String correta) {

        Questões novaQuestao = new Questões();

        novaQuestao.pergunta = pergunta;
        novaQuestao.opcaoA = opcaoA;
        novaQuestao.opcaoB = opcaoB;
        novaQuestao.opcaoC = opcaoC;
        novaQuestao.opcaoD = opcaoD;
        novaQuestao.opcaoE = opcaoE;
        novaQuestao.correta = correta;

        lista.add(novaQuestao);
    }
}
