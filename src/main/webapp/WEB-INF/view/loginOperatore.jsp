<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login Operatore</title>
<link rel="stylesheet" href="/GestioneAgenziaImmobiliare/bootstrap.min.css">
</head>
<body class="bg-dark d-flex justify-content-center align-items-center min-vh-100">

<div class="container py-5">

	<h1 class="text-light fw-bold text-center">LOGIN OPERATORE</h1>
	<br><br>
	
	<div class="card p-4 mx-auto bg-primary text-center fw-bold py-5" style="max-width: 600px">
	
		<div class="text-danger fw-bold text-center">
			${messaggio}
		</div>
		
		<br>
		
		<form action="/GestioneAgenziaImmobiliare/login/loginOperatore" method="post">
		
			<div class="mb-3">
				<input type="text" class="form-control" name="usernameOperatore" placeholder="Username operatore">
			</div>
			
			<div class="mb-3">
				<input type="password" class="form-control" name="passwordOperatore" placeholder="Password operatore">
			</div>
			
			<input type="submit" class="btn btn-dark fw-bold w-100" value="ACCEDI">
			
		</form>
		
		<br>
	
	</div>

</div>

</body>
</html>