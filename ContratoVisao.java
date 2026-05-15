/*-------------------------------------
Tema: Gestão de Veterinária
Nome: Matondo Santiago
Numero: 33092
Ficheiro: ContratoVisao.java
Data: 20.01.2025
---------------------------------------*/

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import SwingComponents.*;
import Calendario.*;
import javax.swing.UIManager.*;

public class ContratoVisao extends JFrame
{
	PainelCentro centro;
	PainelSul sul;
	public ContratoVisao()
	{
		super("Cadastro de Contrato");
		
		JPanel painelNorte = new JPanel();
		JLabel lbImagem = new JLabel(new ImageIcon("image/contrato2.jpeg"));
		painelNorte.add(lbImagem);
		
		getContentPane().add(painelNorte, BorderLayout.NORTH);
		
		definirTema();
		
		getContentPane().add(centro = new PainelCentro(), BorderLayout.CENTER);
		getContentPane().add(sul = new PainelSul(), BorderLayout.SOUTH);
		
		setVisible(true);
		
		setSize(650, 650);
		setLocationRelativeTo(null);
	}
	
	public class PainelCentro extends JPanel
	{
		private JTextField idJTF;
		private JTextFieldData dataInicio, dataTermino;
		private JComboBox tipoServico, nomesJCB;
		public PainelCentro()
		{
			JPanel painelData = new JPanel( new GridLayout(1, 1) );
			JPanel angola = new JPanel( new GridLayout(1, 1) );
			setLayout(new GridLayout(5, 2, 5, 5));
			add(new JLabel("ID"));
			add( idJTF = new JTextField() );
			idJTF.setText("" + ContratosDadosTable.getNextID());
			idJTF.setEditable(false);
			
			
			add(new JLabel("Nome Cliente"));
			add( nomesJCB = new JComboBox( ClienteDadosTable.getAllNodes() ) );
			
			add(new JLabel("Tipo de Servico"));
			add(tipoServico = UInterfaceBox.createJComboBoxsTabela2("TipoServico.tab"));
			
			add(new JLabel("Data de Inicio do Contrato"));
			dataInicio = new JTextFieldData("Data?");
			painelData.add( dataInicio.getDTestField() );
			painelData.add( dataInicio.getDButton() );
			add(painelData);
			
			
			add(new JLabel("Data de Fim do Contrato"));
			dataTermino = new JTextFieldData("Data?");
			angola.add( dataTermino.getDTestField() );
			angola.add( dataTermino.getDButton() );
			add(angola);
		}
		
		public int getID()
		{
			return Integer.parseInt(idJTF.getText());
		}
		public String getNomeCliente()
		{
			return String.valueOf(nomesJCB.getSelectedItem());
		}
		public String getTipoServico()
		{
			return String.valueOf(tipoServico.getSelectedItem());
		}
		public String getDataInicio()
		{
			return dataInicio.getDTestField().getText();
		}
		public String getDataTermino()
		{
			return dataTermino.getDTestField().getText();
		}
		
		//ligacao entre a visao e o modelo
		public void salvar()
		{
			ContratoModelo modelo = new ContratoModelo(getID(), getNomeCliente(), getTipoServico(), getDataInicio(), getDataTermino());
			
			JOptionPane.showMessageDialog(null, modelo.toString());
			
			modelo.salvar();
		}
	}
	
	public class PainelSul extends JPanel implements ActionListener
	{
		JButton salvarJB, cancelarJB;
		
		public PainelSul()
		{
			setLayout(new FlowLayout());
			
			add(salvarJB = new JButton("Salvar", new ImageIcon ("image/save24.png")));
			salvarJB.setBackground(Color.BLUE);
            salvarJB.setForeground(Color.WHITE);
			
			add(cancelarJB = new JButton("Cancelar", new ImageIcon ("image/cancel24.png")));
			cancelarJB.setBackground(Color.RED);
			cancelarJB.setForeground(Color.WHITE);
			
			salvarJB.addActionListener(this);
			cancelarJB.addActionListener(this);
		}
		
		public void actionPerformed(ActionEvent evt)
		{
			if(evt.getSource() == salvarJB)
			{
				centro.salvar();
				dispose();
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
}