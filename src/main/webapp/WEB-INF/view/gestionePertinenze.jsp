<%@page import="it.rf.gestagimm.model.Immobile"%>
<%@page import="it.rf.gestagimm.dto.ContieneDTO"%>
<%@page import="it.rf.gestagimm.model.Pertinenza"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Gestione Pertinenze</title>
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
	List<Pertinenza> listaPertinenze = (List<Pertinenza>) request.getAttribute("listaPertinenze"); 
	List<ContieneDTO> elencoPertinenzeImmobile = (List<ContieneDTO>) request.getAttribute("listaPertinenzeImmobile");
%>

<div class="container py-5 mt-5">

	<h1 class="text-light fw-bold text-center">GESTIONE PERTINENZE</h1>
	<br><br>
	
	<div class="card p-4 mx-auto bg-primary text-center fw-bold py-5" style="max-width: 1400px">
	
		<h3 class="text-light fw-bold">INSERISCI PERTINENZA</h3>
		<br>
		
		<div class="text-danger fw-bold text-center">
			${messaggio}
		</div>
		
		<br>
		
		<form action="/GestioneAgenziaImmobiliare/immobili/aggiungiPertinenza" method="post">
			
			<div class="row g-2 align-items-center">
			
				<div class="col">
					<select name="idPertinenza" class="form-select">
						<option value="" selected hidden>PERTINENZA</option>
						<% for(int i=0; i<listaPertinenze.size(); i++){ %>
							<option value="<%=listaPertinenze.get(i).getIdPertinenza() %>">
								<%=listaPertinenze.get(i).getNomePertinenza() %>
							</option>
						<% } %>
					</select>
				</div>
				
				<div class="col">
					<input type="text" class="form-control" name="descrizionePertinenza" placeholder="Descrizione pertinenza">
				</div>
				
				<div class="col">
					<input type="number" class="form-control" name="mqPertinenza" placeholder="Metri quadri pertinenza">
				</div>
				
				<div class="col">
					<select name="esterno" class="form-select">
						<option value="" selected hidden>LOCAZIONE</option>
						<option value="true">ESTERNA</option>
						<option value="false">INTERNA</option>
					</select>
				</div>
				
				<div class="col">
					<select name="legittimo" class="form-select">
						<option value="" selected hidden>LEGITTIMA?</option>
						<option value="true">SI</option>
						<option value="false">NO</option>
					</select>
				</div>
				
				<div class="col">
					<input type="submit" class="btn btn-dark w-100" value="INSERISCI">
				</div>
			
			</div>
			
		</form>
	
	</div>
	
	<br><br>
	
	<div class="card p-4 mx-auto bg-primary text-center fw-bold py-5" style="max-width: 1400px">
	
		<h3 class="text-light fw-bold">PERTINENZE IMMOBILE</h3>
		<br><br>
		
		<% if(!elencoPertinenzeImmobile.isEmpty()){ %>
		
		<div class="table-responsive">
			<table class="table table-sm table-bordered table-striped table-hover align-middle text-center">
				<thead class="table-dark">
					<tr>
						<th>NOME</th>
						<th>DESCRIZIONE</th>
						<th>METRI QUADRI</th>
						<th>ESTERNO</th>
						<th>LEGITTIMO</th>
					</tr>
				</thead>
				
				<tbody>
					<% for(int i=0; i<elencoPertinenzeImmobile.size(); i++){ %>
						<tr>
							<td><%=elencoPertinenzeImmobile.get(i).getNome() %></td>
							<td><%=elencoPertinenzeImmobile.get(i).getDescrizione() %></td>
							<td><%=elencoPertinenzeImmobile.get(i).getMq() %></td>
							<td>
								<% if(elencoPertinenzeImmobile.get(i).getEsterno()){ %>
									ESTERNO	
								<%}else{%>
									INTERNO
								<% } %>
							</td>
							<td>
								<% if(elencoPertinenzeImmobile.get(i).getLegittimo()){ %>
									LEGITTIMO	
								<%}else{%>
									ILLEGITTIMO
								<% } %>
							</td>
						</tr>
					<% } %>
				</tbody>
			</table>
		</div>
		
		<% } %>
		
	</div>
	
	<br>
	
	<div class="text-center">
		<a href="/GestioneAgenziaImmobiliare/immobili/censimentoImmobile" class="btn btn-light fw-bold">INDIETRO</a>
	</div>

</div>

</body>
</html>