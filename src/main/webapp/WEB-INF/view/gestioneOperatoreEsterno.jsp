<%@page import="it.rf.gestagimm.model.OperatoreEsterno"%>
<%@page import="it.rf.gestagimm.model.Cliente"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Gestione operatori esterni</title>
<link rel="stylesheet" href="/GestioneAgenziaImmobiliare/bootstrap.min.css">
</head>
<body class="bg-dark min-vh-100">

<div class="bg-primary fixed-top py-2 px-4 d-flex justify-content-between align-items-center">
	<a href="/GestioneAgenziaImmobiliare/login/home" class="btn btn-light fw-bold">HOME</a>
	
	<form action="/GestioneAgenziaImmobiliare/login/logoutOperatore" method="post" class="m-0">
		<input type="submit" class="btn btn-dark fw-bold" value="LOGOUT">
	</form>
</div>

<% List<OperatoreEsterno> listaOperatori = (List<OperatoreEsterno>) request.getAttribute("listaOperatori"); %>

<div class="container py-5 mt-5">

	<h1 class="fw-bold text-light text-center">GESTIONE OPERATORI ESTERNI</h1>
	<br><br>
	
	<div class="card bg-primary p-4 mx-auto text-center fw-bold py-5" style="max-width: 1400px">	
		
		<h3 class="text-light fw-bold">INSERISCI UN OPERATORE ESTERNO</h3>
		<br>
		
		<div class="text-danger fw-bold">
			${messaggio}
		</div>
		
		<br>
		
		<form action="/GestioneAgenziaImmobiliare/OperatoreEsterno/inserisciOperatoreEsterno" method="post">
		
			<div class="row g-2 align-items-center">
		
				<div class="col">	
					<input type="text" class="form-control" name="nomeOpe" placeholder="Nome operatore">
				</div>
				
				<div class="col">
					<input type="text" class="form-control" name="cognomeOpe" placeholder="Cognome operatore">
				</div>
				
				<div class="col">
					<input type="text" class="form-control" name="cfOpe" placeholder="Cf operatore">
				</div>
				
				<div class="col">
					<input type="number" class="form-control" name="cellulareOpe" placeholder="Numero di telefono operatore">
				</div>
				
				<div class="col">
					<input type="submit" class="btn btn-dark w-100" value="INSERISCI OPERATORE ESTERNO">
				</div>
			
			</div>
		
		</form>
	
	</div>
	
	<br><br>
	
	<div class="card bg-primary p-4 mx-auto text-center fw-bold py-5" style="max-width: 1400px">
	
		<h3 class="text-light fw-bold">ELENCO OPERATORI ESTERNI</h3>
		<br><br>
		
		<div class="table-responsive">
			
			<table class="table table-sm table-bordered table-striped table-hover align-middle text-center">
				<thead class="table-dark">
					<tr>
						<th>ID</th>
						<th>NOME</th>
						<th>COGNOME</th>
						<th>CF</th>
						<th>TELEFONO</th>
						<th>AZIONE</th>
					</tr>
				</thead>
				
				<tbody>
					<% for(int i=0;i<listaOperatori.size(); i++){ %>
						<form action="/GestioneAgenziaImmobiliare/OperatoreEsterno/modificaOperatoreEsterno" method="post">
							<tr>
								<td>
									<input type="text" class="form-control form-control-sm" value="<%=listaOperatori.get(i).getIdOperatoreEsterno() %>" name="idMod" readonly>
								</td>
								<td>
									<input type="text" class="form-control form-control-sm" value="<%=listaOperatori.get(i).getNomeOperatoreEsterno() %>" name="nomeMod">
								</td>
								<td>
									<input type="text" class="form-control form-control-sm" value="<%=listaOperatori.get(i).getCognomeOperatoreEsterno() %>" name="cognomeMod">
								</td>
								<td>
									<input type="text" class="form-control form-control-sm" value="<%=listaOperatori.get(i).getCfOperatoreEsterno() %>" name="cfMod" readonly>
								</td>
								<td>
									<input type="number" class="form-control form-control-sm" value="<%=listaOperatori.get(i).getCellulareOperatoreEsterno() %>" name="cellMod">
								</td>
								<td>
									<input type="submit" class="btn btn-dark btn-sm" value="MODIFICA">
								</td>
							</tr>
						</form>
					<% } %>
				</tbody>
			</table>
		
		</div>
	
	</div>

</div>

</body>
</html>