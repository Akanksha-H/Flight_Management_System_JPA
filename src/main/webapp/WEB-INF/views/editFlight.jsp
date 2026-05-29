<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Edit Flight</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">

<link rel="stylesheet" href="/css/style.css">

</head>

<body>

	<div class="container mt-5">

		<div class="card shadow-lg">

			<div class="card-header bg-warning">

				<h3>Edit Flight</h3>

			</div>

			<div class="card-body">

				<form:form action="/updateFlight" method="post"
					modelAttribute="flight">

					<div class="mb-3">

						<label class="form-label"> Flight ID </label>

						<form:input path="id" readonly="true" class="form-control" />

					</div>

					<div class="mb-3">

						<label class="form-label"> Flight Name </label>

						<form:input path="flightName" class="form-control" />

					</div>

					<div class="mb-3">

						<label class="form-label"> Source </label>

						<form:input path="source" class="form-control" />

					</div>

					<div class="mb-3">

						<label class="form-label"> Destination </label>

						<form:input path="destination" class="form-control" />

					</div>

					<div class="mb-3">

						<label class="form-label"> Price </label>

						<form:input path="price" class="form-control" />

					</div>

					<button class="btn btn-warning">Update Flight</button>

					<a href="/viewFlights" class="btn btn-secondary"> Back </a>

				</form:form>

			</div>

		</div>

	</div>

</body>
</html>
