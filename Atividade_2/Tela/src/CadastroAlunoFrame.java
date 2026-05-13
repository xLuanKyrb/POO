import javax.swing.*;
import java.awt.*;

public class CadastroAlunoFrame extends JFrame {
    private JTextField txtNome;
    private JTextField txtMatricula;
    private JTextField txtIdade;
    private JButton btnSalvar;

    public CadastroAlunoFrame(){
        setTitle("Cadastro de Aluno");
        setSize(450,200);
        setLocationRelativeTo(null);

        JPanel painel = new JPanel(new GridLayout(4,2,10,10));
        painel.add(new JLabel("Nome: "));
        txtNome = new JTextField();
        painel.add(txtNome);

        painel.add(new JLabel("Matricula:"));
        txtMatricula = new JTextField();
        painel.add(txtMatricula);

        painel.add(new JLabel("Idade: "));
        txtIdade = new JTextField();
        painel.add(txtIdade);

        btnSalvar = new JButton("Salvar");
        painel.add(new JLabel());
        painel.add(btnSalvar);

        add(painel);

        btnSalvar.addActionListener(e -> salvarAluno());

        setVisible(true);
    }

    private void salvarAluno(){
        String nome = txtNome.getText().trim();
        String matricula = txtMatricula.getText().trim();
        String idade = txtIdade.getText().trim();

        if (nome.isEmpty() || matricula.isEmpty()){
            JOptionPane.showMessageDialog(this,
                    "Preencha todos os campos.",
                    "Erro de validação",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        JOptionPane.showMessageDialog(this,
                "Aluno cadastrado com sucesso!\nNome: " + nome + "\nMatricula: " + matricula);
    }
}
