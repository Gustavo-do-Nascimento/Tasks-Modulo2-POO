import javax.swing.JOptionPane;

class Aluno {
    private String nome;
    private String matricula;
    private double nota1;
    private double nota2;

    Aluno(String nome, String matricula, double nota1, double nota2) {
        this.nome = nome; this.matricula = matricula;
        this.nota1 = nota1; this.nota2 = nota2;
    }

    double getMedia() {
        return (nota1 + nota2) / 2;
    }

    String getSituacao() {
        double media = getMedia();

        if (media >= 7) {
            return "Aprovado";
        } else if (media >= 5) {
            return "Recuperação";
        } else {
            return "Reprovado";
        }
    }

    String fichaHtml() {
        String cor;

        if (getSituacao().equals("Aprovado")) {
            cor = "green";
        } else if (getSituacao().equals("Recuperação")) {
            cor = "orange";
        } else {
            cor = "red";
        }

        return "<html>"
                + "<h2>Ficha do Aluno</h2>"
                + "<b>Nome:</b> " + nome + "<br>"
                + "<b>Matrícula:</b> " + matricula + "<br>"
                + "<b>Nota 1:</b> " + nota1 + "<br>"
                + "<b>Nota 2:</b> " + nota2 + "<br>"
                + "<b>Média:</b> " + getMedia() + "<br>"
                + "<b>Situação:</b> <font color='" + cor + "'>"
                + getSituacao() + "</font>"
                + "</html>";
    }
}

public class CadastroAluno {
    public static void main(String[] args) {
        String nome = JOptionPane.showInputDialog("Digite o nome do aluno:");
        String matricula = JOptionPane.showInputDialog("Digite a matrícula:");

        double nota1 = Double.parseDouble(
                JOptionPane.showInputDialog("Digite a nota 1:")
        );

        double nota2 = Double.parseDouble(
                JOptionPane.showInputDialog("Digite a nota 2:")
        );

        Aluno aluno = new Aluno(nome, matricula, nota1, nota2);

        JOptionPane.showMessageDialog(
                null,
                aluno.fichaHtml()
        );
    }
}