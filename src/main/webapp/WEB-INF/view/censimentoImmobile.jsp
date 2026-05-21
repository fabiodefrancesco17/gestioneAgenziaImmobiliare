<%@page import="it.rf.gestagimm.model.Immobile"%>
<%@page import="it.rf.gestagimm.model.DestinazioneUso"%>
<%@page import="it.rf.gestagimm.model.Pertinenza"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Censimento Immobile</title>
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
	List<DestinazioneUso> listaDestinazioni = (List<DestinazioneUso>) request.getAttribute("listaDestinazioni");
	List<Immobile> listaImmobili = (List<Immobile>) request.getAttribute("listaImmobili");
%>

<div class="container py-5 mt-5">

	<h1 class="text-light fw-bold text-center">CENSIMENTO IMMOBILE</h1>
	<br><br>

	<div class="card p-4 mx-auto bg-primary text-center fw-bold py-5" style="max-width: 1400px">
		
		<h3 class="text-light fw-bold">INSERISCI IMMOBILE</h3>
		<br>
		
		<div class="text-danger fw-bold text-center">
			${messaggio}
		</div>
		
		<br>
		
		<form action="/GestioneAgenziaImmobiliare/immobili/inserisciImmobile" method="post">
		
			<div class="row g-2 align-items-center">
			
				<div class="col">
					<input type="text" class="form-control" name="descrizioneImmobile" placeholder="Descrizione">
				</div>
				
				<div class="col">
					<input type="number" class="form-control" name="foglioImmobile" placeholder="Foglio">
				</div>
				
				<div class="col">
					<input type="number" class="form-control" name="particellaImmobile" placeholder="Particella">
				</div>
				
				<div class="col">
					<input type="number" class="form-control" name="subalternoImmobile" placeholder="Subalterno">
				</div>
			
			</div>
			
			<br>
			
			<div class="row g-2 align-items-center">
			
				<div class="col">
					<input type="number" class="form-control" name="nBagniImmobile" placeholder="Numero bagni">
				</div>
				
				<div class="col">
					<input type="number" class="form-control" name="nVaniImmobile" placeholder="Numero vani">
				</div>
				
				<div class="col">
					<input type="number" class="form-control" name="mqImmobile" placeholder="Metri quadri">
				</div>
				
				<div class="col">
					<input type="text" class="form-control" name="pianoImmobile" placeholder="Piano">
				</div>
				
				<div class="col">
					<input type="number" class="form-control" name="valoreImmobile" placeholder="Valore">
				</div>
			
			</div>
			
			<br>
			
			<div class="row g-2 align-items-center">
			
				<div class="col">
					<input type="text" class="form-control" name="via" placeholder="Via">
				</div>
				
				<div class="col">
					<input type="text" class="form-control" name="regione" placeholder="Regione">
				</div>
				
				<div class="col">
					<input type="number" class="form-control" name="civico" placeholder="Civico">
				</div>
				
				<div class="col">
					<input type="number" class="form-control" name="cap" placeholder="Cap">
				</div>
				
				<div class="col">
					<input type="text" class="form-control" name="comune" placeholder="Comune">
				</div>
				
				<div class="col">
					<input type="text" class="form-control" name="provincia" placeholder="Provincia">
				</div>
			
			</div>
			
			<br>
			
			<div class="row g-2 align-items-center">
			
				<div class="col">
					<select name="idDestinazione" class="form-select">
						<option value="" selected hidden>-- INSERISCI LA DESTINAZIONE D'USO --</option>
						<% for(int i=0; i<listaDestinazioni.size(); i++){ %>
							<option value="<%=listaDestinazioni.get(i).getIdDestinazioneUso() %>">
								<%=listaDestinazioni.get(i).getNomeDestinazioneUso() %>
							</option>
						<% } %>
					</select>
				</div>
				
				<div class="col">
					<input type="submit" class="btn btn-dark w-100" value="INSERISCI IMMOBILE">
				</div>
			
			</div>
			
		</form>
		
	</div>
	
	<br><br>
	
	<div class="card p-4 mx-auto bg-primary text-center fw-bold py-5" style="max-width: 1400px">
	
		<h3 class="text-light fw-bold">ELENCO IMMOBILI</h3>
		<br><br>
		
		<% if(!listaImmobili.isEmpty()){ %>
		
		<div class="table-responsive">
			<table class="table table-sm table-bordered table-striped table-hover align-middle text-center">
				<thead class="table-dark">
					<tr>
						<th>DESCRIZIONE</th>
						<th>VANI</th>
						<th>BAGNI</th>
						<th>DESTINAZIONE D'USO</th>
						<th>MQ</th>
						<th>INDIRIZZO</th>
						<th>PREZZO</th>
						<th>PERTINENZE</th>
						<th>CONTRATTO</th>
					</tr>
				</thead>
				
				<tbody>
					<% for(int i=0; i<listaImmobili.size(); i++){ %>
						<tr>
							<td><%=listaImmobili.get(i).getDescrizioneImmobile() %></td>
							<td><%=listaImmobili.get(i).getnVaniImmobile() %></td>
							<td><%=listaImmobili.get(i).getnBagniImmobile() %></td>
							<td><%=listaImmobili.get(i).getDestinazioneUsoImmobile().getNomeDestinazioneUso() %></td>
							<td><%=listaImmobili.get(i).getMqImmobile() %></td>
							<td><%=listaImmobili.get(i).getIndirizzoImmobile().getVia() + "," + listaImmobili.get(i).getIndirizzoImmobile().getnCivico() + " - " + listaImmobili.get(i).getIndirizzoImmobile().getNomeComune() %></td>
							<td><%=listaImmobili.get(i).getValImmobile() %></td>
							<td>
								<form action="/GestioneAgenziaImmobiliare/immobili/gestionePertinenze" method="get">
									<input type="hidden" name="idImmobile" value="<%=listaImmobili.get(i).getIdImmobile() %>">
									<input type="submit" class="btn btn-dark btn-sm" value="AGGIUNGI PERTINENZE">
								</form>
							</td>
							<td>
								<form action="/GestioneAgenziaImmobiliare/immobili/dettagliContratto" method="get">
									<input type="hidden" name="idImmobile" value="<%=listaImmobili.get(i).getIdImmobile() %>">
									<input type="submit" class="btn btn-dark btn-sm" value="FISSA APPUNTAMENTO">
								</form>
							</td>
						</tr>
					<% } %>
				</tbody>
			</table>
		</div>
		
		<% } %>
	
	</div>

</div>

</body>
</html>