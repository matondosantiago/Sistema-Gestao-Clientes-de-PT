/*-------------------------------------
Tema: Gestão de Clientes de um PT
Nome: Matondo Santiago
Numero: 33092
Ficheiro: PesquisarContratoPorNome.java
Data: 04.02.2025
---------------------------------------*/

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import SwingComponents.*;

public class PesquisarContratoPorNome extends JFrame
{	
	private PainelSul sul;
	private PainelCentro centro;
	
	public PesquisarContratoPorNome()
	{		
		super("Pesquisar Contrato Por Nome");
		
		
		getContentPane().add( sul = new PainelSul(), BorderLayout.SOUTH);
		getContentPane().add( centro = new PainelCentro(), BorderLayout.CENTER);
		
		pack();
		setLocationRelativeTo(null);
		setVisible(true);		
	}
	
	class PainelCentro extends JPanel
	{		
		private JComboBox nomesJCB;
		
		
		public PainelCentro()
		{			
			setLayout( new GridLayout(1, 2) );
								
			//linha 1
			add( new JLabel("Escolha o Nome") );
			add( nomesJCB = new JComboBox( ContratosDadosTable.getAllNodes() ) );			
		}		
		
		public String getSelectedNome()
		{
			return String.valueOf( nomesJCB.getSelectedItem() );
		}

		public void pesquisar()
		{
			ContratosDadosTable file = new ContratosDadosTable("Contratos.DAT", 100);
			
			ContratoPnode node = file.getNode( getSelectedNome() );
			
			JOptionPane.showMessageDialog(null, node.toString());
		}
	}
	
	//-------- class interna Painel Sul -------
	class PainelSul extends JPanel implements ActionListener
	{
		//declaracao de variaveis
		private JButton PesquisarJBT, cancelarJBT;
		
		public PainelSul()
		{
			setLayout( new FlowLayout() );
			
			add( PesquisarJBT = new JButton("Pesquisar"));
			PesquisarJBT.setBackground(Color.BLUE);
            PesquisarJBT.setForeground(Color.WHITE);
			
			add (cancelarJBT = new JButton("Cancelar"));
			cancelarJBT.setBackground(Color.RED);
            cancelarJBT.setForeground(Color.WHITE);
			
			PesquisarJBT.addActionListener( this );
			cancelarJBT.addActionListener( this );
		}
		
		public void actionPerformed(ActionEvent evt)
		{
			if (evt.getSource() == PesquisarJBT)
			{
				centro.pesquisar();
				dispose();
			}
			else
				dispose();	//fechar o formulario
		}
	}
	
}