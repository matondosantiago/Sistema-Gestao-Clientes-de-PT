/*-------------------------------------
Tema: Gestão de Veterinária
Nome: Matondo Santiago
Numero: 33092
Ficheiro: PagamentoVisao.java
Data: 20.01.2025
---------------------------------------*/

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import SwingComponents.*;
import Calendario.*;
import javax.swing.UIManager.*;

public class PagamentoVisao extends JFrame
{
	PainelCentro centro;
	PainelSul sul;
	public PagamentoVisao()
	{
		super("Cadastro de Pagamento");
		
		definirTema();
		
		JPanel painelNorte = new JPanel();
		JLabel lbImagem = new JLabel(new ImageIcon("image/pagamento1.jpeg"));
		painelNorte.add(lbImagem);
		
		getContentPane().add(painelNorte, BorderLayout.NORTH);
		
		getContentPane().add(centro = new PainelCentro(), BorderLayout.CENTER);
		getContentPane().add(sul = new PainelSul(), BorderLayout.SOUTH);
		
		setVisible(true);
		setSize(750, 650);
		setLocationRelativeTo(null);
	}
	
	public class PainelCentro extends JPanel
	{
		private JTextField idJTF, valorPagamento;
		private JComboBox metodoPagamento, nomeCliente;
		private JTextFieldData dataPagamento;
		private String pagamento[] = {"Cartao Multicaixa", "Cash"}; 
		public PainelCentro()
		{
			JPanel painelData = new JPanel( new GridLayout(1, 1) );
			setLayout(new GridLayout(3, 2));
			
			add(new JLabel("ID"));
			add( idJTF = new JTextField() );
			idJTF.setText("" + PagamentoDadosTable.getNextID());
			idJTF.setEditable(false);
			
			add(new JLabel("Nome Cliente"));
			add(nomeCliente = new JComboBox( ContratosDadosTable.getAllNodes() ));
			
			add(new JLabel("Metodo de Pagamento"));
			add(metodoPagamento = new JComboBox(pagamento));
			
			add(new JLabel("Valor a Pagar"));
			add(valorPagamento = new JTextField());
			
			add(new JLabel("Data de Pagamento "));
			dataPagamento = new JTextFieldData("Data?");
			painelData.add( dataPagamento.getDTestField() );
			painelData.add( dataPagamento.getDButton() );
			add(painelData);
		}
		
		public int getID()
		{
			return Integer.parseInt(idJTF.getText());
		}
		public String getNomeCliente()
		{
			return String.valueOf( nomeCliente.getSelectedItem() );
		}
		public String getMetodoPagamento()
		{
			return String.valueOf( metodoPagamento.getSelectedItem() );
		}
		public String getValorPagamento()
		{
			return valorPagamento.getText();
		}
		public String getDataPagamento()
		{
			return dataPagamento.getDTestField().getText();
		}
		
		public void salvar()
		{
			PagamentoModelo modelo = new PagamentoModelo (getID(), getNomeCliente(), getMetodoPagamento(), getValorPagamento(), getDataPagamento());
			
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
			if(evt.getSource() == salvarJB){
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