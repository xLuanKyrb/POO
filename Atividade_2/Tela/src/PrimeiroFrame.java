import javax.swing.*;

public class PrimeiroFrame {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Primeira Tela");

        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setSize(400, 150);

        JPanel panel = new JPanel();
        JLabel label = new JLabel("Nome");
        JTextField campo = new JTextField(20);
        JButton botao = new  JButton("OK");

        panel.add(label);
        panel.add(campo);
        panel.add(botao);

        frame.add(panel);
        frame.setVisible(true);
    }
}
