<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!doctype html>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html lang="en">

<head>
<title>Lugares Mu bonicos</title>
<!-- Required meta tags -->
<meta charset="utf-8" />
<meta name="viewport"
	content="width=device-width, initial-scale=1, shrink-to-fit=no" />

<!-- Bootstrap CSS v5.2.1 -->
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
	rel="stylesheet"
	integrity="sha384-T3c6CoIi6uLrA9TneNEoa7RxnatzjcDSCmG1MXxSR1GAsXEV/Dwwykc2MPK8M2HN"
	crossorigin="anonymous" />
<link rel="stylesheet"
	href="https://maxcdn.bootstrapcdn.com/font-awesome/4.7.0/css/font-awesome.min.css">
<link rel="stylesheet" href="./style.css" />
</head>

<body>
	<div class="container shadow p-0">
		<header>
			<div
				class="row m-0 justify-content-between align-items-center py-3 bg-secondary bg-opacity-50">
				<div class="col-lg-6">
					<a href="Controller?op=inicio"> <img src="./img/logo.png"
						alt="" width="120px">
					</a>
				</div>
				<div class="col-lg-6 text-end">
					<c:choose>
						<c:when test="${mostrarFav}">
							<a href="Controller?op=fav"> <i
								class="fa btn fa-heart text-danger fs-2 text-decoration-none"
								aria-hidden="true"></i>

							</a>
						</c:when>

						<c:otherwise>
							<a href="Controller?op=fav"> <i
								class="fa btn fa-heart text-secondary fs-2 text-decoration-none"
								aria-hidden="true"></i>

							</a>
						</c:otherwise>
					</c:choose>
				</div>
			</div>

		</header>
		<main>
			<section class="video text-center">
				<video width="100%" height="auto" controls>
					<source src="./img/video.mp4" type="video/mp4">
					Your browser does not support the video tag.
				</video>
				<i
					class="fa text-white fa-play position-absolute top-50 start-50 translate-middle p-4 bg-black bg-opacity-50 rounded-circle"
					aria-hidden="true"></i>
			</section>


			<section class="comunidadesAutonomas">
				<div class="row m-0 p-4">
					<div class="col-lg-8 p-0 m-0 bg-black">
						<img src="./img/molinos.jpg" class="img-fluid" width="100%" alt="">
					</div>

					<div
						class="col-lg-4 p-0 m-0 justify-content-between d-flex flex-column fondoColorCMM">
						<div class="row m-0  bg">
							<c:forEach items="${provincias}" var="provincia">
								<a
									href="Controller?op=provincia&provinciaPulsada=${provincia.id}"
									class="w-100 text-decoration-none text-white p-0 m-0">
									<div class="col-12 p-4 text-white btn text-start m-0">
										<h2>${provincia.nombre}</h2>
									</div>
							</c:forEach>
							</a>
						</div>
					</div>
				</div>
			</section>

			<section class="categorias border-bottom border-1">
				<div class="row m-0 p-3">
					<c:forEach items="${categorias}" var="categoria">
						<div class="col-lg-6 pb-1">
							<a
								href="Controller?op=categoria&categoriaPulsada=${categoria.id}">
								<div class="card bg-dark text-white">
									<img class="card-img" src="${categoria.imagen}" alt="Title" />
									<div class="card-img-overlay text-center text-white btn">
										<h4 class="card-title fondoColorCMM fondoCMM-Opacity50 p-3">${categoria.nombre}</h4>
									</div>
								</div>
							</a>
						</div>
					</c:forEach>
				</div>
			</section>

			<section class="lugares">
				<div class="row m-0 justify-content-center">
					<c:forEach items="${lugares}" var="lugar">
						<div class="col-lg-3 d-flex p-4">
							<div class="card p-0 m-0 border-0 bg-black bg-opacity-75 h-100">
								<h4 class="p-1 text-white">${lugar.nombre}</h4>
								<img src="${lugar.imagen}" class="w-100 img-fluid h-100 w-100"
									alt="">

								<c:choose>
									<c:when test="${lugar.fav == 1}">
										<a href="Controller?op=quitarFav&lugarID=${lugar.id}"> <i
											class="fa fa-heart position-absolute end-0 bottom-0 fs-3 text-danger p-3 m-2 bg-white bg-opacity-50 rounded rounded-pill"
											aria-hidden="true"> </i>
									</c:when>

									<c:otherwise>
										<a href="Controller?op=agregarFav&lugarID=${lugar.id}"> <i
											class="fa fa-heart position-absolute end-0 bottom-0 fs-3 text-secondary p-3 m-2 bg-white bg-opacity-50 rounded rounded-pill"
											aria-hidden="true"> </i>
									</c:otherwise>
								</c:choose>
								</a>
							</div>
						</div>
					</c:forEach>
				</div>
			</section>
		</main>
		<footer>
			<section
				class="text-center text-white fs-5 p-3 fondoColorCMM d-flex flex-row justify-content-center align-items-center gap-2">
				<p class="m-0 p-0">© 2024 Lugares Mu bonicos</p>
				<i class="fa fa-instagram" aria-hidden="true"></i> <i
					class="fa fa-facebook" aria-hidden="true"></i> <i
					class="fa fa-twitter" aria-hidden="true"></i>
			</section>
		</footer>
	</div>

	<style>
.textoColorCMM {
	color: #e51b4d;
}

.fondoColorCMM {
	background-color: #e51b4d;
}

.fondoCMM-Opacity50 {
	background-color: rgba(229, 27, 77, 0.75);
}
</style>





	<!-- Bootstrap JavaScript Libraries -->
	<script
		src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.11.8/dist/umd/popper.min.js"
		integrity="sha384-I7E8VVD/ismYTF4hNIPjVp/Zjvgyol6VFvRkX/vR+Vc4jQkC+hVqc2pM8ODewa9r"
		crossorigin="anonymous"></script>

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.min.js"
		integrity="sha384-BBtl+eGJRgqQAUMxJ7pMwbEyER4l1g+O15P+16Ep7Q9Q+zqX6gSbd85u4mG4QzX+"
		crossorigin="anonymous"></script>
</body>

</html>