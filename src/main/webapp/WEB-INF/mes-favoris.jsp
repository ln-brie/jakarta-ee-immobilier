<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<%@ include file="partial/_links.jsp"%>
<title>Mes favoris</title>

</head>
<body>
	<%@ include file="partial/_menu.jsp"%>

	<h1 class="container text-primary text-center my-5">
		Mes favoris
	</h1>

	<div class="container my-5">
	<c:if test="${ favoris != null}">
			<c:forEach items="${ favoris }" var="f">
				<div class="row">
					<div class="col-3">
						<img alt="maison" src="https://cdn.pixabay.com/photo/2018/03/18/15/26/villa-3237114_960_720.jpg" class="img-thumbnail rounded">
					</div>
					<div class="col-6">
						<h2>
							<c:out value="${ f.annonce.titre }" />
						</h2>
						<p>
							<c:out value="${ f.annonce.description }" />
						</p>
						<p>
						<fmt:formatNumber value="${ f.annonce.prix }" type="currency"
   maxFractionDigits="2" currencySymbol="&euro;" />
						</p>
						<p>
						<c:url value="/remove-favori?idFavori=${ f.id }" var="fav"/>
							<a href="${ fav }" class="fs-6 text">Retirer des favoris</a>
						</p>

					</div>

				</div>

			</c:forEach>
</c:if>
	</div>
</body>
</html>