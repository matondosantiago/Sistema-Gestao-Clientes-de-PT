/*-------------------------------------
Tema: Gestão de Clientes de um PT
Nome: Matondo Santiago
Numero: 33092
Ficheiro: ClienteModelo.java
Data: 02.02.2025
---------------------------------------*/
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import SwingComponents.*;
import java.io.*;

public class ClienteModelo implements RegistGeneric
{
	private int id, contactoCliente;
	private StringBufferModelo nomeCliente, provincia, municipio, comuna, tipoDocumentos, numeroDocumento, genero, nacionalidade;
	
	public ClienteModelo()
	{
		id = 0;
		nomeCliente = new StringBufferModelo("", 50);
		provincia = new StringBufferModelo("", 20);
		municipio = new StringBufferModelo("", 20);
		comuna = new StringBufferModelo("", 20);
		tipoDocumentos = new StringBufferModelo("", 20);
		numeroDocumento = new StringBufferModelo("", 20);
		genero = new StringBufferModelo("", 20);
		nacionalidade = new StringBufferModelo("", 20);
		contactoCliente = 0;
	}
	
	public ClienteModelo(int id, String nomeCliente, String provincia, String municipio, String comuna, String tipoDocumentos, 
		String numeroDocumento, String genero, String nacionalidade, int contactoCliente)
	{
		this.id = id;
		this.nomeCliente = new StringBufferModelo(nomeCliente, 50);
		this.provincia  = new StringBufferModelo(provincia, 20);
		this.municipio = new StringBufferModelo(municipio, 20);
		this.comuna = new StringBufferModelo(comuna, 20);
		this.tipoDocumentos = new StringBufferModelo(tipoDocumentos, 20);
		this.numeroDocumento = new StringBufferModelo(numeroDocumento, 20);
		this.genero = new StringBufferModelo(genero, 20);
		this.nacionalidade = new StringBufferModelo(nacionalidade, 20);
		this.contactoCliente = contactoCliente;
	}
	
	public int getID()
	{
		return id;
	}
	public String getNomeCliente()
	{
		return nomeCliente.toStringEliminatingSpaces();
	}
	public String getProvincia()
	{
		return provincia.toStringEliminatingSpaces();
	}
	public String getMunicipio()
	{
		return municipio.toStringEliminatingSpaces();
	}
	public String getComuna()
	{
		return comuna.toStringEliminatingSpaces();
	}
	public String getTipoDocumentos()
	{
		return tipoDocumentos.toStringEliminatingSpaces();
	}
	public String getNumeroDocumento()
	{
		return numeroDocumento.toStringEliminatingSpaces();
	}
	public String getGenero()
	{
		return genero.toStringEliminatingSpaces();
	}
	public String getNacionalidade()
	{
		return nacionalidade.toStringEliminatingSpaces();
	}
	public int getContacto()
	{
		return contactoCliente;
	}
	
	public void setId(int newID)
	{
		id = newID;
	}
	public void setNomeCliente(String newNome)
	{
		nomeCliente = new StringBufferModelo(newNome, 50);
	}
	public void setProvincia(String newProvincia)
	{
		provincia = new StringBufferModelo(newProvincia, 20);
	}
	public void setMunicipio(String newMunicipio)
	{
		municipio = new StringBufferModelo(newMunicipio, 20);
	}
	public void setComuna(String newComuna)
	{
		comuna = new StringBufferModelo(newComuna, 20);
	}
	public void setTipoDocumento(String newTipoDocumento)
	{
		tipoDocumentos = new StringBufferModelo(newTipoDocumento, 20);
	}
	public void setNumeroDocumento(String newNDocumento)
	{
		numeroDocumento = new StringBufferModelo(newNDocumento, 20);
	}
	public void setGenero(String newGenero)
	{
		genero = new StringBufferModelo(newGenero, 20);
	}
	public void setNacionalidade(String newNacionalidade)
	{
		nacionalidade = new StringBufferModelo(newNacionalidade, 20);
	}
	public void setContacto(int newContacto)
	{
		contactoCliente = newContacto;
	}
	
	public String toString()
	{
		String str = "Dados do Cliente no Modelo\n\n";
		
		str += "ID: "+getID()+"\n";
		str += "Nome: "+getNomeCliente()+"\n";
		str += "Provincia: "+getProvincia()+"\n";
		str += "Municipio: "+getMunicipio()+"\n";
		str += "Comuna: "+getComuna()+ "\n";
		str += "Tipo de Documento: "+getTipoDocumentos()+"\n";
		str += "Numero do Documento: "+getNumeroDocumento()+"\n";
		str += "Genero: "+getGenero()+"\n";
		str += "Nacionalidade: "+getNacionalidade()+"\n";
		str += "Contacto: "+getContacto()+"\n";
		
		return str;
	}
	
	public long sizeof()
	{
		return 388;
	}
	
	public void write(RandomAccessFile stream)
	{
		try
		{
			stream.writeInt(id);
			nomeCliente.write(stream);
			provincia.write(stream);
			municipio.write(stream);
			comuna.write(stream);
			tipoDocumentos.write(stream);
			numeroDocumento.write(stream);
			genero.write(stream);
			nacionalidade.write(stream);
			stream.writeInt(contactoCliente);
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
			provincia.read(stream);
			municipio.read(stream);
			comuna.read(stream);
			tipoDocumentos.read(stream);
			numeroDocumento.read(stream);
			genero.read(stream);
			nacionalidade.read(stream);
			contactoCliente = stream.readInt();
			
		}
		catch(IOException ex)
		{
			ex.printStackTrace();
		}
	}
	
	public void salvar()
	{ 
	// faz-se aligacao entre o modelo e o Pnode 
		ClientePnode node = new ClientePnode (this);
		node.save();
	}
}