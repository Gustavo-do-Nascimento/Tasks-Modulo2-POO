import javax.swing.JOptionPane;
import java.util.ArrayList;

class Veiculo {
    String placa;
    String tipo;
    int horaEntrada;

    Veiculo(String placa, String tipo, int horaEntrada) {
        this.placa = placa; this.tipo = tipo; this.horaEntrada = horaEntrada;
    }

    double calcularTarifa(int horaSaida) {
        int horas = Math.max(1, horaSaida - horaEntrada); // mínimo 1 hora
        return switch (tipo) {
            case "Carro"    -> 5.00 + horas * 3.00;
            case "Moto"     -> 2.00 + horas * 1.50;
            case "Caminhão" -> 10.00 + horas * 8.00;
            default -> throw new IllegalStateException("Tipo desconhecido: " + tipo);
        };
    }

    String ticketHtml(int horaSaida) {
        int horas = Math.max(1, horaSaida - horaEntrada);

        double taxaFixa;
        double valorHora;

        switch (tipo) {
            case "Carro":
                taxaFixa = 5.00;
                valorHora = 3.00;
                break;
            case "Moto":
                taxaFixa = 2.00;
                valorHora = 1.50;
                break;
            case "Caminhão":
                taxaFixa = 10.00;
                valorHora = 8.00;
                break;
            default:
                throw new IllegalStateException("Tipo desconhecido: " + tipo);
        }

        double subtotalHoras = horas * valorHora;
        double total = calcularTarifa(horaSaida);

        return "<html>"
                + "<h2>Ticket de Estacionamento</h2>"
                + "<b>Placa:</b> " + placa + "<br>"
                + "<b>Tipo:</b> " + tipo + "<br>"
                + "<b>Hora de entrada:</b> " + horaEntrada + "h<br>"
                + "<b>Hora de saída:</b> " + horaSaida + "h<br>"
                + "<b>Total de horas:</b> " + horas + "<br><br>"
                + "<b>Taxa fixa:</b> R$ " + String.format("%.2f", taxaFixa) + "<br>"
                + "<b>Valor por hora:</b> R$ " + String.format("%.2f", valorHora) + "<br>"
                + "<b>Subtotal das horas:</b> R$ " + String.format("%.2f", subtotalHoras) + "<br>"
                + "<hr>"
                + "<b>Total a pagar:</b> R$ " + String.format("%.2f", total)
                + "</html>";
    }
}

public class SistemaEstacionamento {
    static ArrayList<Veiculo> patio = new ArrayList<>();

    public static void main(String[] args) {
        String[] opcoes = {
            "Registrar Entrada",
            "Registrar Saída",
            "Listar Veículos no Pátio",
            "Sair"
        };

        int opcao;

        do {
            opcao = JOptionPane.showOptionDialog(
                null,
                "Escolha uma opção:",
                "Sistema de Estacionamento",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                opcoes,
                opcoes[0]
            );

            switch (opcao) {
                case 0:
                    registrarEntrada();
                    break;
                case 1:
                    registrarSaida();
                    break;
                case 2:
                    listarVeiculos();
                    break;
                case 3:
                    break;
            }

        } while (opcao != 3 && opcao != JOptionPane.CLOSED_OPTION);
    }

    static void registrarEntrada() {
        String placa = JOptionPane.showInputDialog("Digite a placa:");

        String[] tipos = {
            "Carro",
            "Moto",
            "Caminhão"
        };

        int escolhaTipo = JOptionPane.showOptionDialog(
            null,
            "Selecione o tipo do veículo:",
            "Tipo de Veículo",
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

        int horaEntrada = Integer.parseInt(
            JOptionPane.showInputDialog("Digite a hora de entrada (0-23):")
        );

        patio.add(new Veiculo(placa, tipo, horaEntrada));

        JOptionPane.showMessageDialog(
            null,
            "Entrada registrada com sucesso!"
        );
    }

    static void registrarSaida() {
        String placaBusca = JOptionPane.showInputDialog(
            "Digite a placa do veículo:"
        );

        for (int i = 0; i < patio.size(); i++) {
            Veiculo veiculo = patio.get(i);

            if (veiculo.placa.equalsIgnoreCase(placaBusca)) {
                int horaSaida = Integer.parseInt(
                    JOptionPane.showInputDialog(
                        "Digite a hora de saída (0-23):"
                    )
                );

                JOptionPane.showMessageDialog(
                    null,
                    veiculo.ticketHtml(horaSaida)
                );

                patio.remove(i);
                return;
            }
        }

        JOptionPane.showMessageDialog(
            null,
            "Veículo não encontrado no pátio."
        );
    }

    static void listarVeiculos() {
        if (patio.isEmpty()) {
            JOptionPane.showMessageDialog(
                null,
                "Não há veículos no pátio."
            );
            return;
        }

        String html = "<html><h2>Veículos no Pátio</h2>";

        for (Veiculo veiculo : patio) {
            html += "<b>Placa:</b> " + veiculo.placa
                    + " | <b>Tipo:</b> " + veiculo.tipo
                    + " | <b>Entrada:</b> " + veiculo.horaEntrada + "h<br>";
        }

        html += "</html>";

        JOptionPane.showMessageDialog(
            null,
            html
        );
    }
}