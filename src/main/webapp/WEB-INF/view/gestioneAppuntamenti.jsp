<%@page import="it.rf.gestagimm.model.StatoAppuntamento"%>
<%@page import="it.rf.gestagimm.model.TipoContratto"%>
<%@page import="it.rf.gestagimm.model.Cliente"%>
<%@page import="it.rf.gestagimm.model.Appuntamento"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Gestione Appuntamenti</title>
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
	List<Cliente> listaClienti = (List<Cliente>) request.getAttribute("listaClienti");
	List<Appuntamento> listaAppuntamenti = (List<Appuntamento>) request.getAttribute("listaAppuntamenti");
	List<StatoAppuntamento> listaStati = (List<StatoAppuntamento>) request.getAttribute("listaStati");
	List<TipoContratto> listaTipiContratto = (List<TipoContratto>) request.getAttribute("listaTipiContratto");
%>

<div class="container py-5 mt-5">

	<h1 class="text-light fw-bold text-center">GESTIONE APPUNTAMENTI</h1>
	<br><br>
	
	<div class="card p-4 mx-auto bg-primary text-center fw-bold py-5" style="max-width: 1200px">
		
		<h3 class="text-light fw-bold">CREA CONSULENZA GENERICA</h3>
		<br>
		
		<div class="text-danger fw-bold text-center">
			${messaggio}
			${errore}
		</div>
		
		<br>
		
		<form action="/GestioneAgenziaImmobiliare/appuntamenti/creaConsulenzaGenerica" method="post">
			
			<div class="row g-2 align-items-center">
			
				<div class="col">
					<input type="date" class="form-control" name="dataAppuntamento">
				</div>
				
				<div class="col">
					<select name="idCliente" class="form-select">
						<option value="" selected hidden>-- SELEZIONA CLIENTE --</option>
						<% for(int i=0; i<listaClienti.size(); i++){ %>
							<option value="<%=listaClienti.get(i).getIdCliente()%>">
								<%=listaClienti.get(i).getNomeCliente() + " " + listaClienti.get(i).getCognomeCliente()%>
							</option>
						<% } %>
					</select>
				</div>
				
				<div class="col">
					<input type="submit" class="btn btn-dark w-100" value="CREA CONSULENZA">
				</div>
			
			</div>
			
		</form>
		
	</div>
	
	<br><br>
	
	<div class="card p-4 mx-auto bg-primary text-center fw-bold py-5" style="max-width: 1200px">
		
		<h3 class="text-light fw-bold">CERCA APPUNTAMENTI PER DATA</h3>
		<br>
		
		<form action="/GestioneAgenziaImmobiliare/appuntamenti/cercaAppuntamento" method="post">
			
			<div class="row g-2 align-items-center justify-content-center">
			
				<div class="col-4">
					<input type="date" class="form-control" name="dataAppuntamento">
				</div>
				
				<div class="col-3">
					<input type="submit" class="btn btn-dark w-100" value="CERCA">
				</div>
			
			</div>
			
		</form>
		
	</div>
	
	<% if(listaAppuntamenti != null){ %>
	
	<br><br>
	
	<div class="card p-4 mx-auto bg-primary text-center fw-bold py-5" style="max-width: 1400px">
		
		<h3 class="text-light fw-bold">ELENCO APPUNTAMENTI</h3>
		<br><br>
		
		<div class="table-responsive">
			<table class="table table-sm table-bordered table-striped table-hover align-middle text-center">
				<thead class="table-dark">
					<tr>
						<th>ID</th>
						<th>DATA</th>
						<th>ORA INIZIO</th>
						<th>ORA FINE</th>
						<th>STATO</th>
						<th>NOTE</th>
						<th>AZIONE</th>
						<th>DETTAGLI</th>
					</tr>
				</thead>
				
				<tbody>
					<% for(int i=0; i<listaAppuntamenti.size(); i++){ %>
						<tr>
							<td><%=listaAppuntamenti.get(i).getIdAppuntamento()%></td>
							<td><%=listaAppuntamenti.get(i).getDataAppuntamento()%></td>
							<td><%=listaAppuntamenti.get(i).getOraInizioAppuntamento()%></td>
							<td><%=listaAppuntamenti.get(i).getOraFineAppuntamento()%></td>
							<td><%=listaAppuntamenti.get(i).getElencoStatiAppuntamento().getNomeStatoAppuntamento()%></td>
							<td><%=listaAppuntamenti.get(i).getNoteAppuntamento()%></td>
							<td>
								<% if(listaAppuntamenti.get(i).getElencoStatiAppuntamento().getIdStatoAppuntamento() != 1 
									&& listaAppuntamenti.get(i).getElencoStatiAppuntamento().getIdStatoAppuntamento() != 3){ %>
									
									<form action="/GestioneAgenziaImmobiliare/appuntamenti/accettaAppuntamento" method="post">
										<input type="hidden" name="idAppuntamento" value="<%=listaAppuntamenti.get(i).getIdAppuntamento()%>">
										
										<select name="idStatoAppuntamento" class="form-select form-select-sm mb-2">
											<option value="" selected hidden>-- SCEGLI STATO --</option>
											<% for(int j=0; j<listaStati.size(); j++){ %>
												<% if(listaStati.get(j).getIdStatoAppuntamento() == 1 || listaStati.get(j).getIdStatoAppuntamento() == 3){ %>
													<option value="<%=listaStati.get(j).getIdStatoAppuntamento()%>">
														<%=listaStati.get(j).getNomeStatoAppuntamento()%>
													</option>
												<% } %>
											<% } %>
										</select>
										
										<input type="submit" class="btn btn-dark btn-sm" value="CONFERMA">
									</form>
									
								<% }else{ %>
									-
								<% } %>
							</td>
							<td>
								<form action="/GestioneAgenziaImmobiliare/appuntamenti/visualizzaAppuntamento" method="get">
									<input type="hidden" name="idAppuntamento" value="<%=listaAppuntamenti.get(i).getIdAppuntamento()%>">
									<input type="submit" class="btn btn-dark btn-sm" value="VISUALIZZA">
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