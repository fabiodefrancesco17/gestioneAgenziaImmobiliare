<%@page import="it.rf.gestagimm.model.Fattura"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Gestione Fatture</title>
<link rel="stylesheet" href="/GestioneAgenziaImmobiliare/bootstrap.min.css">
</head>
<body class="bg-dark min-vh-100">

<div class="bg-primary fixed-top py-2 px-4 d-flex justify-content-between align-items-center">
	<a href="/GestioneAgenziaImmobiliare/login/home" class="btn btn-light fw-bold">HOME</a>
	
	<form action="/GestioneAgenziaImmobiliare/login/logoutOperatore" method="post" class="m-0">
		<input type="submit" class="btn btn-dark fw-bold" value="LOGOUT">
	</form>
</div>

<% List<Fattura> listaFatture = (List<Fattura>) request.getAttribute("listaFatture"); %>

<div class="container py-5 mt-5">

	<h1 class="text-light fw-bold text-center">GESTIONE FATTURE</h1>
	<br><br>
	
	<div class="card p-4 mx-auto bg-primary text-center fw-bold py-5" style="max-width: 1200px">
		
		<h3 class="text-light fw-bold">ELENCO FATTURE</h3>
		<br><br>
		
		<div class="table-responsive">
			<table class="table table-sm table-bordered table-striped table-hover align-middle text-center">
				<thead class="table-dark">
					<tr>
						<th>ID</th>
						<th>CLIENTE</th>
						<th>IMPORTO</th>
						<th>SALDATO</th>
						<th>DATA SALDO</th>
					</tr>
				</thead>
				
				<tbody>
					<%for(int i=0;i<listaFatture.size(); i++){ %>
						<tr>
							<td><%=listaFatture.get(i).getIdFattura() %></td>
							<td>
								<%=listaFatture.get(i).getContrattoFattura().getElencoContraeContratto().get(0).getClienteContrae().getNomeCliente() + " " + listaFatture.get(i).getContrattoFattura().getElencoContraeContratto().get(0).getClienteContrae().getCognomeCliente() %>
							</td>
							<td><%=listaFatture.get(i).getImportoFattura() %></td>
							<td>
								<%if(listaFatture.get(i).getSaldatoFattura()){ %> 
									SALDATO
								<% }else{ %>
									<form action="/GestioneAgenziaImmobiliare/fatture/saldaFattura" method="post">
										<input type="hidden" name="idFattura" value="<%=listaFatture.get(i).getIdFattura() %>">
										<input type="submit" class="btn btn-dark btn-sm" value="SALDA">
									</form>
								<% } %>
							</td>
							<td>
								<%if(listaFatture.get(i).getSaldatoFattura()){ %>
									<%=listaFatture.get(i).getDataSaldoFattura() %>
								<% }else{ %>
									-
								<% } %>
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