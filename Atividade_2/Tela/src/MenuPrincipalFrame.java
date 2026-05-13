import javax.swing.*;
import java.awt.*;

public class MenuPrincipalFrame extends JFrame {
    private JButton btnAluno;
    private JButton btnCurso;

    public MenuPrincipalFrame(){
        setTitle("MenuPrincipal");
        setSize(400,200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        JPanel painel = new JPanel();
        painel.setLayout(new GridLayout(3,1,10,10));

        JLabel titulo = new JLabel("Sistema Acadêmico", SwingConstants.CENTER);
        btnAluno = new JButton("Cadastro de Aluno");
        btnCurso = new JButton("Cadastro de Curso");

        painel.add(titulo);
        painel.add(btnAluno);
        painel.add(btnCurso);

        add(painel);

        btnAluno.addActionListener(e -> new CadastroAlunoFrame());
        btnCurso.addActionListener(e -> new CadastroCursoFrame());

        setVisible(true);
    }
}
