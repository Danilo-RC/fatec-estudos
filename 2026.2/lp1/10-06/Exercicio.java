import javax.swing.JOptionPane;

public class Exercicio {

  public static void main(String[] args) {
    String nome = JOptionPane.showInputDialog(
      null,
      "Infome seu nome:",
      "Sistema XPTO",
      JOptionPane.QUESTION_MESSAGE
    );

    JOptionPane.showConfirmDialog(
      null,
      "Seu nome é " + nome,
      "Sistema XPTO",
      JOptionPane.YES_NO_CANCEL_OPTION
    );

    int idade = Integer.parseInt(
      JOptionPane.showInputDialog(
        null,
        "Infome sua idade",
        "Sistema XPTO",
        JOptionPane.QUESTION_MESSAGE
      )
    );

    //Float.parsefloat
    //Double.parsedouble

    Object[] vetorTurma = { "1º DS", "2º DS", "3º DS" };
    String turma = JOptionPane.showInputDialog(
      null,
      "Selecione a turma",
      "Sistema XPTO",
      JOptionPane.QUESTION_MESSAGE,
      null,
      vetorTurma,
      vetorTurma[0]
    ).toString();

    JOptionPane.showConfirmDialog(
      null,
      "Você está no " + turma,
      "SISTEMA XPTO",
      JOptionPane.YES_NO_CANCEL_OPTION
    );

    JOptionPane.showMessageDialog(
      null,
      "Aluno cadastrado na turma: " + turma,
      "Sistema XPTO",
      JOptionPane.INFORMATION_MESSAGE
    );

    //Criando um vetor de objetos genéricos
    Object[] opcoes = { "Cadastrar", "Cancelar", "Voltar" };
    JOptionPane.showOptionDialog(
      null,
      "Confirma o cadastro do aluno?",
      "Sistema XPTO",
      JOptionPane.DEFAULT_OPTION,
      JOptionPane.QUESTION_MESSAGE,
      null,
      opcoes,
      opcoes[0]
    );
  }
}
