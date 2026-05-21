<%@page import="it.rf.gestagimm.dto.ContieneDTO"%>
<%@page import="java.util.List"%>
<%@page import="it.rf.gestagimm.model.Immobile"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Dettagli immobile</title>
<link rel="stylesheet" href="/GestioneAgenziaImmobiliare/bootstrap.min.css">
</head>
<body class="bg-dark min-vh-100">

<div class="bg-primary fixed-top py-2 px-4 d-flex justify-content-between align-items-center">
	<a href="/GestioneAgenziaImmobiliare/login/homeCliente" class="btn btn-light fw-bold">HOME</a>
	
	<form action="/GestioneAgenziaImmobiliare/login/logoutCliente" method="post" class="m-0">
		<input type="submit" class="btn btn-dark fw-bold" value="LOGOUT">
	</form>
</div>

<% 	
	Immobile immobile = (Immobile) request.getAttribute("immobile");
	List<ContieneDTO> listaContiene = (List<ContieneDTO>) request.getAttribute("listaContiene");
%>

<div class="container py-5 mt-5">

	<h1 class="text-light fw-bold text-center">DETTAGLI IMMOBILE</h1>
	<br><br>
	
	<div class="card p-4 mx-auto bg-primary text-center fw-bold py-5" style="max-width: 1000px">
	
		<h3 class="text-light fw-bold">INFORMAZIONI IMMOBILE</h3>
		<br>
		
		<div class="table-responsive">
			<table class="table table-sm table-bordered table-striped align-middle text-center">
				<tbody>
					<tr>
						<th class="table-dark">DESCRIZIONE</th>
						<td><%=immobile.getDescrizioneImmobile() %></td>
					</tr>
					<tr>
						<th class="table-dark">DIMENSIONE</th>
						<td><%=immobile.getMqImmobile() %> MQ</td>
					</tr>
					<tr>
						<th class="table-dark">NUMERO VANI</th>
						<td><%=immobile.getnVaniImmobile() %></td>
					</tr>
					<tr>
						<th class="table-dark">NUMERO BAGNI</th>
						<td><%=immobile.getnBagniImmobile() %></td>
					</tr>
					<tr>
						<th class="table-dark">DESTINAZIONE D'USO</th>
						<td><%=immobile.getDestinazioneUsoImmobile().getNomeDestinazioneUso() %></td>
					</tr>
					<tr>
						<th class="table-dark">INDIRIZZO</th>
						<td><%=immobile.getIndirizzoImmobile().getVia() + ", " + immobile.getIndirizzoImmobile().getnCivico() + " - " + immobile.getIndirizzoImmobile().getNomeComune() %></td>
					</tr>
				</tbody>
			</table>
		</div>
	
	</div>
	
	<% if(!listaContiene.isEmpty()){ %>
	
	<br><br>
	
	<div class="card p-4 mx-auto bg-primary text-center fw-bold py-5" style="max-width: 1000px">
	
		<h3 class="text-light fw-bold">PERTINENZE IMMOBILE</h3>
		<br><br>
		
		<div class="table-responsive">
			<table class="table table-sm table-bordered table-striped table-hover align-middle text-center">
				<thead class="table-dark">
					<tr>
						<th>DESCRIZIONE</th>
						<th>MQ</th>
						<th>ESTERNO</th>
						<th>LEGITTIMO</th>
					</tr>
				</thead>
				
				<tbody>
					<% for(int i=0; i<listaContiene.size(); i++){ %>
						<tr>
							<td><%=listaContiene.get(i).getDescrizione() %></td>
							<td><%=listaContiene.get(i).getMq() %></td>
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
		<a href="/GestioneAgenziaImmobiliare/immobili/visualizzaImmobili" class="btn btn-light fw-bold">INDIETRO</a>
	</div>

</div>

</body>
</html>