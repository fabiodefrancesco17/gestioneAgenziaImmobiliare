<%@page import="it.rf.gestagimm.model.Appuntamento"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>I tuoi appuntamenti</title>
<link rel="stylesheet" href="/GestioneAgenziaImmobiliare/bootstrap.min.css">
</head>
<body class="bg-dark min-vh-100">

<div class="bg-primary fixed-top py-2 px-4 d-flex justify-content-between align-items-center">
	<a href="/GestioneAgenziaImmobiliare/login/homeCliente" class="btn btn-light fw-bold">HOME</a>
	
	<form action="/GestioneAgenziaImmobiliare/login/logoutCliente" method="post" class="m-0">
		<input type="submit" class="btn btn-dark fw-bold" value="LOGOUT">
	</form>
</div>

<% List<Appuntamento> listaAppuntamenti = (List<Appuntamento>) request.getAttribute("listaAppuntamenti"); %>

<div class="container py-5 mt-5">

	<h1 class="text-light fw-bold text-center">I TUOI APPUNTAMENTI</h1>
	<br><br>
	
	<div class="card p-4 mx-auto bg-primary text-center fw-bold py-5" style="max-width: 1200px">
	
		<h3 class="text-light fw-bold">ELENCO APPUNTAMENTI</h3>
		<br><br>
		
		<div class="table-responsive">
			<table class="table table-sm table-bordered table-striped table-hover align-middle text-center">
				<thead class="table-dark">
					<tr>
						<th>ID</th>
						<th>DATA APPUNTAMENTO</th>
						<th>ORARIO</th>
						<th>NOTE</th>
						<th>STATO</th>
					</tr>
				</thead>
				
				<tbody>
					<% for(int i=0; i<listaAppuntamenti.size(); i++){ %>
						<tr>
							<td><%=listaAppuntamenti.get(i).getIdAppuntamento() %></td>
							<td><%=listaAppuntamenti.get(i).getDataAppuntamento() %></td>
							<td><%=listaAppuntamenti.get(i).getOraInizioAppuntamento() + " - " + listaAppuntamenti.get(i).getOraFineAppuntamento() %></td>
							<td><%=listaAppuntamenti.get(i).getNoteAppuntamento() %></td>
							<td><%=listaAppuntamenti.get(i).getElencoStatiAppuntamento().getNomeStatoAppuntamento() %></td>
						</tr>
					<% } %>
				</tbody>
			</table>
		</div>
	
	</div>

</div>

</body>
</html>