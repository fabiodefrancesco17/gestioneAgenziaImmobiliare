<%@page import="it.rf.gestagimm.model.OperatoreEsterno"%>
<%@page import="it.rf.gestagimm.model.Collaborazione"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Collaboratori contratto</title>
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
	List<Collaborazione> listaCollaborazioni = (List<Collaborazione>) request.getAttribute("listaCollaborazioni");
	List<OperatoreEsterno> listaOperatori = (List<OperatoreEsterno>) request.getAttribute("listaOperatori");
%>

<div class="container py-5 mt-5">

	<h1 class="text-light fw-bold text-center">COLLABORAZIONI CONTRATTO</h1>
	<br><br>
	
	<%if(!listaCollaborazioni.isEmpty()){ %>
	
	<div class="card p-4 mx-auto bg-primary text-center fw-bold py-5" style="max-width: 1000px">
		
		<h3 class="text-light fw-bold">ELENCO COLLABORATORI</h3>
		<br><br>
		
		<div class="table-responsive">
			<table class="table table-sm table-bordered table-striped table-hover align-middle text-center">
				<thead class="table-dark">
					<tr>
						<th>NOME</th>
						<th>COGNOME</th>
						<th>IMPORTO</th>
					</tr>
				</thead>
				
				<tbody>
					<%for(int i=0; i<listaCollaborazioni.size(); i++){ %>
						<tr>
							<td><%=listaCollaborazioni.get(i).getOpEsternoCollaborante().getNomeOperatoreEsterno() %></td>
							<td><%=listaCollaborazioni.get(i).getOpEsternoCollaborante().getCognomeOperatoreEsterno() %></td>
							<td><%=listaCollaborazioni.get(i).getImportoCollaborazione() %></td>
						</tr>
					<% } %>
				</tbody>
			</table>
		</div>
		
	</div>
	
	<br><br>
	
	<% } %>
	
	<div class="card p-4 mx-auto bg-primary text-center fw-bold py-5" style="max-width: 1000px">
		
		<h3 class="text-light fw-bold">AGGIUNGI COLLABORATORE</h3>
		<br>
		
		<div class="text-danger fw-bold text-center">
			${messaggio}
		</div>
		
		<br>
		
		<form action="/GestioneAgenziaImmobiliare/contratti/aggiungiCollaborazione" method="post">
			
			<div class="row g-2 align-items-center">
				
				<div class="col">
					<input type="number" class="form-control" name="importo" placeholder="Importo collaborazione">
				</div>
				
				<div class="col">
					<select name="idOperatoreEsterno" class="form-select">
						<option value="" selected hidden>-- SELEZIONA OPERATORE ESTERNO --</option>
						<%for(int i=0;i<listaOperatori.size(); i++){ %>
							<option value="<%=listaOperatori.get(i).getIdOperatoreEsterno()%>">
								<%=listaOperatori.get(i).getNomeOperatoreEsterno() + " " + listaOperatori.get(i).getCognomeOperatoreEsterno() %>
							</option>
						<% } %>
					</select>
				</div>
				
				<div class="col">
					<input type="submit" class="btn btn-dark w-100" value="AGGIUNGI COLLABORATORE">
				</div>
			
			</div>
			
		</form>
		
	</div>
	
	<br>
	
	<div class="text-center">
		<a href="/GestioneAgenziaImmobiliare/contratti/gestioneContratti" class="btn btn-light fw-bold">INDIETRO</a>
	</div>

</div>

</body>
</html>