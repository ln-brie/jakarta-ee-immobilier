<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Inscription</title>
<%@ include file="partial/_links.jsp"%>

</head>
<body>
	<h1 class="container text-primary text-center my-5">Créer un compte</h1>
	<form action="${pageContext.request.contextPath}/inscription"
		method="post">
		<div class=container>
			<div class="mb-3 row">
				<label for="nom" class="col-sm-2 col-form-label">Nom :</label>
				<div class="col-sm-10">
					<input id=nom name=nom type=text class="form-control" required
						 autocomplete="off" value="${ nom }">
				</div>
			</div>
			<div class="mb-3 row">
				<label for="prenom" class="col-sm-2 col-form-label">Prénom :</label>
				<div class="col-sm-10">
					<input id=prenom name=prenom type=text class="form-control" required
						 autocomplete="off" value="${ prenom }">
				</div>
			</div>
			<div class="mb-3 row">
				<label for="email" class="col-sm-2 col-form-label">Email :</label>
				<div class="col-sm-10">
					<input id=email name=email type=email class="form-control" required
						 autocomplete="off" value="${ email }">
				</div>
			</div>
			<div class="mb-3 row">
				<label for="psw" class="col-sm-2 col-form-label">Mot de
					passe :</label>
				<div class="col-sm-10">
					<input id=psw name=psw class="form-control" type=password
						required  autocomplete="off" value="${ psw }">
				</div>
			</div>

			<div class="mb-3 row">
				<div class="offset-sm-2 col-sm-10">
					<button class="btn btn-primary">Enregistrer</button>
				</div>
			</div>
		</div>
	</form>
	<c:if test="${ !empty erreur }">
		<div class="alert alert-danger container" role="alert">
			<c:out value="${ erreur }"></c:out>
		</div>
	</c:if>

</body>
</html>