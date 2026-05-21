<%@page import="it.rf.gestagimm.model.Cliente"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Gestione cliente</title>
<link rel="stylesheet" href="/GestioneAgenziaImmobiliare/bootstrap.min.css">
</head>
<body class="bg-dark min-vh-100">

<div class="bg-primary fixed-top py-2 px-4 d-flex justify-content-between align-items-center">
	<a href="/GestioneAgenziaImmobiliare/login/home" class="btn btn-light fw-bold">HOME</a>
	
	<form action="/GestioneAgenziaImmobiliare/login/logoutOperatore" method="post" class="m-0">
		<input type="submit" class="btn btn-dark fw-bold" value="LOGOUT">
	</form>
</div>

<% List<Cliente> listaClienti = (List<Cliente>) request.getAttribute("listaClienti"); %>

<div class="container py-5 mt-5">
	
	<h1 class="text-light fw-bold text-center">GESTIONE CLIENTE</h1>
	<br><br>
	
	<div class="card p-4 mx-auto bg-primary text-center fw-bold py-5" style="max-width: 1400px">
	
		<h3 class="text-light fw-bold">INSERISCI UN CLIENTE</h3>
		<br>
	
		<div class="text-danger fw-bold text-center">
			${messaggio}
		</div>
		
		<br>
			
		<form action="/GestioneAgenziaImmobiliare/clienti/inserisciCliente" method="post">
			
			<div class="row g-2 align-items-center">
			
				<div class="col">
					<input type="text" class="form-control" name="nomeCliente" placeholder="Nome cliente">
				</div>
				
				<div class="col">
					<input type="text" class="form-control" name="cognomeCliente" placeholder="Cognome cliente">
				</div>
				
				<div class="col">
					<input type="text" class="form-control" name="cfCliente" placeholder="CF cliente">
				</div>
				
				<div class="col">
					<input type="text" class="form-control" name="usernameCliente" placeholder="Username cliente">
				</div>
				
				<div class="col">
					<input type="password" class="form-control" name="passwordCliente" placeholder="Password cliente">
				</div>
				
				<div class="col">
					<input type="submit" class="btn btn-dark w-100" value="INSERISCI CLIENTE">
				</div>
			
			</div>
		
		</form>
	
	</div>
	
	<br><br>
	
	<div class="card p-4 mx-auto bg-primary text-center fw-bold py-5" style="max-width: 1400px">
	
		<h3 class="text-light text-center fw-bold">ELENCO CLIENTI</h3>
		<br><br>
	
		<div class="table-responsive">
			<table class="table table-sm table-bordered table-striped table-hover align-middle text-center">
				<thead class="table-dark">
					<tr>
						<th>ID</th>
						<th>NOME</th>
						<th>COGNOME</th>
						<th>CF</th>
						<th>USERNAME</th>
						<th>PASSWORD</th>
						<th>AZIONE</th>
					</tr>
				</thead>
				
				<tbody>
					<% for(int i = 0; i < listaClienti.size(); i++) { %>
						<form action="/GestioneAgenziaImmobiliare/clienti/modificaCliente" method="post">
							<tr>
								<td>
									<input type="text" class="form-control form-control-sm w-75 mx-auto" value="<%=listaClienti.get(i).getIdCliente() %>" name="idMod" readonly>
								</td>
								<td>
									<input type="text" class="form-control form-control-sm" value="<%=listaClienti.get(i).getNomeCliente() %>" name="nomeMod">
								</td>
								<td>
									<input type="text" class="form-control form-control-sm" value="<%=listaClienti.get(i).getCognomeCliente() %>" name="cognomeMod">
								</td>
								<td>
									<input type="text" class="form-control form-control-sm" value="<%=listaClienti.get(i).getCfCliente() %>" name="cfMod" readonly>
								</td>
								<td>
									<input type="text" class="form-control form-control-sm" value="<%=listaClienti.get(i).getUsernameCliente() %>" name="userMod">
								</td>
								<td>
									<input type="password" class="form-control form-control-sm" value="<%=listaClienti.get(i).getPasswordCliente() %>" name="passwordMod">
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