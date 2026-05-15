/*-------------------------------------
Tema: Gestão de Clientes de um PT
Nome: Matondo Santiago
Numero: 33092
Ficheiro: PesquisarPagamentoData.java
Data: 11.02.2025
---------------------------------------*/

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import Calendario.*;
import SwingComponents.*;

public class PesquisarPagamentoData extends JFrame
{	
	private PainelSul sul;
	private PainelCentro centro;
	
	public PesquisarPagamentoData()
	{		
		super("Pesquisar Clientes");
		
		getContentPane().add( sul = new PainelSul(), BorderLayout.SOUTH);
		getContentPane().add( centro = new PainelCentro(), BorderLayout.CENTER);
		
		pack();
		setLocationRelativeTo(null);
		setVisible(true);		
	}
	
	class PainelCentro extends JPanel
	{		
		private JTextField data;
		public PainelCentro()
		{			
			JPanel painelData = new JPanel( new GridLayout(1, 1) );
			setLayout( new GridLayout(1, 2) );
								
			//linha 1
			add(new JLabel("Data de Pagamento "));
			add( data = new JTextField());
			
		}		
		
		public String getData()
		{
			return data.getText();
		}
		
		public void pesquisar()
		{
			PagamentoDadosTable.pesquisarPagamentoData(getData());
		}
	}
	
	class PainelSul extends JPanel implements ActionListener
	{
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