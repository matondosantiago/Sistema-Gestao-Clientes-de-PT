/*-------------------------------------
Tema: Gestão de Clientes de um PT
Nome: Matondo Santiago
Numero: 33092
Ficheiro: ClienteModelo.java
Data: 10.02.4025
---------------------------------------*/
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import SwingComponents.*;
import java.io.*;

public class PagamentoModelo implements RegistGeneric
{
	int id;
	DataModelo dataPagamento;
	StringBufferModelo nomeCliente, valorPagamento, metodoPagamento;
	public PagamentoModelo()
	{
		id = 0;
		nomeCliente = new StringBufferModelo("", 50);
		metodoPagamento = new StringBufferModelo("", 20);
		valorPagamento = new StringBufferModelo("", 10);
		dataPagamento = new DataModelo("11-11-1975");
	}
	
	public PagamentoModelo(int id, String nomeCliente, String metodoPagamento, String valorPagamento, String dataPagamento)
	{
		this.id = id;
		this.nomeCliente = new StringBufferModelo(nomeCliente, 50);
		this.metodoPagamento = new StringBufferModelo(metodoPagamento, 20);
		this.valorPagamento = new StringBufferModelo(valorPagamento, 10);
		this.dataPagamento = new DataModelo(dataPagamento);
	}
	
	public int getID()
	{
		return id;
	}
	public String getNomeCliente()
	{
		return nomeCliente.toStringEliminatingSpaces();
	}
	public String getMetodoPagamento()
	{
		return metodoPagamento.toStringEliminatingSpaces();
	}
	public String getValorPagamento()
	{
		return valorPagamento.toStringEliminatingSpaces();
	}
	public String getDataPagamento()
	{
		return dataPagamento.toString();
	}
	
	public void setID(int newID)
	{
		id = newID;
	}
	public void setNomeCliente(String newNome)
	{
		nomeCliente = new StringBufferModelo(newNome, 50);
	}
	public void setMetodoPagamento(String newPagamento)
	{
		metodoPagamento = new StringBufferModelo(newPagamento, 20);
	}
	public void setValorPagamento(String newValor)
	{
		valorPagamento = new StringBufferModelo(newValor, 10);
	}
	public void setDataPagemento(String newDataPagamento)
	{
		dataPagamento = new DataModelo(newDataPagamento);
	}
	
	public String toString()
	{
		String str = "Dados Do Pagamento No Modelo\n\n";
		
		str += "ID: "+getID()+"\n";
		str += "Nome do Cliente: "+getNomeCliente() +"\n";
		str += "Metodo de Pagamento: "+getMetodoPagamento() +"\n";
		str += "Valor Pago: "+getValorPagamento() +"\n";
		str += "Data de Pagamento: "+getDataPagamento()+"\n";
		
		return str;
	}
	
	public long sizeof()
	{
		return 176;
	}
	
	public void write(RandomAccessFile stream)
	{
		try
		{
			stream.writeInt(id);
			nomeCliente.write(stream);
			metodoPagamento.write(stream);
			valorPagamento.write(stream);
			dataPagamento.write(stream);
		}
		catch(IOException ex)
		{
			ex.printStackTrace();
		}
	}
	public void read(RandomAccessFile stream)
	{
		try
		{
			id = stream.readInt();
			nomeCliente.read(stream);
			metodoPagamento.read(stream);
			valorPagamento.read(stream);
			dataPagamento.read(stream);
			
		}
		catch(IOException ex)
		{
			ex.printStackTrace();
		}
	}
	
	public void salvar()
	{ 
	// faz-se aligacao entre o modelo e o Pnode 
		PagamentoPnode node = new PagamentoPnode(this);
		node.save();
	}
}