/*-------------------------------------
Tema: Gestão de Clientes de um PT
Nome: Matondo Santiago
Numero: 33092
Ficheiro: ClienteVisao.java
Data: 18.01.2025
---------------------------------------*/
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import SwingComponents.*;
import Calendario.*;
import javax.swing.UIManager.*;
public class ClienteVisao extends JFrame
{
	PainelCentro centro;
	PainelSul sul;
	public ClienteVisao()
	{
		super("Cadastro de Novo Cliente");
		
		definirTema();
		
		JPanel painelNorte = new JPanel();
		JLabel lbImagem = new JLabel(new ImageIcon("image/contrato2.jpeg"));
		painelNorte.add(lbImagem);
		
		getContentPane().add(painelNorte, BorderLayout.NORTH);
		
		getContentPane().add(centro = new PainelCentro(), BorderLayout.CENTER);
		getContentPane().add(sul = new PainelSul(), BorderLayout.SOUTH);
		
		setVisible(true);
		setSize(600, 650);
		setLocationRelativeTo(null);
	}
	
	public class PainelCentro extends JPanel
	{
		private JTextField idJTF, nomeJTF, numeroDocumentoJTF, contactoClienteJTF;
		private JComboBox tipoDocumentoJCB, generoJCB, nacionalidadeJCB;
		private JComboBoxPersonal provinciaJCB, municipioJCB, comunaJCB;
		private JComboBoxTabela3_Tabela3 localizacaoJCB;
		//triplo private JComboBoxTabela3_Tabela3 ultimo = Neto
		private String gen[] = {"Masculino", "Femenino"};
		public PainelCentro()
		{
			
			setLayout(new GridLayout(5, 4));
			
			localizacaoJCB = new JComboBoxTabela3_Tabela3("Provincia.tab", "Municipio.tab", "Comuna.tab");
			add(new JLabel("ID"));
			add( idJTF = new JTextField() );
			idJTF.setText("" + ClienteDadosTable.getNextID());
			idJTF.setEditable(false);
			
			add(new JLabel("Nome Cliente"));
			add(nomeJTF = new JTextField());
			
			add(new JLabel("Nacionalidade"));
			add(nacionalidadeJCB = UInterfaceBox.createJComboBoxsTabela2("Nacionalidade.tab"));
			add(new JLabel("Genero"));
			add(generoJCB = new JComboBox(gen));
			
			add(new JLabel("Provincia"));
			add(provinciaJCB = localizacaoJCB.getComboBoxFather());
			add(new JLabel("Municipio"));
			add(municipioJCB = localizacaoJCB.getComboBoxSun());
			
			add(new JLabel("Comuna"));
			add(comunaJCB = localizacaoJCB.getComboBoxNeto());
			
			add(new JLabel("Tipo de Documento"));
			add(tipoDocumentoJCB = UInterfaceBox.createJComboBoxsTabela2("TipoDocumentos.tab") );
			add(new JLabel("Numero de Documento"));
			add(numeroDocumentoJTF = new JTextField());
			
			add(new JLabel("Contacto do Cliente"));
			add(contactoClienteJTF = new JTextField());
		}
		
		public int getID()
		{
			return Integer.parseInt(idJTF.getText());
		}
		public String getNomeCliente()
		{
			return nomeJTF.getText();
		}
		public String getProvincia()
		{
			return String.valueOf( provinciaJCB.getSelectedItem() );
		}
		public String getMunicipio()
		{
			return String.valueOf( municipioJCB.getSelectedItem() );
		}
		public String getComuna()
		{
			return String.valueOf( comunaJCB.getSelectedItem() );
		}
		public String getTipoDocumentos()
		{
			return String.valueOf( tipoDocumentoJCB.getSelectedItem() );
		}
		public String getNumeroDocumento()
		{
			return numeroDocumentoJTF.getText();
		}
		public String getGenero()
		{
			return String.valueOf( generoJCB.getSelectedItem() );
		}
		public String getNacionalidade()
		{
			return String.valueOf( nacionalidadeJCB.getSelectedItem() );
		}
		public int getContacto()
		{
			return Integer.parseInt(contactoClienteJTF.getText());
		}
		
		//ligacao entre a visao e o modelo
		public void salvar()
		{
			ClienteModelo modelo = new ClienteModelo(getID(), getNomeCliente(), getProvincia(), getMunicipio(), getComuna(), getTipoDocumentos(),
				getNumeroDocumento(), getGenero(), getNacionalidade(), getContacto());
				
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