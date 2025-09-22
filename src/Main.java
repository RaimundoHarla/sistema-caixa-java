import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        String opcao = "";
        int opcao1 = 0;
        double valorCompra = 0;

        while (opcao1 != 3) {
            opcao1 = 0;
            opcao = JOptionPane.showInputDialog("Escolha uma opção\n" +
                    "1 - Adicionar\n" +
                    "2 - Finalizar compra\n" +
                    "3 - Sair");

            if (opcao == null) {
                break; 
            }

            if (opcao.equalsIgnoreCase("1") ||
                    opcao.equalsIgnoreCase("2") ||
                    opcao.equalsIgnoreCase("3")) {
                opcao1 = Integer.parseInt(opcao);
            }

            switch (opcao1) {
                case 1:
                    valorCompra += Double.parseDouble(JOptionPane.showInputDialog("Digite o valor do produto:"));
                    if (valorCompra < 0) {
                        JOptionPane.showMessageDialog(null, "Valor inválido");
                        valorCompra = 0;
                        break;
                    } else {
                        JOptionPane.showMessageDialog(null, "Produto adicionado com sucesso!");
                        break;
                    }
                case 2:
                    if (valorCompra > 100) {
                        double desconto = valorCompra * 0.10;
                        valorCompra = valorCompra - desconto;
                        JOptionPane.showMessageDialog(null, "Total da compra: " +
                                (valorCompra));
                    } else {
                        JOptionPane.showMessageDialog(null, "Total da compra: " + valorCompra);
                    }
                    String pagamentoString = JOptionPane.showInputDialog("Qual a forma de pagamento\n" +
                            "1 - Dinheiro\n" +
                            "2 - Pix\n" +
                            "3 - Cartão");
                    int pagamentoInt = Integer.parseInt(pagamentoString);
                    switch (pagamentoInt) {
                        case 1:
                            double dinheiro = Double.parseDouble(JOptionPane.showInputDialog("Qual o valor pago?"));
                            if (dinheiro < valorCompra) {
                                JOptionPane.showMessageDialog(null, "Valor inválido");
                            } else if (dinheiro == valorCompra) {
                                JOptionPane.showMessageDialog(null, "Valor pago com sucesso!");
                            } else {
                                double troco = dinheiro - valorCompra;
                                JOptionPane.showMessageDialog(null, "Troco: " + troco);
                            }
                            break;
                        case 2:
                            double descontoPix = valorCompra * 0.02;
                            JOptionPane.showMessageDialog(null, "Total da compra com pix: " +
                                    (valorCompra - descontoPix));
                            break;
                        case 3:
                            JOptionPane.showInputDialog("Crédito ou débito?");
                            break;
                    }
                    valorCompra = 0;
                    break;
                case 3:
                    JOptionPane.showMessageDialog(null, "Saindo do programa");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Escolha uma opção válida");
                    break;
            }
        }
    }
}