<%@page import="it.rf.gestagimm.model.TipoContratto"%>
<%@page import="java.util.List"%>
<%@page import="it.rf.gestagimm.model.Cliente"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Dettagli Contratto</title>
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
	List<Cliente> listaClienti = (List<Cliente>) request.getAttribute("cliente"); 
	Long idImmobile = (Long) request.getAttribute("idImmobile");
	List<TipoContratto> listaTipiContratto = (List<TipoContratto>) request.getAttribute("tipiContratto"); 
%>

<div class="container py-5 mt-5">

	<h1 class="text-light fw-bold text-center">FISSA DETTAGLI CONTRATTO</h1>
	<br><br>
	
	<div class="card p-4 mx-auto bg-primary text-center fw-bold py-5" style="max-width: 1000px">
	
		<form action="/GestioneAgenziaImmobiliare/immobili/fissaDettagli" method="post">
			
			<input type="hidden" name="idImmobile" value="<%=idImmobile%>">
			
			<div class="row g-2 align-items-center">
			
				<div class="col">
					<input type="number" class="form-control" name="percentuale" placeholder="Percentuale accordo">
				</div>
				
				<div class="col">
					<input type="date" class="form-control" name="dataFine">
				</div>
			
			</div>
			
			<br>
			
			<div class="row g-2 align-items-center">
			
				<div class="col">
					<select name="idCliente" class="form-select">
						<option value="" selected hidden>SELEZIONA UN CLIENTE</option>
						<%for(int i=0; i<listaClienti.size(); i++){ %>
							<option value="<%=listaClienti.get(i).getIdCliente() %>">
								<%=listaClienti.get(i).getNomeCliente() + " " + listaClienti.get(i).getCognomeCliente() %>
							</option>
						<% } %>
					</select>
				</div>
				
				<div class="col">
					<select name="idTipoContratto" class="form-select">
						<option value="" selected hidden>SCEGLI UN TIPO CONTRATTO</option>
						<%for(int i=0; i<listaTipiContratto.size(); i++){ %>
							<option value="<%=listaTipiContratto.get(i).getIdTipoContratto() %>">
								<%=listaTipiContratto.get(i).getNomeTipoContratto() %>
							</option>
						<% } %>
					</select>
				</div>
			
			</div>
			
			<br>
			
			<input type="submit" class="btn btn-dark fw-bold" value="FISSA DETTAGLI">
			
		</form>
		
	</div>
	
	<br>
	
	<div class="text-center">
		<a href="/GestioneAgenziaImmobiliare/immobili/venditaImmobile" class="btn btn-light fw-bold">INDIETRO</a>
	</div>

</div>

</body>
</html>