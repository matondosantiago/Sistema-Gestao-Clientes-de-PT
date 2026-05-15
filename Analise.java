/*-------------------------------------
Tema: Gestão de Clientes de um PT
Nome: Matondo Santiago
Numero: 33092
Ficheiro: Análise.java
Data: 17.01.2025
---------------------------------------*/

/*
1. Objetivo
Este projeto tem como objetivo implementar um sistema de gestao capaz de cadastrar clientes, fazer contratos, selecionar servicos, e fazer o pagamento dos respectivos servicos em PT privado.

2. GUI - [Interfaces Graficas]
- ApresentacaoVisao
- LoginVisao
- MenuPrincipal
- ClienteVisao
- ContratosVisao
- PagamentosVisao
	
3. Entidades Fortes e Seus Atributos (Modelo)
- ClienteModelo
	int id
	String nomeCliente;
	String Provincia, Municipio, Comuna;
	String tipoDocumentos;
	String numeroDocumento;
	String genero;
	String nacionalidade;
	int contactoCliente;

- ContratoModelo
	int id;
	String nomeCliente;
	String tipoServico;
	String dataInicio;
	String dataTermino;
		
- PagamentoModelo
	int id;
	String dataPagamento;
	String valorPagamento;
	String metodoPagamento;

5. Tabelas de Apoio (Auxiliares) = Entidades Fracas
	Funcionarios.tab
	TipoDocumentos.tab
	TipoServico.tab
	Nacionalidade.tab
	Provincia.tab
	Municipio.tab
	Comuna.tab
	
5. Ficheiros de Dados
	Clientes.DAT
	Contratos.DAT
	Pagamentos.DAT
	
6. Implementacao
- Implementacao: Java Swing
- IDE: Notepad++
*/