<%@page import="it.rf.gestagimm.model.Operatore"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>HOME - Agenzia immobiliare</title>
<link rel="stylesheet" href="/GestioneAgenziaImmobiliare/bootstrap.min.css">
</head>
<body class="bg-dark min-vh-100">

<div class="bg-primary fixed-top py-2 px-4 d-flex justify-content-between align-items-center">
	
	<form action="/GestioneAgenziaImmobiliare/login/logoutOperatore" method="post" class="m-0">
		<input type="submit" class="btn btn-dark fw-bold" value="LOGOUT">
	</form>
</div>

<% Operatore operatore = (Operatore) session.getAttribute("operatoreLoggato"); %>

<div class="container py-5 mt-5">

	<h1 class="text-center text-light mb-4 fw-bold">HOME</h1>
	
	<h3 class="text-center text-light">BENVENUTO, <%= operatore.getNomeOperatore().toUpperCase() %></h3> 
	<br>
	
	<div class="card p-4 mx-auto bg-primary text-center fw-bold py-5">
		
		<h3 class="text-light fw-bold">ANAGRAFICHE</h3>
		<br>
		
		<div class="d-flex justify-content-center align-items-center gap-3 flex-wrap">
			<button class="btn btn-light fw-bold" style="width: 260px;" onclick="location.href='/GestioneAgenziaImmobiliare/clienti/gestioneCliente'">GESTIONE CLIENTE</button>
			<button class="btn btn-light fw-bold" style="width: 260px;" onclick="location.href='/GestioneAgenziaImmobiliare/operatori/gestioneOperatore'">GESTIONE OPERATORE</button>
			<button class="btn btn-light fw-bold" style="width: 260px;" onclick="location.href='/GestioneAgenziaImmobiliare/OperatoreEsterno/gestioneOperatoreEsterno'">GESTIONE OPERATORE ESTERNO</button>
		</div>
		
	</div>
	
	<br>
	
	<div class="card p-4 mx-auto bg-primary text-center fw-bold py-5">
		
		<h3 class="text-light fw-bold">CONTABILITÀ</h3>
		<br>
		
		<div class="d-flex justify-content-center align-items-center gap-3 flex-wrap">
			<button class="btn btn-light fw-bold" style="width: 260px;" onclick="location.href='/GestioneAgenziaImmobiliare/contratti/gestioneContratti'">GESTIONE CONTRATTI</button>
			<button class="btn btn-light fw-bold" style="width: 260px;" onclick="location.href='/GestioneAgenziaImmobiliare/offerte/gestioneOfferte'">GESTIONE OFFERTE</button>
			<button class="btn btn-light fw-bold" style="width: 260px;" onclick="location.href='/GestioneAgenziaImmobiliare/fatture/gestioneFatture'">FATTURE</button>
		</div>
		
	</div>
	
	<br>
	
	<div class="card p-4 mx-auto bg-primary text-center fw-bold py-5">
		
		<h3 class="text-light fw-bold">IMMOBILI</h3>
		<br>
		
		<div class="d-flex justify-content-center align-items-center gap-3 flex-wrap">
			<button class="btn btn-light fw-bold" style="width: 260px;" onclick="location.href='/GestioneAgenziaImmobiliare/immobili/censimentoImmobile'">CENSIMENTO IMMOBILE</button>
			<button class="btn btn-light fw-bold" style="width: 260px;" onclick="location.href='/GestioneAgenziaImmobiliare/immobili/venditaImmobile'">VENDITA IMMOBILE</button>
		</div>
		
	</div>
	
	<br>
	
	<div class="card p-4 mx-auto bg-primary text-center fw-bold py-5">
		
		<h3 class="text-light fw-bold">APPUNTAMENTI</h3>
		<br>
		
		<div class="d-flex justify-content-center align-items-center gap-3 flex-wrap">
			<button class="btn btn-light fw-bold" style="width: 260px;" onclick="location.href='/GestioneAgenziaImmobiliare/appuntamenti/gestioneAppuntamenti'">GESTIONE APPUNTAMENTI</button>
		</div>
		
	</div>

</div>

</body>
</html>