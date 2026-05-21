<%@page import="it.rf.gestagimm.model.Offerta"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Visualizza offerte</title>
<link rel="stylesheet" href="/GestioneAgenziaImmobiliare/bootstrap.min.css">
</head>
<body class="bg-dark min-vh-100">

<div class="bg-primary fixed-top py-2 px-4 d-flex justify-content-between align-items-center">
	<a href="/GestioneAgenziaImmobiliare/login/home" class="btn btn-light fw-bold">HOME</a>
	
	<form action="/GestioneAgenziaImmobiliare/login/logoutOperatore" method="post" class="m-0">
		<input type="submit" class="btn btn-dark fw-bold" value="LOGOUT">
	</form>
</div>

<% List<Offerta> listaOfferte = (List<Offerta>) request.getAttribute("listaOfferte"); %>

<div class="container py-5 mt-5">

	<h1 class="text-light fw-bold text-center">VISUALIZZA OFFERTE EFFETTUATE</h1>
	<br><br>
	
	<div class="card p-4 mx-auto bg-primary text-center fw-bold py-5" style="max-width: 1000px">
		
		<h3 class="text-light fw-bold">ELENCO OFFERTE</h3>
		<br><br>
		
		<div class="table-responsive">
			<table class="table table-sm table-bordered table-striped table-hover align-middle text-center">
				<thead class="table-dark">
					<tr>
						<th>IMPORTO</th>
						<th>DATA</th>
						<th>STATO</th>
					</tr>
				</thead>
				
				<tbody>
					<% for(int i=0; i<listaOfferte.size(); i++){ %>
						<tr>
							<td><%=listaOfferte.get(i).getImportoOfferta() %></td>
							<td><%=listaOfferte.get(i).getDataOfferta() %></td>
							<td>
								<%if(listaOfferte.get(i).getStatoOffertaOfferta().getIdStatoOfferta()==1){ %>
									ACCETTATO
								<% } %>
								<%if(listaOfferte.get(i).getStatoOffertaOfferta().getIdStatoOfferta()==2){ %>
									IN REVISIONE
								<% } %>
								<%if(listaOfferte.get(i).getStatoOffertaOfferta().getIdStatoOfferta()==3){ %>
									RIFIUTATA
								<% } %>
							</td>
						</tr>
					<% } %>
				</tbody>
			</table>
		</div>
		
	</div>
	
	<br>
	
	<div class="text-center">
		<a href="/GestioneAgenziaImmobiliare/offerte/gestioneOfferte" class="btn btn-light fw-bold">INDIETRO</a>
	</div>

</div>

</body>
</html>