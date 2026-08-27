import javax.swing.JOptionPane;

class Contato {
    String nome;
    String telefone;
    String email;

    Contato(String nome, String telefone, String email) {
        this.nome = nome; this.telefone = telefone; this.email = email;
    }

    String toHtml() {
        return String.format("<b>%s</b> | Tel: %s | Email: %s", nome, telefone, email);
    }
}

public class AgendaContatos {
    static Contato[] contatos = new Contato[50];
    static int numContatos = 0;

    public static void main(String[] args) {
        String[] opcoes = {
            "Adicionar",
            "Listar Todos",
            "Buscar por Nome",
            "Remover",
            "Sair"
        };

        int opcao;

        do {
            opcao = JOptionPane.showOptionDialog(
                null,
                "Escolha uma opção:",
                "Agenda de Contatos",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                opcoes,
                opcoes[0]
            );

            switch (opcao) {
                case 0:
                    adicionar();
                    break;
                case 1:
                    listar();
                    break;
                case 2:
                    buscar();
                    break;
                case 3:
                    remover();
                    break;
                case 4:
                    break;
            }

        } while (opcao != 4 && opcao != JOptionPane.CLOSED_OPTION);
    }

    static void adicionar() {
        if (numContatos >= contatos.length) {
            JOptionPane.showMessageDialog(
                null,
                "A agenda está cheia."
            );
            return;
        }

        String nome = JOptionPane.showInputDialog("Digite o nome:");
        String telefone = JOptionPane.showInputDialog("Digite o telefone:");
        String email = JOptionPane.showInputDialog("Digite o email:");

        contatos[numContatos++] = new Contato(nome, telefone, email);

        JOptionPane.showMessageDialog(
            null,
            "Contato adicionado com sucesso!"
        );
    }

    static void listar() {
        if (numContatos == 0) {
            JOptionPane.showMessageDialog(
                null,
                "A agenda está vazia."
            );
            return;
        }

        String html = "<html><h2>Lista de Contatos</h2>";

        for (int i = 0; i < numContatos; i++) {
            html += contatos[i].toHtml() + "<br>";
        }

        html += "</html>";

        JOptionPane.showMessageDialog(
            null,
            html
        );
    }

    static void buscar() {
        String termo = JOptionPane.showInputDialog(
            "Digite o nome para buscar:"
        );

        String html = "<html><h2>Resultados da Busca</h2>";
        boolean encontrou = false;

        for (int i = 0; i < numContatos; i++) {
            if (contatos[i].nome.toLowerCase().contains(termo.toLowerCase())) {
                html += contatos[i].toHtml() + "<br>";
                encontrou = true;
            }
        }

        html += "</html>";

        if (encontrou) {
            JOptionPane.showMessageDialog(null, html);
        } else {
            JOptionPane.showMessageDialog(
                null,
                "Nenhum contato encontrado."
            );
        }
    }

    static void remover() {
        String nomeBusca = JOptionPane.showInputDialog(
            "Digite o nome exato do contato que deseja remover:"
        );

        for (int i = 0; i < numContatos; i++) {
            if (contatos[i].nome.equalsIgnoreCase(nomeBusca)) {

                int confirmacao = JOptionPane.showConfirmDialog(
                    null,
                    "Deseja remover o contato " + contatos[i].nome + "?",
                    "Confirmar remoção",
                    JOptionPane.YES_NO_OPTION
                );

                if (confirmacao == JOptionPane.YES_OPTION) {
                    for (int j = i; j < numContatos - 1; j++) {
                        contatos[j] = contatos[j + 1];
                    }

                    contatos[numContatos - 1] = null;
                    numContatos--;

                    JOptionPane.showMessageDialog(
                        null,
                        "Contato removido com sucesso!"
                    );
                }

                return;
            }
        }

        JOptionPane.showMessageDialog(
            null,
            "Contato não encontrado."
        );
    }
}