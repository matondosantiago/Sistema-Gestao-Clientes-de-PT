/*-------------------------------------
Tema: Gestão de Clientes de um PT
Nome: Matondo Santiago
Numero: 33092
Ficheiro: ClientePnode.java
Data: 02.02.2025
---------------------------------------*/
  import java.io.IOException;
  import java.io.RandomAccessFile;
  
  public class ClientePnode extends ClienteDadosTable implements SaveWriteReadInteface
  {
    private ClientePnode next, prev;
    private ClienteModelo model;
    
	public ClientePnode(ClienteModelo model)
    {
		super("Clientes.DAT", 100);
		this.model = model;
		next = prev = null;
    } 
    public ClientePnode()
    { 
		model = new ClienteModelo();	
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
    public ClienteModelo getModel()
    {
		return model;
    }
    public void setPrev(ClientePnode prev)
    {
		this.prev = prev;
    }

    public void setNext(ClientePnode next)
    {
		this.next = next;
    }

    public ClientePnode getNext()
    {
		return next;
    }
    public ClientePnode getPrev()
    {
		return prev;
    }
	
    public void save()
    {
		adicionarNovoCliente(this);
    }
   
    public static long sizeof()
    {		
		ClientePnode node = new ClientePnode();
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