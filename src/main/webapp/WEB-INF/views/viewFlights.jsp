<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>View Flights</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link class="sub-stylesheet" rel="stylesheet" href="/css/style.css">
</head>
<body>

    <!-- 1. Navigation Bar Stays Fixed on Top -->
    <nav class="navbar navbar-expand-lg navbar-dark bg-primary">
        <div class="container">
            <a class="navbar-brand" href="/"> ✈ Flight Management System </a>
        </div>
    </nav>

    <!-- 2. Main Structured Container Body -->
    <div class="container mt-5">

        <div class="d-flex justify-content-between align-items-center mb-4">
            <h2 class="text-primary m-0">Available Flights</h2>
            <a href="/addFlight" class="btn btn-success"> Add Flight </a>
        </div>

        <!-- 3. Search and Filter Dashboard Placed inline -->
        <div class="card bg-light p-4 mb-4 shadow-sm">
            <h5 class="text-secondary mb-3">🔍 Search & Filter Flights</h5>
            <div class="row g-3">
                
                <!-- Search by Name -->
                <div class="col-md-3">
                    <form action="/searchByName" method="get" class="d-flex">
                        <input type="text" name="name" class="form-control me-2" placeholder="Flight Name...">
                        <button class="btn btn-outline-primary btn-sm" type="submit">Search</button>
                    </form>
                </div>
                
                <!-- Filter by Source -->
                <div class="col-md-3">
                    <form action="/searchBySource" method="get" class="d-flex">
                        <input type="text" name="source" class="form-control me-2" placeholder="Source City...">
                        <button class="btn btn-outline-primary btn-sm" type="submit">Filter</button>
                    </form>
                </div>

                <!-- Filter by Destination -->
                <div class="col-md-3">
                    <form action="/searchByDestination" method="get" class="d-flex">
                        <input type="text" name="destination" class="form-control me-2" placeholder="Destination...">
                        <button class="btn btn-outline-primary btn-sm" type="submit">Filter</button>
                    </form>
                </div>

                <!-- Sort by Price -->
                <div class="col-md-3 d-flex justify-content-between align-items-center">
                    <span class="text-muted small me-2 text-nowrap">Sort Price:</span>
                    <form action="/sortByPrice" method="get" class="w-100 d-flex">
                        <input type="number" name="price" class="form-control me-2" placeholder="Exact Price..." required step="any">
                        <select name="sort" class="form-select btn-sm" onchange="this.form.submit()">
                            <option value="">Choose...</option>
                            <option value="asc">Low to High</option>
                            <option value="desc">High to Low</option>
                        </select>
                    </form>
                </div>
            </div>
            
            <!-- Reset Filter Link -->
            <div class="mt-2 text-end">
                <a href="/viewFlights" class="btn btn-link btn-sm text-decoration-none p-0">↩ Clear Filters / View All</a>
            </div>
        </div>

        <!-- 4. Main Data Grid Presentation Layout Table -->
        <div class="card shadow-lg">
            <div class="card-body p-0">
                <table class="table table-bordered table-striped table-hover m-0">
                    <thead class="table-primary">
                        <tr>
                            <th>ID</th>
                            <th>Flight Name</th>
                            <th>Source</th>
                            <th>Destination</th>
                            <th>Price</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${flights}" var="flight">
                            <tr>
                                <td>${flight.id}</td>
                                <td>${flight.flightName}</td>
                                <td>${flight.source}</td>
                                <td>${flight.destination}</td>
                                <td>₹${flight.price}</td>
                                <td>
                                    <a href="/editFlight/${flight.id}" class="btn btn-warning btn-sm"> Edit </a> 
                                    <a href="/deleteFlight/${flight.id}" class="btn btn-danger btn-sm"
                                       onclick="return confirm('Are you sure you want to delete this flight?');"> Delete </a>
                                </td>
                            </tr>
                        </c:forEach>
                        <!-- Fallback template layer shown when queries return zero items -->
                        <c:if test="${empty flights}">
                            <tr>
                                <td colspan="6" class="text-center text-muted py-4">No matching flights found in our database system.</td>
                            </tr>
                        </c:if>
                    </tbody>
                </table>
            </div>
        </div>

    </div>

</body>
</html>
