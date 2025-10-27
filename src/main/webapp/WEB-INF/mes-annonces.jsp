<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<%@ include file="partial/_links.jsp"%>
<title>Mes annonces</title>

</head>
<body>
	<%@ include file="partial/_menu.jsp"%>

	<h1 class="container text-primary text-center my-5">Mes annonces</h1>
	<div class="container my-5">
		<c:if test="${ annonces != null}">
			<c:forEach items="${ annonces }" var="a">
				<div class="row">
					<div class="col-3">
						<img alt="maison"
							src="https://cdn.pixabay.com/photo/2018/03/18/15/26/villa-3237114_960_720.jpg"
							class="img-thumbnail rounded">
					</div>
					<div class="col-6">
						<h2>
							<c:out value="${ a.titre } - ${ a.ville }" />
						</h2>
						<p>
							<c:out value="${ a.description }" />
						</p>
						<p>
							<fmt:formatNumber value="${ a.prix }" type="currency"
								maxFractionDigits="2" currencySymbol="&euro;" />
						</p>
						<p>
							<c:url value="/mes-annonces/modifier?idAnnonce=${ a.id }"
								var="modifier" />
							<a href="${ modifier }" class="fs-6 text">Modifer</a>
						</p>
						<p>
							<c:url value="/mes-annonces/supprimer?idAnnonce=${ a.id }"
								var="supprimer" />
							<a href="${ supprimer }" class="fs-6 text">Supprimer</a>
						</p>

					</div>

				</div>

			</c:forEach>
		</c:if>
	</div>
	<div class="container my-5">

		<h2>Ajouter une annonce</h2>
		<c:url value="/mes-annonces/ajouter" var="ajouter" />
		<form action="${ ajouter }" method="POST">
			<div class=container>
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
						<textarea name="description" class="form-control" rows="5"
							cols="30" autocomplete="off"><c:out
								value="${ annonce.description }" /></textarea>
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
	</div>
</body>
</html>