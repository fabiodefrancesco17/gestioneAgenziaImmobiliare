<%@page import="it.rf.gestagimm.model.StatoOfferta"%>
<%@page import="it.rf.gestagimm.model.Offerta"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Offerte Immobile</title>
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
	List<Offerta> listaOfferte = (List<Offerta>) request.getAttribute("listaOfferte"); 
	List<StatoOfferta> listaStati = (List<StatoOfferta>) request.getAttribute("listaStati");
%>

<div class="container py-5 mt-5">

	<h1 class="text-light fw-bold text-center">VISUALIZZA OFFERTE IMMOBILE</h1>
	<br><br>
	
	<div class="card p-4 mx-auto bg-primary text-center fw-bold py-5" style="max-width: 1200px">
		
		<h3 class="text-light fw-bold">OFFERTE RICEVUTE</h3>
		<br>
		
		<div class="text-danger fw-bold text-center">
			${messaggio}
		</div>
		
		<br>
		
		<div class="table-responsive">
			<table class="table table-sm table-bordered table-striped table-hover align-middle text-center">
				<thead class="table-dark">
					<tr>
						<th>DATA OFFERTA</th>
						<th>IMPORTO</th>
						<th>STATO</th>
						<th>NUMERO FATTURE PROPRIETARIO</th>
						<th>NUMERO FATTURE ACQUIRENTE</th>
						<th>AZIONE</th>
					</tr>
				</thead>
				
				<tbody>
					<% for(int i=0; i<listaOfferte.size(); i++){ %>
						<tr>
							<td><%=listaOfferte.get(i).getDataOfferta() %></td>
							<td><%=listaOfferte.get(i).getImportoOfferta() %></td>
							
							<%if(listaOfferte.get(i).getStatoOffertaOfferta().getIdStatoOfferta()==2){ %>
							
								<form action="/GestioneAgenziaImmobiliare/offerte/accettaOfferta" method="post">
									<td>
										<select name="idStatoOfferta" class="form-select form-select-sm">
											<option value="" selected hidden>-- COSA VUOI FARE? --</option>
											<%for(int j=0; j<listaStati.size(); j++){ %>
												<option value="<%=listaStati.get(j).getIdStatoOfferta() %>">
													<%=listaStati.get(j).getNomeStatoOfferta() %>
												</option>
											<% } %>
										</select>
									</td>
									<td>
										<input type="number" class="form-control form-control-sm" name="nFattureProprietario" placeholder="Fatture proprietario">
									</td>
									<td>
										<input type="number" class="form-control form-control-sm" name="nFattureCliente" placeholder="Fatture acquirente">
									</td>
									<td>
										<input type="hidden" name="idOfferta" value="<%=listaOfferte.get(i).getIdOfferta() %>">
										<input type="submit" class="btn btn-dark btn-sm" value="CONFERMA">
									</td>
								</form>
							
							<% }else{ %>
							
								<td><%=listaOfferte.get(i).getStatoOffertaOfferta().getNomeStatoOfferta().toUpperCase() %></td>
								<td>-</td>
								<td>-</td>
								<td>-</td>
							
							<% } %>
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