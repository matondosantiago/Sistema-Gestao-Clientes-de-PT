/*-------------------------------------
Tema: Gestão de Clientes de um PT
Nome: Matondo Santiago
Numero: 33092
Ficheiro: PagamentoDadosTable.java
Data: 10.02.2025
---------------------------------------*/
import javax.swing.JTextArea;
	import javax.swing.JScrollPane;
	import javax.swing.JTable;
	import javax.swing.*;
	import javax.swing.table.DefaultTableModel;
	import java.util.*;
	import javax.swing.*;
	import java.io.*;


	public class PagamentoDadosTable extends AbstractHashTableCoalashed
	{
	   public PagamentoDadosTable(String fileName, int tableSize)
	   {
		    super(fileName, tableSize);	
	   }	
	   public PagamentoDadosTable( )
	   {

	   }

	   public int calcularHashCodeReHashing(String key)
	   {
			return 0;
	   }

	   //calcula a posicao de entrada na tabela apartir da chave key
	   // devolve o hush code de uma determinada tabela
		
	   public int calcularHashCode(String key)
	   {
			return  Math.abs(key.hashCode()) % tableSize;
	   }
	   //devolve o no q esta na posicao <tablePosition> da tabela
	   public SaveWriteReadInteface getNode(int tablePosition)
	   {
		PagamentoPnode node = (PagamentoPnode)getEmptyNode();

		long pos = getFilePosition( tablePosition );

		try
		{	
			stream.seek( pos );

			node.read( stream );
		
			//se nome nao vazio
			if ( node.isEmptyNode() == false )
			{
				return node;
			}
		}		
		catch (Exception ex)
		{
			ShowMessage.displayMessage("[GetNode] Falha no posicionamento do ficheiro " + fileName,
			"ERROR", true);	
		}
	
		return null;
	 }
	 
	 //devolve o  no cuja chave e <key>
	//podemos usar este metodo para pesquisar por nome (key)
	public PagamentoPnode getNode(String key) throws NullPointerException
	{		
		//calcula a posicao de entrada na tabela apartir da chave key
		int tablePosition = calcularHashCode( key );
	
		PagamentoPnode tmp = (PagamentoPnode)getNode( tablePosition );
	
	        if (tmp != null)
	        {
	            while ( !tmp.getKey().equalsIgnoreCase(""))
	            {
	                    if ( tmp.getKey().equalsIgnoreCase( key ) )
	                            return tmp;

	                    tmp = tmp.getNext();
	            }			
	        }		
		return tmp;
	}	

	//devolve todos nos da tabela <nao vazios>
	
    public static boolean exists(String key)
	{
		PagamentoDadosTable table = new PagamentoDadosTable("Pagamentos.DAT", 100);
		
		PagamentoPnode tmp = table.getNode(key);
		
		return !tmp.isEmptyNode();
	}

	
	 
	public static Vector getAllNodes()
	{
		Vector listaNodes = new Vector();
		
		PagamentoDadosTable hashPagamento = new PagamentoDadosTable("Pagamentos.DAT", 100);
		
		PagamentoPnode tmp = new PagamentoPnode();
			
		hashPagamento.openFile();
		
		try
		{
			hashPagamento.stream.seek(8);
			
			for(int i=0; i < hashPagamento.tableSize; i++)
			{
				tmp.read( hashPagamento.stream );
				
				if( !tmp.isEmptyNode()  )
				{
					listaNodes.addElement(tmp.getKey());
					System.out.println( tmp.getModel().getNomeCliente() );
				}
				else
					System.out.println(i);
			}
		}
		catch(Exception ex)
		{
			System.out.println("corpodadostables.java");
		}
		
		return listaNodes;
	}

	//adiciona na tabela e depois no ficheiro
	public void adicionarNovoPagamento(PagamentoPnode node)
	{
		try
		{
			stream.seek(0);
			
			int nTableSize = stream.readInt();
			int nElements = stream.readInt();					
	
			
			// Trata do ouverFlow da tabela a 80%
			if ( (nElements + 1) / nTableSize >= 0.8 )
				ouverFlowFile( nTableSize, nElements );
		}
		catch (Exception ex)
		{
			ShowMessage.displayMessage("Falha ao adicionar um pagamento " + fileName, "ERROR", true);	
		}

		 //calcula a posicao na tabela
		 int posTabela = calcularHashCode( node.getKey() );
	
		 //se nao tiver nenhum elemento nesta posicao adiciona
		 if ( getNode( posTabela ) == null)
		 		 
			 adicionarNoFicheiro(node, posTabela); 
		
		 //se tiver alguem e ele quiser sobrepor 
		 else if (getNode(posTabela).getKey().equalsIgnoreCase(node.getKey()))
		 {
			if (JOptionPane.showConfirmDialog(null, "Este Registo ja existe Quer Sobrepor") == JOptionPane.YES_OPTION)
				
				sobrePorRegisto(node, posTabela);
			else
				return;			 
		 }		 
		 else
			 //se houver colisao, colocar na lista de colisoes
			 adicionarNaListaColisoes(node, posTabela);
	}


	// sobrepoem 1 registo
	public void sobrePorRegisto(PagamentoPnode node, int posTabela)
	{	
		PagamentoPnode no = (PagamentoPnode)getNode(posTabela);	
		
		node.setNext(no.getNext());
		
		node.setPrev(no.getPrev());	
		
		adicionarNoFicheiro(node, posTabela);
		
	}
	//segredo do projecto
	//adiciona na lista de colisoes
	public void adicionarNaListaColisoes(PagamentoPnode node, int lastColision)
	{		
		PagamentoPnode no = (PagamentoPnode)getNode(lastColision);
		
		 //se nao houver ninguem na lista, adicionar
		if (no.getNext() == null && lastColision != tableSize - 1)
		{			
            no.setNext(node);
			node.setPrev(no);
		
			adicionarNoFicheiro(node, tableSize - 1);				
		}
		else
		{
			PagamentoPnode tmp = no.getNext();
		
			//procura 1 espaco vazio apartir do fim
			for (int i = tableSize - 1; i >= 0; --i)
			{
				if (tmp.getNext() == null) //se houver lugar vago adicionar
				{
					tmp.setNext(node);
					node.setPrev(tmp);
					//adiciona no fim da tabela se houver espaco
					adicionarNoFicheiro(node, i);
					return;
				}
				else
					tmp = tmp.getNext();				
			}	
		}
	}		


	//calcula onde o fichiro deve se posicionar
	// para escrever o proximo registo
 	public long getFilePosition(int tablePosition)
 	{
		return (2 * 4 + tablePosition * PagamentoPnode.sizeof());
 	}


	public SaveWriteReadInteface getEmptyNode()
	{
		return new PagamentoPnode();
	}

	public static int getNextID()
	{
		PagamentoDadosTable hashPagamento = new PagamentoDadosTable("Pagamentos.DAT", 100);
		PagamentoPnode tmp = new PagamentoPnode();
		int maxID = 0;

		try {
			hashPagamento.openFile();
			hashPagamento.stream.seek(8); // Pula os metadados do arquivo

			for (int i = 0; i < hashPagamento.tableSize; i++) {
				tmp.read(hashPagamento.stream);
				
				if (!tmp.isEmptyNode()) {
					int idAtual = tmp.getModel().getID(); // Obtém o ID do clienteClienteDadosTable
					
					if (idAtual > maxID) {
						maxID = idAtual; // Atualiza o maior ID encontrado
					}
				}
			}
		} catch (Exception e) {
			System.out.println("Erro ao buscar o próximo ID: " + e.getMessage());
		}

		return maxID + 1; // Retorna o próximo ID disponível
	}
	
	public static void pesquisarPagamentoData(String dataProcurada)
	{
		PagamentoDadosTable hashPagamento = new PagamentoDadosTable("Pagamentos.DAT",100);
		PagamentoPnode tmp = (PagamentoPnode)hashPagamento.getEmptyNode();
		String output = "\n";
		
		try
		{
				hashPagamento.openFile();
				
				hashPagamento.stream.seek(8);
				
				for(int i = 0; i < hashPagamento.tableSize;++i)
				{
					tmp.read(hashPagamento.stream);
					
					if(!tmp.getKey().equals(""))
					{						
						if (tmp.getModel().getDataPagamento().equals(dataProcurada))
						{
							output += tmp.toString();
							
							output += "------------------------------\n";
						}
					}						
				}
				
				JTextArea area = new JTextArea(40, 50);
				area.setText(output);
				area.setEditable(false);
				
				JOptionPane.showMessageDialog(null, new JScrollPane(area), "Listagem de Contratos", JOptionPane.INFORMATION_MESSAGE);
				
		}
		catch(Exception e)
		{
			e.printStackTrace();
			System.out.println("excpcao no metodo Listar Clientes");
		}
		
	}
	
	//Listar os dados dos alunos numa comboBox
	public static void listarPagamentos()
	{
		PagamentoDadosTable hashPagamento = new PagamentoDadosTable("Pagamentos.DAT", 100);
		PagamentoPnode tmp = (PagamentoPnode)hashPagamento.getEmptyNode();
		String output = "\n";
		
		try
		{
				hashPagamento.openFile();
				
				hashPagamento.stream.seek(8);
				
				for(int i = 0; i < hashPagamento.tableSize;++i)
				{
					tmp.read(hashPagamento.stream);
					
					if(!tmp.getKey().equals(""))
					{						
					   	output += tmp.toString();
						
						output += "------------------------------\n";
					}						
				}
				
				JTextArea area = new JTextArea(40, 40);
				area.setText(output);
				area.setEditable(false);
				
				JOptionPane.showMessageDialog(null, new JScrollPane(area), "Listagem de Pagamentos", JOptionPane.INFORMATION_MESSAGE);
				
		}
		catch(Exception e)
		{
			e.printStackTrace();
			System.out.println("excpcao no metodo Listar Alunos");
		}
		
	}
	
	public static void mostrarArtistaEmTabela() {
    DefaultTableModel model = new DefaultTableModel() {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false; // Impede a edição das células
        }
    };

    model.addColumn("ID");
    model.addColumn("Nome");
    model.addColumn("Metodo de Pagamento");
    model.addColumn("Valor Pago");
    model.addColumn("Data de Pagamento");

    PagamentoDadosTable hashPagamento = new PagamentoDadosTable("Pagamentos.DAT", 100);
    PagamentoPnode tmp = new PagamentoPnode();

    hashPagamento.openFile();

    try {
        hashPagamento.stream.seek(8); // Posição inicial para leitura

        for (int i = 0; i < hashPagamento.tableSize; i++) {
            tmp.read(hashPagamento.stream);

            if (!tmp.isEmptyNode() && tmp.getModel() != null) {
                model.addRow(new Object[]{
                    tmp.getModel().getID(),
                    tmp.getModel().getNomeCliente(),
                    tmp.getModel().getMetodoPagamento(),
                    tmp.getModel().getValorPagamento(),
					tmp.getModel().getDataPagamento()
                });
            }
        }
    } catch (Exception ex) {
        System.out.println("Erro ao listar os artistas.");
    }

    JTable tabela = new JTable(model);
    JScrollPane painelRolagem = new JScrollPane(tabela);

    JOptionPane.showMessageDialog(null, painelRolagem, "Listagem de ARTISTAS", JOptionPane.PLAIN_MESSAGE);
}

	//888888888888888888888888888888
	public void reHashFile(int nTableSize)
	{
		//implementar o reHash
	}


	}
