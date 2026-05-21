<%@page import="java.time.LocalTime"%>
<%@page import="it.rf.gestagimm.model.Slot"%>
<%@page import="it.rf.gestagimm.model.Appuntamento"%>
<%@page import="java.time.LocalDate"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Fissa Appuntamento</title>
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
	Long idContratto = (Long) request.getAttribute("idContratto");
	LocalDate dataAppuntamento = (LocalDate) request.getAttribute("dataAppuntamento");
	List<Slot> listaSlot = (List<Slot>) request.getAttribute("listaSlot");
	List<Appuntamento> listaAppuntamenti = (List<Appuntamento>) request.getAttribute("listaAppuntamenti");
	List<LocalTime> listaOrari = (List<LocalTime>) request.getAttribute("listaOrari");
%>

<div class="container py-5 mt-5">

	<h1 class="text-light fw-bold text-center">FISSA APPUNTAMENTO</h1>
	<br><br>
	
	<div class="card p-4 mx-auto bg-primary text-center fw-bold py-5" style="max-width: 1000px">
	
		<h3 class="text-light fw-bold">SELEZIONA DATA</h3>
		<br>
		
		<div class="text-danger fw-bold text-center">
			${messaggio}
		</div>
		
		<br>
	
		<form action="/GestioneAgenziaImmobiliare/immobili/caricaDatiAppuntamentoContratto" method="post">
			
			<input type="hidden" name="idContratto" value="<%=idContratto%>">
			
			<div class="row g-2 align-items-center">
			
				<div class="col">
					<input type="date" class="form-control" name="dataAppuntamento" value="<%= dataAppuntamento != null ? dataAppuntamento.toString() : "" %>">
				</div>
				
				<div class="col">
					<input type="submit" class="btn btn-dark w-100" value="CONFERMA DATA">
				</div>
			
			</div>
			
		</form>
	
	</div>
	
	<% if(dataAppuntamento != null){ %>
	
	<br><br>
	
	<div class="card p-4 mx-auto bg-primary text-center fw-bold py-5" style="max-width: 1000px">
	
		<h3 class="text-light fw-bold">APPUNTAMENTI GIÀ FISSATI</h3>
		<br><br>
		
		<div class="table-responsive">
			<table class="table table-sm table-bordered table-striped table-hover align-middle text-center">
				<thead class="table-dark">
					<tr>
						<th>ORA INIZIO</th>
						<th>ORA FINE</th>
					</tr>
				</thead>
				
				<tbody>
					<% if(listaAppuntamenti != null){ %>
						<% for(int i=0; i<listaAppuntamenti.size(); i++){ %>
							<tr>
								<td><%=listaAppuntamenti.get(i).getOraInizioAppuntamento() %></td>
								<td><%=listaAppuntamenti.get(i).getOraFineAppuntamento() %></td>
							</tr>
						<% } %>
					<% } %>
				</tbody>
			</table>
		</div>
	
	</div>
	
	<br><br>
	
	<div class="card p-4 mx-auto bg-primary text-center fw-bold py-5" style="max-width: 1000px">
	
		<h3 class="text-light fw-bold">FISSA APPUNTAMENTO</h3>
		<br>
	
		<form action="/GestioneAgenziaImmobiliare/immobili/fissaAppuntamentoContratto" method="post">
			
			<input type="hidden" name="idContratto" value="<%=idContratto%>">
			<input type="hidden" name="dataAppuntamento" value="<%=dataAppuntamento%>">
			
			<div class="row g-2 align-items-center">
			
				<div class="col">
					<select name="oraInizio" class="form-select">
						<option value="" selected hidden>-- SCEGLI L'ORA --</option>
						<% if(listaOrari != null){ %>
							<% for(int i=0; i<listaOrari.size(); i++){ %>
								<option value="<%=listaOrari.get(i)%>"><%=listaOrari.get(i)%></option>
							<% } %>
						<% } %>
					</select>
				</div>
				
				<div class="col">
					<select name="idDurata" class="form-select">
						<option value="" selected hidden>-- SCEGLI DURATA --</option>
						<% if(listaSlot != null){ %>
							<% for(int i=0; i<listaSlot.size(); i++){ %>
								<option value="<%=listaSlot.get(i).getIdSlot()%>">
									<%=listaSlot.get(i).getDurataSlot()%>
								</option>
							<% } %>
						<% } %>
					</select>
				</div>
				
				<div class="col">
					<input type="text" class="form-control" name="note" placeholder="Note appuntamento">
				</div>
				
				<div class="col">
					<input type="submit" class="btn btn-dark w-100" value="FISSA APPUNTAMENTO">
				</div>
			
			</div>
			
		</form>
	
	</div>
	
	<% } %>

</div>

</body>
</html>