/*-------------------------------------
Tema: Gestão de Clientes de um PT
Nome: Matondo Santiago
Numero: 33092
Ficheiro: MenuPrincipal.java
Data: 18.01.2025
---------------------------------------*/

import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import SwingComponents.*;
import Calendario.*;
import javax.swing.UIManager.*;

public class MenuPrincipal extends JFrame implements ActionListener
{
	private JMenuBar menuBar;
	 
	private JMenu ficheiroMenu, operacoesMenu, listagensMenu, tabelasMenu, ajudaMenu, clienteMenu, contratoMenu, pagamentoMenu;
	private JMenuItem novoClienteItem, editarClienteItem, eliminarClienteItem, sair;
	private JMenuItem novoContratoItem, editarContratoItem, eliminarContratoItem;
	private JMenuItem novoPagamentoItem, editarPagamentoItem, eliminarPagamentoItem;
	private JMenuItem listarClientes, listarContratos, listarServicos, listarPagamentos, pesquisarNacionalidade, pesquisarClientesPorNome,
		pesquisarServico, pesquisarContratoPorNome, PesquisarPagamentoPorNome, pesquisarPagamentoData;
	private JMenuItem funcionariosItem, nacionalidadeItem, tipoDocumentoItem, tipoServicoItem, provincia, municipio, comuna;
	private JMenuItem ajudaAplicacaoItem, ajudaAutorItem;
	
	public MenuPrincipal()
	{
		super("Menu Principal");
		
		
		JPanel painelNorte = new JPanel();
		JLabel lbImagem = new JLabel(new ImageIcon("image/ab (2).jpeg"));
		painelNorte.add(lbImagem);
		
		getContentPane().add(painelNorte, BorderLayout.NORTH);
		
		definirTema();
		instanciarObjectos();
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		setJMenuBar( menuBar );
		
		setSize(750, 650);
		setVisible(true);
		setLocationRelativeTo(null);
	}
	
	public void instanciarObjectos()
	{
		menuBar = new JMenuBar();
		
		ficheiroMenu = new JMenu("Ficheiro");
		ficheiroMenu.setMnemonic('F');
		clienteMenu = new JMenu("Clientes");
		ficheiroMenu.setMnemonic('C');
		
		operacoesMenu = new JMenu("Operacoes");
		operacoesMenu.setMnemonic('O');
		contratoMenu = new JMenu("Contratos");
		pagamentoMenu = new JMenu("Pagamentos");
		
		tabelasMenu = new JMenu("Tabelas");
		tabelasMenu.setMnemonic('T');
		listagensMenu = new JMenu("Listagens || Pesquisas");
		listagensMenu.setMnemonic('L');
		ajudaMenu = new JMenu("Ajuda");
		ajudaMenu.setMnemonic('A');
		
		//adicionar os menus na barra de Menu
		menuBar.add(ficheiroMenu);
		menuBar.add(operacoesMenu);
		menuBar.add(tabelasMenu);
		menuBar.add(listagensMenu);
		menuBar.add(ajudaMenu);
		ficheiroMenu.add(clienteMenu);
		operacoesMenu.add(contratoMenu);
		operacoesMenu.addSeparator();
		operacoesMenu.add(pagamentoMenu);
		
		//itens do Menu Ficheiro	
		clienteMenu.add( novoClienteItem = new JMenuItem("Novo Cliente") );
		clienteMenu.add( editarClienteItem = new JMenuItem("Editar Cliente") );
		clienteMenu.add( eliminarClienteItem = new JMenuItem("Eliminar Cliente") );
		ficheiroMenu.addSeparator();
		ficheiroMenu.add( sair = new JMenuItem("Sair") );
		
		//itens do Menu operacoes
		contratoMenu.add( novoContratoItem = new JMenuItem("Novo Contrato"));
		contratoMenu.add( editarContratoItem = new JMenuItem("Editar Contrato"));
		contratoMenu.add( eliminarClienteItem = new JMenuItem("Eliminar Contrato"));
		pagamentoMenu.add( novoPagamentoItem = new JMenuItem("Novo Pagamento"));
		pagamentoMenu.add( editarPagamentoItem = new JMenuItem("Editar Pagamento"));
		pagamentoMenu.add( eliminarPagamentoItem = new JMenuItem("Eliminar Pagamento"));
		
		//itens do Menu Tabelas
		tabelasMenu.add( funcionariosItem = new JMenuItem("Funcionarios") );
		tabelasMenu.addSeparator();
		tabelasMenu.add( provincia = new JMenuItem("Provincias") );
		tabelasMenu.addSeparator();
		tabelasMenu.add(municipio = new JMenuItem("Municipios") );
		tabelasMenu.addSeparator();
		tabelasMenu.add(comuna = new JMenuItem("Comunas") );
		tabelasMenu.addSeparator();
		tabelasMenu.add( nacionalidadeItem = new JMenuItem("Nacionalidades") );
		tabelasMenu.addSeparator();
		tabelasMenu.add( tipoServicoItem = new JMenuItem("Tipo de Servico") );
		tabelasMenu.addSeparator();
		tabelasMenu.add( tipoDocumentoItem = new JMenuItem("Tipo de Documentos") );
		
		//itens do menu listagens
		listagensMenu.add(listarClientes = new JMenuItem("Listar Clientes"));
		listagensMenu.addSeparator();
		listagensMenu.add(listarContratos = new JMenuItem("Listar Contratos"));
		listagensMenu.addSeparator();
		listagensMenu.add(listarPagamentos = new JMenuItem("Listar Pagamentos"));
		listagensMenu.addSeparator();
		listagensMenu.add(pesquisarNacionalidade = new JMenuItem("Pesquisar Clientes Por Nacionalidade"));
		listagensMenu.add(pesquisarClientesPorNome = new JMenuItem("Pesquisar Clientes Por Nome"));
		listagensMenu.addSeparator();
		listagensMenu.add( pesquisarServico = new JMenuItem ("Pesquisar Contratos Por Tipo de Servico"));
		listagensMenu.add(pesquisarContratoPorNome = new JMenuItem ("Pesquisar Contratos Por Nome"));
		listagensMenu.addSeparator();
		listagensMenu.add(PesquisarPagamentoPorNome = new JMenuItem("Pesquisar Pagamentos Por Nome"));
		listagensMenu.add(pesquisarPagamentoData = new JMenuItem("Pesquisar Pagamento Por Data"));
		
		//itens do Menu Ajuda		
		ajudaMenu.add( ajudaAplicacaoItem = new JMenuItem("Sobre o Software") );
		ajudaMenu.addSeparator();
		ajudaMenu.add( ajudaAutorItem = new JMenuItem("Sobre o Autor") );
		
		//registar o manipulador de eventos aos items
		novoClienteItem.addActionListener(this);
		sair.addActionListener(this); 
		
		novoContratoItem.addActionListener(this); 
		
		novoPagamentoItem.addActionListener(this);
		
		funcionariosItem.addActionListener(this);	
		nacionalidadeItem.addActionListener(this);	
		tipoServicoItem.addActionListener(this);	
		tipoDocumentoItem.addActionListener(this);
		provincia.addActionListener(this);
		municipio.addActionListener(this);
		comuna.addActionListener(this);
		
		listarClientes.addActionListener(this);
		listarContratos.addActionListener(this);
		listarPagamentos.addActionListener(this);
		pesquisarNacionalidade.addActionListener(this);
		pesquisarClientesPorNome.addActionListener(this);
		pesquisarServico.addActionListener(this);
		pesquisarContratoPorNome.addActionListener(this);
		PesquisarPagamentoPorNome.addActionListener(this);
		pesquisarPagamentoData.addActionListener(this);
		
		ajudaAutorItem.addActionListener(this);	
		ajudaAplicacaoItem.addActionListener(this);
	}
	
