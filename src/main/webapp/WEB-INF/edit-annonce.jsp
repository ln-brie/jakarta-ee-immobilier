<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Modifier une annonce</title>
<%@ include file="partial/_links.jsp"%>

</head>
<body>
	<h1 class="container text-primary text-center my-5">
		Modifier "<c:out value="${ annonce.titre }" />"
	</h1>
	<c:url value="/mes-annonces/modifier" var="modif" />
	<form action="${modif}" method="POST">
		<div class=container>
			<div class="mb-3 row">

					<input id=id name=id type=hidden class="form-control" value="${ annonce.id }">
			</div>
			<div class="mb-3 row">
				<label for="titre" class="col-sm-2 col-form-label">Titre :</label>
				<div class="col-sm-10">
					<input id=titre name=titre type=text class="form-control" required
						autocomplete="off" value="${ annonce.titre }">
				</div>
			</div>
			<div class="mb-3 row">
				<label for="description" class="col-sm-2 col-form-label">Description
					:</label>
				<div class="col-sm-10">
					<textarea name="description" class="form-control" rows="10"
						cols="30"><c:out value="${ annonce.description }" /></textarea>
				</div>
			</div>
			<div class="mb-3 row">
				<label for="prix" class="col-sm-2 col-form-label">Prix :</label>
				<div class="col-sm-10">
					<input id=prix name=prix type=number class="form-control" required
						autocomplete="off" value="${ annonce.prix }">
				</div>
			</div>
			<div class="mb-3 row">
				<label for="ville" class="col-sm-2 col-form-label">Ville :</label>
				<div class="col-sm-10">
					<input id=ville name=ville class="form-control" type=text required
						autocomplete="off" value="${ annonce.ville }">
				</div>
			</div>

			<div class="mb-3 row">
				<div class="offset-sm-2 col-sm-10">
					<button class="btn btn-primary" type="submit">Enregistrer</button>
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