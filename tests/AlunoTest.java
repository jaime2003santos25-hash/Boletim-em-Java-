/**
 * Teste manual da classe Aluno, sem dependências externas.
 *
 * Como rodar (na raiz do projeto):
 *   javac -d out src/Aluno.java tests/AlunoTest.java
 *   java -cp out AlunoTest
 */
public class AlunoTest {

    private static int verificacoes = 0;

    private static void verificar(boolean condicao, String mensagem) {
        verificacoes++;
        if (!condicao) {
            throw new AssertionError("FALHOU: " + mensagem);
        }
        System.out.println("OK: " + mensagem);
    }

    public static void main(String[] args) {
        Aluno aprovado = new Aluno("Ana", 1, 17, 8.0, 9.0);
        verificar(aprovado.calcularMedia() == 8.5, "média de 8 e 9 é 8.5");
        verificar("APROVADO".equals(aprovado.verificarAprovacao()),
                "média 8.5 aprova");

        Aluno reprovado = new Aluno("Bruno", 2, 18, 5.0, 6.0);
        verificar(reprovado.calcularMedia() == 5.5, "média de 5 e 6 é 5.5");
        verificar("REPROVADO".equals(reprovado.verificarAprovacao()),
                "média 5.5 reprova");

        boolean rejeitou = false;
        try {
            aprovado.setNota1(11.0);
        } catch (IllegalArgumentException e) {
            rejeitou = true;
        }
        verificar(rejeitou, "nota acima de 10 é rejeitada");
        verificar(aprovado.getNota1() == 8.0,
                "nota original é mantida após rejeição");

        System.out.println("\nTodas as " + verificacoes + " verificações passaram.");
    }
}