	public void actionPerformed(ActionEvent evt)
	{
		if (evt.getSource() == novoClienteItem)
			new ClienteVisao();
		else if (evt.getSource() == novoContratoItem)
			new ContratoVisao();
		else if (evt.getSource() == novoPagamentoItem)
			new PagamentoVisao();
		
		else if (evt.getSource() == listarClientes)
			ClienteDadosTable.listarClientes();
		else if (evt.getSource() == listarContratos)
			ContratosDadosTable.listarContratos();
		else if (evt.getSource() == listarPagamentos)
			PagamentoDadosTable.mostrarArtistaEmTabela();
		
		else if (evt.getSource() == pesquisarNacionalidade)
			new PesquisarClientes();
		else if (evt.getSource() == pesquisarClientesPorNome)
			new PesquisarClientePorNome();
		else if (evt.getSource() == pesquisarServico)
			new PesquisarContratos();
		else if (evt.getSource() == pesquisarContratoPorNome)
			new PesquisarContratoPorNome();
		else if (evt.getSource() == PesquisarPagamentoPorNome)
			new PesquisarPagamentoPorNome();
		else if (evt.getSource() == pesquisarPagamentoData)
			new PesquisarPagamentoData();
		
		else if (evt.getSource() == provincia)
			Tabela2.editarNovosItems("Provincia.tab", "Adicionar Provincia");
		else if (evt.getSource() == municipio)
			Tabela3_2.editarNovosItems("Provincia.tab", "Municipio.tab", "Provincia", "Municipio", "Adicionar Municipio");
		else if (evt.getSource() == comuna)
			Tabela3_3.editarNovosItems("Provincia.tab", "Municipio.tab", "Comuna.tab", "Provincia", "Municipio", "Comuna", "Adicionar Comuna");
		else if (evt.getSource() == funcionariosItem)
			Tabela2.editarNovosItems("Funcionarios.tab", "Adicionar Funcionarios");
		else if (evt.getSource() == nacionalidadeItem)
			Tabela2.editarNovosItems("Nacionalidade.tab", "Adicionar Nacionalidade");
		else if (evt.getSource() == tipoServicoItem)
			Tabela2.editarNovosItems("TipoServico.tab", "Adicionar Servico");
		else if (evt.getSource() == tipoDocumentoItem) 
			Tabela2.editarNovosItems("TipoDocumentos.tab", "Adicionar Documentos");
		else if (evt.getSource() == sair)
				dispose();
		if (evt.getSource() == ajudaAplicacaoItem){
			JOptionPane.showMessageDialog(null, "Este sistema foi concebido para facilitar a gestao de um PT Privado e"+ 
			" tem como objetivo cadastrar Clientes,\n"+
			"\tfazer contratos, selecionar servicos,"+ 
			" e fazer o pagamento dos respectivos servicos em um PT privado", "Sobre o Projecto", JOptionPane.INFORMATION_MESSAGE);
			}
			
		if (evt.getSource() == ajudaAutorItem){
			JOptionPane.showMessageDialog(null, "\tNome: Matondo Santiago\n\tN. 1000033092\n\tTurma: A\n\tEstudante do II Ano do Curso de "+ 
			"Engenheria Informatica da Universidade Catolica de Angola", "Sobre o Autor", JOptionPane.INFORMATION_MESSAGE);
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