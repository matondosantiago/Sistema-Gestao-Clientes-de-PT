/*-------------------------------------
Tema: Gestão de Clientes de um PT
Nome: Matondo Santiago
Numero: 33092
Ficheiro: ContratoPnode.java
Data: 02.02.2025
---------------------------------------*/
  import java.io.IOException;
  import java.io.RandomAccessFile;
  
  public class ContratoPnode extends ContratosDadosTable implements SaveWriteReadInteface
  {
    private ContratoPnode next, prev;
    private ContratoModelo model;
    
	public ContratoPnode(ContratoModelo model)
    {
		super("Contratos.DAT", 100);
		this.model = model;
		next = prev = null;
    } 
    public ContratoPnode()
    { 
		model = new ContratoModelo();	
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
    public ContratoModelo getModel()
    {
		return model;
    }
    public void setPrev(ContratoPnode prev)
    {
		this.prev = prev;
    }

    public void setNext(ContratoPnode next)
    {
		this.next = next;
    }

    public ContratoPnode getNext()
    {
		return next;
    }
    public ContratoPnode getPrev()
    {
		return prev;
    }
	
    public void save()
    {
		adicionarNovoContrato(this);
    }
   
    public static long sizeof()
    {		
		ContratoPnode node = new ContratoPnode();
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