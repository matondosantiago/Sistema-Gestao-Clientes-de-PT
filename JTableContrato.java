
/*-------------------------------------
Tema: Gestão de Contratos de um PT
Nome: Matondo Santiago
Numero: 33092
Ficheiro: JTableContrato.java
Data: 02.02.2025
---------------------------------------*/
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.text.DecimalFormat;

public class JTableContrato extends JFrame //implements ActionListener
{
	JTable table;
	DefaultTableModel model;	
	JPanel painelNorte, painelSul;
	String colunas[] = {"ID", "Nome", "Tipo de Servico", "Data Inicio", "Data de Termino"};
	JButton listar, cancelar;
	JComboBox nome;
	public JTableContrato()
	{
		table = new JTable();
		model = new DefaultTableModel(null, colunas);
		
		criarPainelSul();
		
		table.setModel(model);
		
		//definir o tamanho das colunas
		table.getColumnModel().getColumn(0).setPreferredWidth(25);
		
		//define a cor do texto da linha sublinhada
		table.setSelectionForeground(Color.RED);
		table.setSelectionBackground(Color.BLACK);
		
		JScrollPane jScrollPane1 = new JScrollPane();
		jScrollPane1.setViewportView(table);
				
		getContentPane().add(jScrollPane1, BorderLayout.CENTER);
		getContentPane().add(painelSul, BorderLayout.SOUTH);
		
		pack();
		setLocationRelativeTo(null);
		setVisible(true);
	}
	
	public String getSelectedNome()
	{
		return String.valueOf( nome.getSelectedItem() );
	}

	
	public void criarPainelSul()
	{
			
		painelSul = new JPanel( new GridLayout(1, 3) );
		
		painelSul.add( listar = new JButton("listar") );
		painelSul.add( cancelar = new JButton("Cancelar") );
		painelSul.add( nome = new JComboBox( ContratosDadosTable.getAllNodes() ));
		
		listar.addActionListener(
			new AbstractAction()
			{
				public void actionPerformed(ActionEvent evt)
				{
					ContratosDadosTable file = new ContratosDadosTable("Contratos.DAT", 100);
			
					ContratoPnode node = file.getNode( getSelectedNome() );
			
					JOptionPane.showMessageDialog(null, node.toString());
				}
			}
		);
		
		cancelar.addActionListener(
			new AbstractAction()
			{
				public void actionPerformed(ActionEvent evt)
				{
					dispose();
				}
			}
		);
		
	}
	
	public static void main(String args[])
	{
		new JTableContrato();
	}
}