import javax.swing.JOptionPane;
import java.util.ArrayList;

class Conta {
    private static int contador = 0;
    private String numero;
    private String titular;
    private double saldo;
    private String tipo;
    private ArrayList<String> historico;

    Conta(String titular, String tipo, double saldoInicial) {
        contador++;
        this.numero = String.format("CC-%04d", contador);
        this.titular = titular; this.tipo = tipo;
        this.saldo = saldoInicial;
        this.historico = new ArrayList<>();
        historico.add(String.format("Abertura: R$ %.2f", saldoInicial));
    }

    void depositar(double valor) {
        if (valor <= 0) {
            return;
        }

        saldo += valor;
        historico.add(String.format("Depósito: R$ %.2f", valor));
    }

    boolean sacar(double valor) {
        if (valor <= 0 || valor > saldo) {
            return false;
        }

        saldo -= valor;
        historico.add(String.format("Saque: R$ %.2f", valor));

        return true;
    }

    boolean transferir(Conta destino, double valor) {
        if (sacar(valor)) {
            destino.depositar(valor);

            historico.add(
                String.format("Transferência enviada para %s: R$ %.2f",
                    destino.getNumero(), valor)
            );

            return true;
        }

        return false;
    }

    void renderJuros() {
        if (tipo.equals("Poupança")) {
            double juros = saldo * 0.005;
            saldo += juros;

            historico.add(
                String.format("Rendimento de juros: R$ %.2f", juros)
            );
        }
    }

    String extratoHtml() {
        String html = "<html>"
                + "<h2>Extrato Bancário</h2>"
                + "<b>Número:</b> " + numero + "<br>"
                + "<b>Titular:</b> " + titular + "<br>"
                + "<b>Tipo:</b> " + tipo + "<br>"
                + "<b>Saldo atual:</b> R$ " + String.format("%.2f", saldo)
                + "<br><br>"
                + "<b>Histórico de operações:</b><br>";

        for (String operacao : historico) {
            html += "- " + operacao + "<br>";
        }

        html += "</html>";

        return html;
    }

    String getSumarioHtml() {
        return String.format(
            "<b>%s</b> | %s | Tipo: %s | <b>R$ %.2f</b>",
            numero, titular, tipo, saldo
        );
    }

    String getNumero() {
        return numero;
    }
}

public class MiniBanco {
    static ArrayList<Conta> contas = new ArrayList<>();
    static Conta contaAtual = null;

    public static void main(String[] args) {
        String[] opcoes = {
            "Abrir Conta",
            "Selecionar Conta",
            "Depositar",
            "Sacar",
            "Transferir",
            "Extrato",
            "Sair"
        };

        int opcao;

        do {
            String contaSelecionada;

            if (contaAtual == null) {
                contaSelecionada = "Nenhuma conta selecionada";
            } else {
                contaSelecionada = "Conta atual: " + contaAtual.getNumero();
            }

            opcao = JOptionPane.showOptionDialog(
                null,
                contaSelecionada + "\n\nEscolha uma operação:",
                "Mini-Banco",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                opcoes,
                opcoes[0]
            );

            switch (opcao) {
                case 0:
                    abrirConta();
                    break;

                case 1:
                    selecionarConta();
                    break;

                case 2:
                    depositar();
                    break;

                case 3:
                    sacar();
                    break;

                case 4:
                    transferir();
                    break;

                case 5:
                    extrato();
                    break;

                case 6:
                    break;
            }

        } while (opcao != 6 && opcao != JOptionPane.CLOSED_OPTION);
    }

    static void abrirConta() {
        String titular = JOptionPane.showInputDialog(
            "Digite o nome do titular:"
        );

        String[] tipos = {
            "Corrente",
            "Poupança"
        };

        int escolhaTipo = JOptionPane.showOptionDialog(
            null,
            "Selecione o tipo da conta:",
            "Tipo de Conta",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            tipos,
            tipos[0]
        );

        if (escolhaTipo == JOptionPane.CLOSED_OPTION) {
            return;
        }

        String tipo = tipos[escolhaTipo];

        double saldoInicial = Double.parseDouble(
            JOptionPane.showInputDialog(
                "Digite o saldo inicial:"
            )
        );

        Conta conta = new Conta(titular, tipo, saldoInicial);
        contas.add(conta);

        contaAtual = conta;

        JOptionPane.showMessageDialog(
            null,
            "Conta aberta com sucesso!\nNúmero: "
                + conta.getNumero()
        );
    }

