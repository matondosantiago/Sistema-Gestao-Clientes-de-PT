/*-------------------------------------
Tema: Gestão de Clientes de um PT
Nome: Matondo Santiago
Numero: 33092
Ficheiro: LoginVisao.java
Data: 26.01.2025
---------------------------------------*/
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import SwingComponents.*;
import Calendario.*;
import javax.swing.UIManager.*;

public class loginVisao extends JFrame {
    private PainelCentro centro;
    private PainelSul sul;

    public loginVisao() {
        super("Tela de Login");

		definirTema();
        JPanel painelNorte = new JPanel();
        JLabel lbImagem = new JLabel(new ImageIcon("image/ab (5).jpeg"));
        painelNorte.add(lbImagem);

        getContentPane().add(painelNorte, BorderLayout.NORTH);
        getContentPane().add(centro = new PainelCentro(), BorderLayout.CENTER);
        getContentPane().add(sul = new PainelSul(), BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    class PainelCentro extends JPanel {
        private JTextField userJTF;
        private JPasswordField passwordJPF;
        private String correctUser = "33092", correctPassword = "ucan";

        public PainelCentro() {
            setLayout(new GridLayout(2, 2));

            add(new JLabel("Numero do Usuario"));
            add(userJTF = new JTextField());
			
            add(new JLabel("Senha"));
            add(passwordJPF = new JPasswordField());
			passwordJPF.setEchoChar('*');
			
            // Adiciona o KeyListener ao campo de senha
            passwordJPF.addKeyListener(new KeyAdapter() {
                public void keyPressed(KeyEvent e) {
                    if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                        realizarLogin();
                    }
                }
            });
        }

        public String getUser() {
            return userJTF.getText().trim();
        }

        public String getPassword() {
            return new String(passwordJPF.getPassword()).trim();
        }

        public void limparCampos() {
            userJTF.setText("");
            passwordJPF.setText("");
        }

        public boolean loginValido() {
            return getUser().equals(correctUser) && getPassword().equals(correctPassword);
        }

        private void realizarLogin() {
            if (loginValido()) {
                dispose();
                new MenuPrincipal();
            } else {
                JOptionPane.showMessageDialog(null, "Login Invalido, tente novamente!",
                        "Invalid Login", JOptionPane.ERROR_MESSAGE);
                limparCampos();
            }
        }
    }

    class PainelSul extends JPanel implements ActionListener {
        JButton entrarJB, sairJB;

        public PainelSul() {
            add(entrarJB = new JButton("Entrar"));
            entrarJB.setBackground(Color.BLUE);
            entrarJB.setForeground(Color.WHITE);

            add(sairJB = new JButton("Sair"));
            sairJB.setBackground(Color.RED);
            sairJB.setForeground(Color.WHITE);

            entrarJB.addActionListener(this);
            sairJB.addActionListener(this);
        }

        public void actionPerformed(ActionEvent evt) {
            if (evt.getSource() == entrarJB) {
                centro.realizarLogin();
            } else {
                dispose();
            }
        }
    }
	
	public void definirTema() 
	 {
        try {
            for (LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | UnsupportedLookAndFeelException e) {
        }
    }
	
    public static void main(String[] args) {
		//Vector_Tabelas.inic();
        new loginVisao();
    }
}
