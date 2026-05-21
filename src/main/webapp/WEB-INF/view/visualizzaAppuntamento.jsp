<%@page import="it.rf.gestagimm.model.Cliente"%>
<%@page import="it.rf.gestagimm.model.TipoContratto"%>
<%@page import="it.rf.gestagimm.dto.ContieneDTO"%>
<%@page import="java.util.List"%>
<%@page import="it.rf.gestagimm.model.Immobile"%>
<%@page import="it.rf.gestagimm.model.Appuntamento"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Visualizza Appuntamento</title>
<link rel="stylesheet" href="/GestioneAgenziaImmobiliare/bootstrap.min.css">
</head>
<body class="bg-dark min-vh-100">

<div class="bg-primary fixed-top py-2 px-4 d-flex justify-content-between align-items-center">
	<a href="/GestioneAgenziaImmobiliare/login/home" class="btn btn-light fw-bold">HOME</a>
	
	<form action="/GestioneAgenziaImmobiliare/login/logoutOperatore" method="post" class="m-0">
		<input type="submit" class="btn btn-dark fw-bold" value="LOGOUT">
	</form>
</div>

<%
	Appuntamento appuntamento = (Appuntamento) request.getAttribute("appuntamento");
	Immobile immobile = (Immobile) request.getAttribute("immobile");
	Cliente cliente = (Cliente) request.getAttribute("cliente");
	List<ContieneDTO> listaContiene = (List<ContieneDTO>) request.getAttribute("listaContiene");
	List<TipoContratto> listaTipiContratto = (List<TipoContratto>) request.getAttribute("listaTipiContratto");
%>

<div class="container py-5 mt-5">

	<h1 class="text-light fw-bold text-center">DETTAGLI APPUNTAMENTO</h1>
	<br><br>
	
	<div class="card p-4 mx-auto bg-primary text-center fw-bold py-5" style="max-width: 1000px">
		
		<h3 class="text-light fw-bold">APPUNTAMENTO</h3>
		<br>
		
		<table class="table table-sm table-bordered table-striped align-middle text-center">
	<tbody>
		<tr>
			<th class="table-dark">ID</th>
			<td><%=appuntamento.getIdAppuntamento()%></td>
		</tr>
		<tr>
			<th class="table-dark">DATA</th>
			<td><%=appuntamento.getDataAppuntamento()%></td>
		</tr>
		<tr>
			<th class="table-dark">ORA INIZIO</th>
			<td><%=appuntamento.getOraInizioAppuntamento()%></td>
		</tr>
		<tr>
			<th class="table-dark">ORA FINE</th>
			<td><%=appuntamento.getOraFineAppuntamento()%></td>
		</tr>
		<tr>
			<th class="table-dark">STATO</th>
			<td><%=appuntamento.getElencoStatiAppuntamento().getNomeStatoAppuntamento()%></td>
		</tr>
		<tr>
			<th class="table-dark">SEDE</th>
			<td>
				<% if(immobile != null && immobile.getIdImmobile() == 1){ %>
					APPUNTAMENTO IN SEDE
				<% }else{ %>
					APPUNTAMENTO PRESSO IMMOBILE
				<% } %>
			</td>
		</tr>
		<tr>
			<th class="table-dark">NOTE</th>
			<td><%=appuntamento.getNoteAppuntamento()%></td>
		</tr>
	</tbody>
	</table>
		
	</div>
	
	<br><br>
	
	<div class="card p-4 mx-auto bg-primary text-center fw-bold py-5" style="max-width: 1000px">
		
		<h3 class="text-light fw-bold">CLIENTE</h3>
		<br>
		
		<table class="table table-sm table-bordered table-striped align-middle text-center">
			<tbody>
				<tr>
					<th class="table-dark">NOME</th>
					<td><%=cliente.getNomeCliente()%></td>
				</tr>
				<tr>
					<th class="table-dark">COGNOME</th>
					<td><%=cliente.getCognomeCliente()%></td>
				</tr>
				<tr>
					<th class="table-dark">CF</th>
					<td><%=cliente.getCfCliente()%></td>
				</tr>
			</tbody>
		</table>
		
	</div>
	
	<% if(immobile != null && immobile.getIdImmobile() != 1){ %>
	
	<br><br>
	
	<div class="card p-4 mx-auto bg-primary text-center fw-bold py-5" style="max-width: 1000px">
		
		<h3 class="text-light fw-bold">IMMOBILE</h3>
		<br>
		
		<table class="table table-sm table-bordered table-striped align-middle text-center">
			<tbody>
				<tr>
					<th class="table-dark">DESCRIZIONE</th>
					<td><%=immobile.getDescrizioneImmobile()%></td>
				</tr>
				<tr>
					<th class="table-dark">MQ</th>
					<td><%=immobile.getMqImmobile()%></td>
				</tr>
				<tr>
					<th class="table-dark">VANI</th>
					<td><%=immobile.getnVaniImmobile()%></td>
				</tr>
				<tr>
					<th class="table-dark">BAGNI</th>
					<td><%=immobile.getnBagniImmobile()%></td>
				</tr>
				<tr>
					<th class="table-dark">VALORE</th>
					<td><%=immobile.getValImmobile()%></td>
				</tr>
				<tr>
					<th class="table-dark">INDIRIZZO</th>
					<td>
						<%=immobile.getIndirizzoImmobile().getVia() + ", " 
							+ immobile.getIndirizzoImmobile().getnCivico() + " - " 
							+ immobile.getIndirizzoImmobile().getNomeComune()%>
					</td>
				</tr>
			</tbody>
		</table>
		
	</div>
	
	<% } %>
	
	<% if(immobile != null && immobile.getIdImmobile() != 1 && listaContiene != null && !listaContiene.isEmpty()){ %>
	
	<br><br>
	
	<div class="card p-4 mx-auto bg-primary text-center fw-bold py-5" style="max-width: 1000px">
		
		<h3 class="text-light fw-bold">PERTINENZE</h3>
		<br><br>
		
		<div class="table-responsive">
			<table class="table table-sm table-bordered table-striped table-hover align-middle text-center">
				<thead class="table-dark">
					<tr>
						<th>NOME</th>
						<th>DESCRIZIONE</th>
						<th>MQ</th>
						<th>ESTERNO</th>
						<th>LEGITTIMO</th>
					</tr>
				</thead>
				
				<tbody>
					<% for(int i=0; i<listaContiene.size(); i++){ %>
						<tr>
							<td><%=listaContiene.get(i).getNome()%></td>
							<td><%=listaContiene.get(i).getDescrizione()%></td>
							<td><%=listaContiene.get(i).getMq()%></td>
							<td>
								<% if(listaContiene.get(i).getEsterno()){ %>
									ESTERNO
								<% }else{ %>
									INTERNO
								<% } %>
							</td>
							<td>
								<% if(listaContiene.get(i).getLegittimo()){ %>
									LEGITTIMO
								<% }else{ %>
									ILLEGITTIMO
								<% } %>
							</td>
						</tr>
					<% } %>
				</tbody>
			</table>
		</div>
		
	</div>
	
	<% } %>
	
	<br>
	
	<div class="text-center">
		<a href="/GestioneAgenziaImmobiliare/appuntamenti/gestioneAppuntamenti" class="btn btn-light fw-bold">INDIETRO</a>
	</div>

</div>

</body>
</html>