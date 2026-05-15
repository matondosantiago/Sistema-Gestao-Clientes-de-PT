/*-------------------------------------
Tema: Gestão de Clientes de um PT
Nome: Matondo Santiago
Numero: 33092
Ficheiro: ClienteModelo.java
Data: 02.02.4025
---------------------------------------*/
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import SwingComponents.*;
import java.io.*;

public class ContratoModelo implements RegistGeneric
{
	int id;
	StringBufferModelo nomeCliente, tipoServico;
	DataModelo dataInicio, dataTermino;
	public ContratoModelo()
	{
		id = 0;
		nomeCliente = new StringBufferModelo("", 50);
		tipoServico = new StringBufferModelo("", 30);
		dataInicio = new DataModelo("11-11-1975");
		dataTermino = new DataModelo("11-11-1975");
	}
	public ContratoModelo(int id, String nomeCliente, String tipoServico, String dataInicio, String dataTermino)
	{
		this.id = id;
		this.nomeCliente = new StringBufferModelo(nomeCliente, 50);
		this.tipoServico = new StringBufferModelo(tipoServico, 30);
		this.dataInicio = new DataModelo(dataInicio);
		this.dataTermino = new DataModelo(dataTermino);
	}
	
	public int getID()
	{
		return id;
	}
	public String getNomeCliente()
	{
		return nomeCliente.toStringEliminatingSpaces();
	}
	public String getTipoServico()
	{
		return tipoServico.toStringEliminatingSpaces();
	}
	public String getDataInicio()
	{
		return dataInicio.toString();
	}
	public String getDataTermino()
	{
		return dataTermino.toString();
	}
	
	public void setId(int newID)
	{
		id = newID;
	}
	public void setNomeCliente(String newNome)
	{
		nomeCliente = new StringBufferModelo(newNome, 50);
	}
	public void setTipoServico(String newTipoServico)
	{
		tipoServico = new StringBufferModelo(newTipoServico, 30);
	}
	public void setDataInicio(String newDataInicio)
	{
		dataInicio = new DataModelo(newDataInicio);
	}
	public void setDataTermino(String newDataTermino)
	{
		dataTermino = new DataModelo(newDataTermino);
	}
	
	public String toString()
	{
		String str = "Dados do Contrato No Modelo\n\n";
		
		str += "ID: "+getID()+"\n";
		str += "Nome do Cliente: "+getNomeCliente()+"\n";
		str += "Tipo de Servico: "+getTipoServico() +"\n";
		str += "Data de Inicio Do Contrato: "+getDataInicio()+"\n";
		str += "Data de Termino Do Contrato: "+getDataTermino()+"\n";
		
		return str;
	}
	
	public long sizeof()
	{
		return 188;
	}
	public void write(RandomAccessFile stream)
	{
		try
		{
			stream.writeInt(id);
			nomeCliente.write(stream);
			tipoServico.write(stream);
			dataInicio.write(stream);
			dataTermino.write(stream);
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
			tipoServico.read(stream);
			dataInicio.read(stream);
			dataTermino.read(stream);
			
		}
		catch(IOException ex)
		{
			ex.printStackTrace();
		}
	}
	
	public void salvar()
	{ 
	// faz-se aligacao entre o modelo e o Pnode 
		ContratoPnode node = new ContratoPnode (this);
		node.save();
	}
}