<%@page import="it.rf.gestagimm.dto.ImmobileConContrattoDTO"%>
<%@page import="it.rf.gestagimm.model.Immobile"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Vendita immobile</title>
<link rel="stylesheet" href="/GestioneAgenziaImmobiliare/bootstrap.min.css">
</head>
<body class="bg-dark min-vh-100">

<div class="bg-primary fixed-top py-2 px-4 d-flex justify-content-between align-items-center">
	<a href="/GestioneAgenziaImmobiliare/login/home" class="btn btn-light fw-bold">HOME</a>
	
	<form action="/GestioneAgenziaImmobiliare/login/logoutOperatore" method="post" class="m-0">
		<input type="submit" class="btn btn-dark fw-bold" value="LOGOUT">
	</form>
</div>

<% List<ImmobileConContrattoDTO> listaImmobili = (List<ImmobileConContrattoDTO>) request.getAttribute("listaImmobili"); %>

<div class="container py-5 mt-5">

	<h1 class="text-light fw-bold text-center">VENDITA IMMOBILI</h1>
	<br><br>
	
	<div class="card p-4 mx-auto bg-primary text-center fw-bold py-5" style="max-width: 1400px">
	
		<h3 class="text-light fw-bold">ELENCO IMMOBILI IN VENDITA</h3>
		<br><br>
		
		<div class="table-responsive">
			<table class="table table-sm table-bordered table-striped table-hover align-middle text-center">
				<thead class="table-dark">
					<tr>
						<th>DESCRIZIONE</th>
						<th>VANI</th>
						<th>BAGNI</th>
						<th>MQ</th>
						<th>VALORE</th>
						<th>INDIRIZZO</th>
						<th>TIPO DI CONTRATTO</th>
						<th>AZIONE</th>
					</tr>
				</thead>
				
				<tbody>
					<% for(int i=0; i<listaImmobili.size(); i++){ %>
						<tr>
							<td><%=listaImmobili.get(i).getDescrizione() %></td>
							<td><%=listaImmobili.get(i).getVani() %></td>
							<td><%=listaImmobili.get(i).getBagni() %></td>
							<td><%=listaImmobili.get(i).getMq() %></td>
							<td><%=listaImmobili.get(i).getValore() %></td>
							<td><%=listaImmobili.get(i).getVia() + "," + listaImmobili.get(i).getCivico()%></td>
							<td><%=listaImmobili.get(i).getNomeTipo() %></td>
							<td>
								<form action="/GestioneAgenziaImmobiliare/immobili/dettagliContrattoAcquirente" method="get">
									<input type="hidden" name="idImmobile" value="<%=listaImmobili.get(i).getIdImmobile() %>">
									<input type="hidden" name="idTipoContratto" value="<%=listaImmobili.get(i).getIdTipo()%>">
									<input type="submit" class="btn btn-dark btn-sm" value="PRENOTA APPUNTAMENTO">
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