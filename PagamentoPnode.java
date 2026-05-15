/*-------------------------------------
Tema: Gestão de Clientes de um PT
Nome: Matondo Santiago
Numero: 33092
Ficheiro: PagamentoPnode.java
Data: 10.02.2025
---------------------------------------*/
  import java.io.IOException;
  import java.io.RandomAccessFile;
  
  public class PagamentoPnode extends PagamentoDadosTable implements SaveWriteReadInteface
  {
    private PagamentoPnode next, prev;
    private PagamentoModelo model;
    
	public PagamentoPnode(PagamentoModelo model)
    {
		super("Pagamentos.DAT", 100);
		this.model = model;
		next = prev = null;
    } 
    public PagamentoPnode()
    { 
		model = new PagamentoModelo();	
    }
    
    public String getKey()
    {
		return model.getNomeCliente();
    }
    
    public boolean isEmptyNode()
    {
		return ( getKey().equalsIgnoreCase("") == true );
    } 

    public void write(RandomAccessFile stream) throws IOException
    {	
		model.write(stream);
    }
    
    public void read(RandomAccessFile stream) throws IOException
    {	
		model.read(stream);
    }	
    public PagamentoModelo getModel()
    {
		return model;
    }
    public void setPrev(PagamentoPnode prev)
    {
		this.prev = prev;
    }

    public void setNext(PagamentoPnode next)
    {
		this.next = next;
    }

    public PagamentoPnode getNext()
    {
		return next;
    }
    public PagamentoPnode getPrev()
    {
		return prev;
    }
	
    public void save()
    {
		adicionarNovoPagamento(this);
    }
   
    public static long sizeof()
    {		
		PagamentoPnode node = new PagamentoPnode();
		try
        { 
            return  node.model.sizeof();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        return 0;
     }
     public String toString()
     {
		return model.toString();
     }
  }