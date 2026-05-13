import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CadastroCursoFrame extends JFrame {
    private JTextField txtNomeCurso;
    private JTextField txtCargaHoraria;
    private JButton btnSalvar;
    private JButton btnLimpar;
    private JButton btnExibir;
    private JTextArea txtObservacao;

    JLabel labelExibir = new JLabel();

    public CadastroCursoFrame(){
        setTitle("Cadastro de Curso");
        setSize(700,500);
        setLocationRelativeTo(null);

        JPanel painel = new JPanel(new GridLayout(5,2,10,10));
        painel.add(new JLabel("Nome do curso"));
        txtNomeCurso = new JTextField();
        painel.add(txtNomeCurso);

        painel.add(new JLabel("Carga Horária:"));
        txtCargaHoraria = new JTextField();
        painel.add(txtCargaHoraria);

        painel.add(new JLabel("Observacao"));
        txtObservacao = new JTextArea(10,30);
        painel.add(txtObservacao);

        btnLimpar = new JButton("Limpar");
        painel.add(new JLabel());
        painel.add(btnLimpar);

        btnSalvar = new JButton("Salvar");
        painel.add(new JLabel());
        painel.add(btnSalvar);

        btnExibir = new JButton("Exibir");
        painel.add(new JLabel());
        painel.add(btnExibir);


        add(painel);

        btnSalvar.addActionListener(e -> salvarCurso());

        btnExibir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                btnExibir.setText("Botao clicado");
            }
        });

        btnLimpar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtCargaHoraria.setText("");
                txtNomeCurso.setText("");
            }
        });
        setVisible(true);
    }

    private void salvarCurso(){
        String nomeCurso = txtNomeCurso.getText().trim();
        String cargaHoraria = txtCargaHoraria.getText().trim();
        String observacao = txtObservacao.getText().trim();

        if (nomeCurso.isEmpty() || cargaHoraria.isEmpty()){
            JOptionPane.showMessageDialog(this,
                    "Preencha todos os campos.",
                    "Erro de validação",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        JOptionPane.showMessageDialog(this,
                "Curso cadastrado com sucesso!\nCurso:" + nomeCurso + "\nCarga Horária: " + cargaHoraria);
    }
}
