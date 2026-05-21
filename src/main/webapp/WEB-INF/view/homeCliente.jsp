<%@page import="it.rf.gestagimm.model.Cliente"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home Cliente</title>
<link rel="stylesheet" href="/GestioneAgenziaImmobiliare/bootstrap.min.css">
</head>
<body class="bg-dark min-vh-100">

<div class="bg-primary fixed-top py-2 px-4 d-flex justify-content-between align-items-center">
	<a href="/GestioneAgenziaImmobiliare/login/homeCliente" class="btn btn-light fw-bold">HOME</a>
	
	<form action="/GestioneAgenziaImmobiliare/login/logoutCliente" method="post" class="m-0">
		<input type="submit" class="btn btn-dark fw-bold" value="LOGOUT">
	</form>
</div>

<% Cliente cliente = (Cliente) request.getAttribute("cliente"); %>

<div class="container py-5 mt-5">

	<h1 class="text-light fw-bold text-center">HOME CLIENTE</h1>
	<br>
	
	<h3 class="text-center text-light">BENVENUTO, <%=cliente.getNomeCliente().toUpperCase()%></h3>
	<br><br>
	
	<div class="card p-4 mx-auto bg-primary text-center fw-bold py-5" style="max-width: 900px">
	
		<h3 class="text-light fw-bold">AREA CLIENTE</h3>
		<br>
		
		<div class="d-flex justify-content-center align-items-center gap-3 flex-wrap">
			<a href="/GestioneAgenziaImmobiliare/immobili/visualizzaImmobili" class="btn btn-light fw-bold" style="width: 260px;">VISUALIZZA IMMOBILI</a>
			<a href="/GestioneAgenziaImmobiliare/prenotazioni/prenotaAppuntamento" class="btn btn-light fw-bold" style="width: 260px;">PRENOTA APPUNTAMENTO</a>
			<a href="/GestioneAgenziaImmobiliare/prenotazioni/statoAppuntamentiCliente" class="btn btn-light fw-bold" style="width: 260px;">STATO APPUNTAMENTI</a>
		</div>
	
	</div>

</div>

</body>
</html>