    static void selecionarConta() {
        if (contas.isEmpty()) {
            JOptionPane.showMessageDialog(
                null,
                "Nenhuma conta cadastrada."
            );
            return;
        }

        String[] numeros = new String[contas.size()];

        for (int i = 0; i < contas.size(); i++) {
            numeros[i] = contas.get(i).getNumero();
        }

        int escolha = JOptionPane.showOptionDialog(
            null,
            "Selecione uma conta:",
            "Selecionar Conta",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            numeros,
            numeros[0]
        );

        if (escolha != JOptionPane.CLOSED_OPTION) {
            contaAtual = contas.get(escolha);

            JOptionPane.showMessageDialog(
                null,
                "Conta selecionada: "
                    + contaAtual.getNumero()
            );
        }
    }

    static void depositar() {
        if (contaAtual == null) {
            JOptionPane.showMessageDialog(
                null,
                "Selecione uma conta primeiro."
            );
            return;
        }

        double valor = Double.parseDouble(
            JOptionPane.showInputDialog(
                "Digite o valor do depósito:"
            )
        );

        if (valor <= 0) {
            JOptionPane.showMessageDialog(
                null,
                "O valor deve ser maior que zero."
            );
            return;
        }

        contaAtual.depositar(valor);

        JOptionPane.showMessageDialog(
            null,
            "Depósito realizado com sucesso!"
        );
    }

    static void sacar() {
        if (contaAtual == null) {
            JOptionPane.showMessageDialog(
                null,
                "Selecione uma conta primeiro."
            );
            return;
        }

        double valor = Double.parseDouble(
            JOptionPane.showInputDialog(
                "Digite o valor do saque:"
            )
        );

        if (contaAtual.sacar(valor)) {
            JOptionPane.showMessageDialog(
                null,
                "Saque realizado com sucesso!"
            );
        } else {
            JOptionPane.showMessageDialog(
                null,
                "Saque não realizado. Verifique o valor e o saldo."
            );
        }
    }

    static void transferir() {
        if (contaAtual == null) {
            JOptionPane.showMessageDialog(
                null,
                "Selecione uma conta de origem primeiro."
            );
            return;
        }

        if (contas.size() < 2) {
            JOptionPane.showMessageDialog(
                null,
                "É necessário ter pelo menos duas contas."
            );
            return;
        }

        String numeroDestino = JOptionPane.showInputDialog(
            "Digite o número da conta de destino:"
        );

        Conta destino = null;

        for (Conta conta : contas) {
            if (conta.getNumero().equalsIgnoreCase(numeroDestino)) {
                destino = conta;
                break;
            }
        }

        if (destino == null) {
            JOptionPane.showMessageDialog(
                null,
                "Conta de destino não encontrada."
            );
            return;
        }

        if (destino == contaAtual) {
            JOptionPane.showMessageDialog(
                null,
                "A conta de destino deve ser diferente da conta de origem."
            );
            return;
        }

        double valor = Double.parseDouble(
            JOptionPane.showInputDialog(
                "Digite o valor da transferência:"
            )
        );

        if (contaAtual.transferir(destino, valor)) {
            JOptionPane.showMessageDialog(
                null,
                "Transferência realizada com sucesso!"
            );
        } else {
            JOptionPane.showMessageDialog(
                null,
                "Transferência não realizada. Verifique o valor e o saldo."
            );
        }
    }

    static void extrato() {
        if (contaAtual == null) {
            JOptionPane.showMessageDialog(
                null,
                "Selecione uma conta primeiro."
            );
            return;
        }

        contaAtual.renderJuros();

        JOptionPane.showMessageDialog(
            null,
            contaAtual.extratoHtml()
        );
    }
}