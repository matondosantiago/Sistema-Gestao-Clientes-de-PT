/*-------------------------------------
Tema: Gestão de Clientes de um PT
Nome: Matondo Santiago
Numero: 33092
Ficheiro: PesquisarClientes.java
Data: 04.02.2025
---------------------------------------*/

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import SwingComponents.*;

public class PesquisarClientes extends JFrame
{	
	private PainelSul sul;
	private PainelCentro centro;
	
	public PesquisarClientes()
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
		private JComboBox nacionalidadeJCB;
		
		public PainelCentro()
		{			
			setLayout( new GridLayout(1, 2) );
								
			//linha 1
			add( new JLabel("Escolha a nacionalidade") );
			add( nacionalidadeJCB = UInterfaceBox.createJComboBoxsTabela2("Nacionalidade.tab"));
			
		}		
		
		public String getNacionalidade()
		{
			return String.valueOf( nacionalidadeJCB.getSelectedItem() );
		}

		public void pesquisar()
		{
			ClienteDadosTable.pesquisarClientesPorNacionalidade( getNacionalidade() );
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
			
			//instanciar os componentes/Objectos e adicionar no Painel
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