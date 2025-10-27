<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<%@ include file="partial/_links.jsp"%>
<title>Accueil</title>

</head>
<body>
	<%@ include file="partial/_menu.jsp"%>

	<h1 class="container text-primary text-center my-5">
		Bonjour
		<c:out value="${ sessionScope.utilisateur.prenom }" />
	</h1>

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
							<c:if test="${ !fn:contains(favoris, a) }">
								<c:url value="/add-favori?idAnnonce=${ a.id }" var="fav" />
								<a href="${ fav }" class="fs-6 text"><i
									class="fa-regular fa-star"></i></a>
							</c:if>
							<c:if test="${ fn:contains(favoris, a) }">
								<c:forEach items="${ favoris }" var="f">
									<c:if test="${f.annonce.id == a.id}">
										<c:url value="/remove-favori?idFavori=${ f.id }" var="remfav" />
										<a href="${ remfav }" class="fs-6 text"><i class="fa-solid fa-star"></i></a>
									</c:if>
								</c:forEach>
							</c:if>
						</p>

					</div>

				</div>

			</c:forEach>
		</c:if>
	</div>
</body>
</html>