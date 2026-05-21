<%@page import="it.rf.gestagimm.model.Immobile"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Visualizza Immobili</title>
<link rel="stylesheet" href="/GestioneAgenziaImmobiliare/bootstrap.min.css">
</head>
<body class="bg-dark min-vh-100">

<div class="bg-primary fixed-top py-2 px-4 d-flex justify-content-between align-items-center">
	<a href="/GestioneAgenziaImmobiliare/login/homeCliente" class="btn btn-light fw-bold">HOME</a>
	
	<form action="/GestioneAgenziaImmobiliare/login/logoutCliente" method="post" class="m-0">
		<input type="submit" class="btn btn-dark fw-bold" value="LOGOUT">
	</form>
</div>

<% List<Immobile> listaImmobili = (List<Immobile>) request.getAttribute("listaImmobili"); %>

<div class="container py-5 mt-5">

	<h1 class="text-light fw-bold text-center">IMMOBILI DISPONIBILI</h1>
	<br><br>
	
	<div class="card p-4 mx-auto bg-primary text-center fw-bold py-5" style="max-width: 1400px">
	
		<h3 class="text-light fw-bold">ELENCO IMMOBILI</h3>
		<br><br>
		
		<div class="table-responsive">
			<table class="table table-sm table-bordered table-striped table-hover align-middle text-center">
				<thead class="table-dark">
					<tr>
						<th>DESCRIZIONE</th>
						<th>VANI</th>
						<th>BAGNI</th>
						<th>DESTINAZIONE D'USO</th>
						<th>MQ</th>
						<th>AZIONE</th>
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
							<td>
								<form action="/GestioneAgenziaImmobiliare/immobili/dettaglioImmobile" method="post">
									<input type="hidden" name="idImmobile" value="<%=listaImmobili.get(i).getIdImmobile() %>">
									<input type="submit" class="btn btn-dark btn-sm" value="VEDI DETTAGLI">
								</form>
							</td>
						</tr>
					<% } %>
				</tbody>
			</table>
		</div>
	
	</div>

</div>

</body>
</html>