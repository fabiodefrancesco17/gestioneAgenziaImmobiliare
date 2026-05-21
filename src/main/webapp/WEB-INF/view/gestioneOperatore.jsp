<%@page import="it.rf.gestagimm.dto.OperatoreDTO"%>
<%@page import="it.rf.gestagimm.model.Operatore"%>
<%@page import="it.rf.gestagimm.model.CategoriaOperatore"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Gestione Operatori</title>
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
	List<CategoriaOperatore> listaCategorie = (List<CategoriaOperatore>) request.getAttribute("listaCategorie");
	List<OperatoreDTO> listaOperatori = (List<OperatoreDTO>) request.getAttribute("listaOperatori");
%>

<div class="container py-5 mt-5">

	<h1 class="text-light text-center fw-bold">GESTIONE OPERATORI</h1>
	<br><br>
	
	<div class="card bg-primary p-4 mx-auto text-center fw-bold py-5" style="max-width: 1400px">
	
		<h3 class="text-light fw-bold">INSERISCI UN OPERATORE</h3>
		<br>
	
		<div class="text-danger fw-bold">
			${messaggio}
		</div>
		
		<br>
		
		<form action="/GestioneAgenziaImmobiliare/operatori/inserisciOperatore" method="post">
			
			<div class="row g-2 align-items-center">
			
				<div class="col">	
					<input type="text" class="form-control" name="nomeOperatore" placeholder="Nome operatore">
				</div>
				
				<div class="col">
					<input type="text" class="form-control" name="cognomeOperatore" placeholder="Cognome operatore">
				</div>
				
				<div class="col">
					<input type="text" class="form-control" name="cfOperatore" placeholder="CF operatore">
				</div>
				
				<div class="col">
					<input type="text" class="form-control" name="usernameOperatore" placeholder="Username operatore">
				</div>
				
				<div class="col">
					<input type="text" class="form-control" name="passwordOperatore" placeholder="Password operatore">
				</div>
				
				<div class="col">
					<select class="form-select text-center" name="idCategoria">
						<option value="" selected hidden>CATEGORIA</option>
						<% for(int i=0; i<listaCategorie.size(); i++){ %>
							<option value="<%= listaCategorie.get(i).getIdCategoriaOperatore() %>"> 
								<%= listaCategorie.get(i).getNomeCategoriaOperatore() %> 
							</option>
						<% } %>
					</select>
				</div>
			
				<div class="col">
					<input type="submit" class="btn btn-dark w-100" value="INSERISCI OPERATORE">
				</div>
			
			</div>
			
		</form>
	
	</div>
	
	<br><br>
	
	<div class="card bg-primary p-4 mx-auto text-center fw-bold py-5" style="max-width: 1400px">
	
		<h3 class="text-light fw-bold">ELENCO OPERATORI</h3>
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
						<th>CATEGORIA</th>
						<th>AZIONE</th>
					</tr>
				</thead>
				
				<tbody>
					<% for(int i=0;i<listaOperatori.size(); i++){ %>
						<form action="/GestioneAgenziaImmobiliare/operatori/modificaOperatore" method="post">
							<tr>
								<td>
									<input type="text" class="form-control form-control-sm" value="<%=listaOperatori.get(i).getIdOperatore() %>" name="idMod" readonly>
								</td>
								<td>
									<input type="text" class="form-control form-control-sm" value="<%=listaOperatori.get(i).getNomeOperatore() %>" name="nomeMod">
								</td>
								<td>
									<input type="text" class="form-control form-control-sm" value="<%=listaOperatori.get(i).getCognomeOperatore() %>" name="cognomeMod">
								</td>
								<td>
									<input type="text" class="form-control form-control-sm" value="<%=listaOperatori.get(i).getCfOperatore() %>" name="cfMod" readonly>
								</td>
								<td>
									<input type="text" class="form-control form-control-sm" value="<%=listaOperatori.get(i).getUsernameOperatore() %>" name="userMod">
								</td>
								<td>
									<input type="password" class="form-control form-control-sm" value="<%=listaOperatori.get(i).getPasswordOperatore() %>" name="passwordMod">
								</td>
								<td>
									<select class="form-select form-select-sm" name="idCatMod">
										<option value="<%=listaOperatori.get(i).getIdCategoriaOperatore() %>" selected hidden>
											<%=listaOperatori.get(i).getNomeCategoriaOperatore()%>
										</option>
										<% for(int j=0; j<listaCategorie.size(); j++){ %>
											<option value="<%= listaCategorie.get(j).getIdCategoriaOperatore() %>">
												<%= listaCategorie.get(j).getNomeCategoriaOperatore() %>
											</option>
										<% } %>
									</select>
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