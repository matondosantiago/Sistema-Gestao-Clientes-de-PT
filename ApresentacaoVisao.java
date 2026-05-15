/*-------------------------------------
Tema: Gestão de Clientes de Um PT
Nome: Matondo Santiago
Numero: 33092
Ficheiro: ApresentacaoVisao.java
Data: 25.01.2025
---------------------------------------*/
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import SwingComponents.*;
import Calendario.*;
import javax.swing.UIManager.*;

public class ApresentacaoVisao extends JFrame
{
	private PainelCentro centro;
	private PainelSul sul;
	public ApresentacaoVisao()
	{
		super("Tela de Entrada");
		
		definirTema();
		
		JPanel painelNorte = new JPanel();
		JLabel lbImagem = new JLabel(new ImageIcon("image/UCAN.jpg"));
		painelNorte.add(lbImagem);
		
		getContentPane().add(painelNorte, BorderLayout.NORTH);
		getContentPane().add(centro = new PainelCentro(), BorderLayout.CENTER);
		getContentPane().add(sul = new PainelSul(), BorderLayout.SOUTH);
		
		setSize(700, 700);
		setLocationRelativeTo(null);
		setVisible(true);
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	
	class PainelCentro extends JPanel implements ActionListener
	{
		JTextArea areaPrincipal;
		JCheckBox concordarJCB;
		
		public PainelCentro()
		{
			setLayout(new GridLayout(2,1));
			
			add(new JScrollPane(areaPrincipal = new JTextArea (10,10)));
			areaPrincipal.setFocusable(false);
			areaPrincipal.setText("Nome: Matondo Santiago\nN. 33092\n\n" +
                "Bem-vindo ao Sistema de Gestao de Clientes de PT Privado.\nEste sistema faz a gestao de clientes, " +
                "cadastro, contratos, e pagamentos em um PT privado.\n\n" +
                "Projeto criado na disciplina de Fundamentos de Programacao III, Engenharia Informatica - UCAN.\n\n" +
                "Uso exclusivo para estudantes e professores desta instituicao.\n" +
                "Se concorda com os termos, marque a opcao abaixo para avancar.");
			
			add(concordarJCB = new JCheckBox("Concordar com os Termos"));
			concordarJCB.addActionListener(this);
		}
		
		public void actionPerformed(ActionEvent evt)
		{
			if (evt.getSource() == concordarJCB)
				if (concordarJCB.isSelected())
					sul.activarBotao(true);
				else
					sul.activarBotao(false);
		}
	}
	
	class PainelSul extends JPanel implements ActionListener
	{
		JButton entrarJB, sairJB;
		public PainelSul()
		{
			add(entrarJB = new JButton("Entrar"));
			entrarJB.setBackground(Color.BLUE);
            entrarJB.setForeground(Color.WHITE);
			
			add(sairJB = new JButton("Sair"));
			sairJB.setBackground(Color.RED);
			sairJB.setForeground(Color.WHITE);
			
			activarBotao(false);
			
			entrarJB.addActionListener(this);
			sairJB.addActionListener(this);
			
			entrarJB.addKeyListener(new KeyAdapter() {
                public void keyPressed(KeyEvent e) {
                    if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                        entrar();
                    }
                }
            });
		}
	
		public void activarBotao(boolean estado)
		{
			entrarJB.setEnabled(estado);
		}
		
		private void entrar()
		{
				dispose();
				new loginVisao();
		}
		
		public void actionPerformed(ActionEvent evt)
		{
			if (evt.getSource() == entrarJB)
			{
				entrar();
			}
			else
				dispose();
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
	
	public static void main (String[] args)
	{
		Vector_Tabelas.inic();
		new ApresentacaoVisao();
	}
}