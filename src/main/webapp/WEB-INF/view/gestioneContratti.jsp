<%@page import="it.rf.gestagimm.dto.ContrattoDTO"%>
<%@page import="it.rf.gestagimm.model.Cliente"%>
<%@page import="it.rf.gestagimm.dto.ContrattoOpeEstDTO"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Gestione contratti</title>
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
	List<ContrattoOpeEstDTO> listaContratti = (List<ContrattoOpeEstDTO>) request.getAttribute("listaContratti");
	List<Cliente> listaClienti = (List<Cliente>) request.getAttribute("listaClienti");
%>

<div class="container py-5 mt-5">

	<h1 class="text-light fw-bold text-center">GESTIONE CONTRATTI</h1>
	<br><br>
	
	<div class="card p-4 mx-auto bg-primary text-center fw-bold py-5" style="max-width: 1000px">
		
		<h3 class="text-light fw-bold">CERCA CONTRATTI CLIENTE</h3>
		<br>
		
		<div class="text-danger fw-bold text-center">
			${messaggio}
		</div>
		
		<br>
		
		<form action="/GestioneAgenziaImmobiliare/contratti/ricercaContratto" method="post">
			
			<div class="row g-2 align-items-center justify-content-center">
				
				<div class="col-6">
					<select name="idCliente" class="form-select">
						<option value="" selected hidden>-- SELEZIONA UN CLIENTE --</option>
						<%for(int i=0; i<listaClienti.size(); i++){ %>
							<option value="<%=listaClienti.get(i).getIdCliente() %>">
								<%=listaClienti.get(i).getNomeCliente() + " " + listaClienti.get(i).getCognomeCliente() %>
							</option>
						<% } %>
					</select>
				</div>
				
				<div class="col-3">
					<input type="submit" class="btn btn-dark w-100" value="CERCA CONTRATTO">
				</div>
			
			</div>
			
		</form>
		
	</div>
	
	<%if(listaContratti != null){ %>
	
	<br><br>
	
	<div class="card p-4 mx-auto bg-primary text-center fw-bold py-5" style="max-width: 1400px">
		
		<h3 class="text-light fw-bold">ELENCO CONTRATTI</h3>
		<br><br>
		
		<div class="table-responsive">
			<table class="table table-sm table-bordered table-striped table-hover align-middle text-center">
				<thead class="table-dark">
					<tr>
						<th>ID</th>
						<th>DATA STIPULA</th>
						<th>DATA FINE</th>
						<th>PERCENTUALE</th>
						<th>DESCRIZIONE IMMOBILE</th>
						<th>TIPO CONTRATTO</th>
						<th>OPERATORI ESTERNI</th>
					</tr>
				</thead>
				
				<tbody>
					<%for(int i=0; i<listaContratti.size(); i++){ %>
						<tr>
							<td><%=listaContratti.get(i).getIdContratto() %></td>
							<td><%=listaContratti.get(i).getDataStipula() %></td>
							<td><%=listaContratti.get(i).getDataFine() %></td>
							<td><%=listaContratti.get(i).getPercentuale() %></td>
							<td><%=listaContratti.get(i).getDescrizioneImmobile() %></td>
							<td><%=listaContratti.get(i).getNomeTipoContratto() %></td>
							<td>
								<form action="/GestioneAgenziaImmobiliare/contratti/collaborazioniContratto" method="get">
									<input type="hidden" name="idContratto" value="<%=listaContratti.get(i).getIdContratto() %>">
									<input type="submit" class="btn btn-dark btn-sm" value="OPERATORI ESTERNI">
								</form>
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