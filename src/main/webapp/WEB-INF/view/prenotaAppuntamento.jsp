<%@page import="it.rf.gestagimm.dto.OperatoreDTO"%>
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
<title>Prenota Appuntamento</title>
<link rel="stylesheet" href="/GestioneAgenziaImmobiliare/bootstrap.min.css">
</head>
<body class="bg-dark min-vh-100">

<div class="bg-primary fixed-top py-2 px-4 d-flex justify-content-between align-items-center">
	<a href="/GestioneAgenziaImmobiliare/login/homeCliente" class="btn btn-light fw-bold">HOME</a>
	
	<form action="/GestioneAgenziaImmobiliare/login/logoutCliente" method="post" class="m-0">
		<input type="submit" class="btn btn-dark fw-bold" value="LOGOUT">
	</form>
</div>

<%
	LocalDate dataAppuntamento = (LocalDate) request.getAttribute("dataAppuntamento");
	Long idOperatore = (Long) request.getAttribute("idOperatore");
	List<OperatoreDTO> listaOperatori = (List<OperatoreDTO>) request.getAttribute("listaOperatori");
	List<Slot> listaSlot = (List<Slot>) request.getAttribute("listaSlot");
	List<Appuntamento> listaAppuntamenti = (List<Appuntamento>) request.getAttribute("listaAppuntamenti");
	List<LocalTime> listaOrari = (List<LocalTime>) request.getAttribute("listaOrari");
%>

<div class="container py-5 mt-5">

	<h1 class="text-light fw-bold text-center">PRENOTA APPUNTAMENTO</h1>
	<br><br>
	
	<div class="card p-4 mx-auto bg-primary text-center fw-bold py-5" style="max-width: 1000px">
	
		<h3 class="text-light fw-bold">SELEZIONA DATA E OPERATORE</h3>
		<br>
		
		<div class="text-danger fw-bold text-center">
			${messaggio}
		</div>
		
		<br>
	
		<form action="/GestioneAgenziaImmobiliare/prenotazioni/prenotaAppuntamentoData" method="post">
			
			<div class="row g-2 align-items-center">
			
				<div class="col">
					<input type="date" class="form-control" name="dataAppuntamento" value="<%= dataAppuntamento != null ? dataAppuntamento.toString() : "" %>">
				</div>
				
				<div class="col">
					<select name="idOperatore" class="form-select">
						<option value="" selected hidden>-- SCEGLI OPERATORE --</option>
						<% if(listaOperatori != null){ %>
							<% for(int i=0; i<listaOperatori.size(); i++){ %>
								<option value="<%=listaOperatori.get(i).getIdOperatore()%>"
									<% if(idOperatore != null && idOperatore.equals(listaOperatori.get(i).getIdOperatore())){ %>
										selected
									<% } %>>
									<%=listaOperatori.get(i).getNomeOperatore() + " " + listaOperatori.get(i).getCognomeOperatore()%>
								</option>
							<% } %>
						<% } %>
					</select>
				</div>
				
				<div class="col">
					<input type="submit" class="btn btn-dark w-100" value="CONFERMA DATI">
				</div>
			
			</div>
			
		</form>
	
	</div>
	
	<% if(dataAppuntamento != null && idOperatore != null){ %>
	
	<br><br>
	
	<div class="card p-4 mx-auto bg-primary text-center fw-bold py-5" style="max-width: 1000px">
	
		<h3 class="text-light fw-bold">APPUNTAMENTI DEL GIORNO <%= dataAppuntamento %></h3>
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
	
		<h3 class="text-light fw-bold">CONFERMA APPUNTAMENTO</h3>
		<br>
	
		<form action="/GestioneAgenziaImmobiliare/prenotazioni/prenotaAppuntamentoConferma" method="post">
			
			<input type="hidden" name="dataAppuntamento" value="<%=dataAppuntamento%>">
			<input type="hidden" name="idOperatore" value="<%=idOperatore%>">
			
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
				
				
				<input type="hidden" name="idDurata" value="4">
				
				
				<div class="col">
					<input type="text" class="form-control" name="note" placeholder="Note appuntamento">
				</div>
				
				<div class="col">
					<input type="submit" class="btn btn-dark w-100" value="PRENOTA APPUNTAMENTO">
				</div>
			
			</div>
			
		</form>
	
	</div>
	
	<% } %>

</div>

</body>
</html>