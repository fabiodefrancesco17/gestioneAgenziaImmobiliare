<%@page import="it.rf.gestagimm.model.Cliente"%>
<%@page import="it.rf.gestagimm.dto.ImmobileConOfferteDTO"%>
<%@page import="it.rf.gestagimm.dto.ContrattoDTO"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Gestione offerte</title>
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
	List<ContrattoDTO> listaContratti = (List<ContrattoDTO>) request.getAttribute("listaContratti"); 
	List<ImmobileConOfferteDTO> listaImmobili = (List<ImmobileConOfferteDTO>) request.getAttribute("listaImmobili");
	List<Cliente> listaClienti = (List<Cliente>) request.getAttribute("listaClienti");
%>

<div class="container py-5 mt-5">

	<h1 class="text-light fw-bold text-center">GESTIONE OFFERTE</h1>
	<br><br>
	
	<div class="card p-4 mx-auto bg-primary text-center fw-bold py-5" style="max-width: 1000px">
		
		<h3 class="text-light fw-bold">CERCA CONTRATTI CLIENTE</h3>
		<br>
		
		<div class="text-danger fw-bold text-center">
			${messaggio}
		</div>
		
		<br>
		
		<form action="/GestioneAgenziaImmobiliare/offerte/ricercaContrattiCliente" method="post">
			
			<div class="row g-2 align-items-center justify-content-center">
				
				<div class="col-6">
					<select name="idCliente" class="form-select">
						<option value="" selected hidden>SELEZIONA UN CLIENTE DA CERCARE</option>
						<%for(int i=0; i<listaClienti.size(); i++){ %>
							<option value="<%=listaClienti.get(i).getIdCliente() %>">
								<%=listaClienti.get(i).getNomeCliente() + " " + listaClienti.get(i).getCognomeCliente() %>
							</option>
						<% } %>
					</select>
				</div>
				
				<div class="col-3">
					<input type="submit" class="btn btn-dark w-100" value="RICERCA">
				</div>
			
			</div>
			
		</form>
	
	</div>

	<%if(listaContratti != null && !listaContratti.isEmpty()){ %>
	
	<br><br>
	
	<div class="card p-4 mx-auto bg-primary text-center fw-bold py-5" style="max-width: 1400px">
		
		<h3 class="text-light fw-bold">CONTRATTI</h3>
		<br><br>
		
		<div class="table-responsive">
			<table class="table table-sm table-bordered table-striped table-hover align-middle text-center">
				<thead class="table-dark">
					<tr>
						<th>DATA STIPULA</th>
						<th>DATA FINE</th>
						<th>PERCENTUALE</th>
						<th>IMPORTO</th>
						<th>VALORE IMMOBILE</th>
						<th>INDIRIZZO</th>
						<th>OFFERTA</th>
						<th>VISUALIZZA</th>
					</tr>
				</thead>
				
				<tbody>
					<% for(int i=0; i<listaContratti.size(); i++){ %>
						<tr>
							<td><%=listaContratti.get(i).getDataStipula() %></td>
							<td><%=listaContratti.get(i).getDataFine() %></td>
							<td><%=listaContratti.get(i).getPercentuale() %></td>
							<td><%=listaContratti.get(i).getImporto() %></td>
							<td><%=listaContratti.get(i).getValoreImmobile() %></td>
							<td><%=listaContratti.get(i).getVia() + "," + listaContratti.get(i).getCivico() + " - " + listaContratti.get(i).getComune() %></td>
							<td>
								<%if(listaContratti.get(i).getIdFormat()!=2 && listaContratti.get(i).getNumeroOfferteSospese()<1){ %>
									<form action="/GestioneAgenziaImmobiliare/offerte/faiOfferta" method="get">
										<input type="hidden" value="<%=listaContratti.get(i).getIdImmobile() %>" name="idImmobile">
										<input type="hidden" value="<%=listaContratti.get(i).getIdContratto() %>" name="idContratto">
										<input type="submit" class="btn btn-dark btn-sm" value="OFFERTA">
									</form>
								<% }else{ %>
									OFFERTA IN SOSPESO
								<% } %>
							</td>
							<td>
								<%if(listaContratti.get(i).getNumeroOfferte()>0){ %>
									<form action="/GestioneAgenziaImmobiliare/offerte/visualizzaOffertaContratto" method="get">
										<input type="hidden" value="<%=listaContratti.get(i).getIdContratto() %>" name="idContratto">
										<input type="submit" class="btn btn-dark btn-sm" value="VISUALIZZA OFFERTE">	
									</form>
								<% }else{ %>
									NESSUNA OFFERTA
								<% } %>
							</td>
						</tr>
					<% } %>
				</tbody>
			</table>
		</div>
		
	</div>
	
	<% } %>
	
	<%if(listaImmobili != null && !listaImmobili.isEmpty()){ %>
	
	<br><br>
	
	<div class="card p-4 mx-auto bg-primary text-center fw-bold py-5" style="max-width: 1400px">
		
		<h3 class="text-light fw-bold">IMMOBILI</h3>
		<br><br>
		
		<div class="table-responsive">
			<table class="table table-sm table-bordered table-striped table-hover align-middle text-center">
				<thead class="table-dark">
					<tr>
						<th>DESCRIZIONE</th>
						<th>MQ</th>
						<th>VANI</th>
						<th>BAGNI</th>
						<th>VALORE</th>
						<th>INDIRIZZO</th>
						<th>VISUALIZZA</th>
					</tr>
				</thead>
				
				<tbody>
					<%for(int i=0;i<listaImmobili.size(); i++){ %>
						<tr>
							<td><%=listaImmobili.get(i).getDescrizione() %></td>
							<td><%=listaImmobili.get(i).getMq() %></td>
							<td><%=listaImmobili.get(i).getVani() %></td>
							<td><%=listaImmobili.get(i).getBagni() %></td>
							<td><%=listaImmobili.get(i).getValore() %></td>
							<td><%=listaImmobili.get(i).getVia() + "," + listaImmobili.get(i).getCivico() + " - " + listaImmobili.get(i).getComune() %></td>
							<td>
								<% if(listaImmobili.get(i).getNumeroOfferte()>0){ %> 
									<form action="/GestioneAgenziaImmobiliare/offerte/visualizzaOfferteImmobile" method="get">
										<input type="hidden" name="idImmobile" value="<%=listaImmobili.get(i).getIdImmobile() %>">
										<input type="submit" class="btn btn-dark btn-sm" value="VISUALIZZA OFFERTE">
									</form>
								<% }else{ %>
									NESSUNA OFFERTA
								<% } %>
							</td>
						</tr>
					<% } %>
				</tbody>
			</table>
		</div>
		
	</div>
	
	<% } %>

</div>

</body>
</html>