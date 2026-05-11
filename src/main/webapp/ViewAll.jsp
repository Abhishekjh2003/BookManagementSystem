<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" isELIgnored="false"%>

<%@page import="book.dto.Book"%>
<%@page import="java.util.List"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>All Books</title>

<style>
body {
	font-family: Arial, Helvetica, sans-serif;
	background: #f4f6f9;
}

.container {
	width: 70%;
	margin: 50px auto;
}

table {
	width: 100%;
	border-collapse: collapse;
	background: white;
	box-shadow: 0px 3px 10px rgba(0, 0, 0, 0.1);
}

th, td {
	padding: 12px;
	border-bottom: 1px solid #ddd;
	text-align: center;
}

th {
	background: #2c3e50;
	color: white;
}

.message {
	text-align: center;
	font-size: 20px;
	color: red;
	margin-top: 40px;
}
</style>

</head>
<body>

	<div class="container">

		<%
		List<Book> list = (List<Book>) request.getAttribute("allbook");

		if (list != null && !list.isEmpty()) {
		%>

		<h2>Book List</h2>

		<table>

			<tr>
				<th>ID</th>
				<th>Title</th>
				<th>Author</th>
				<th>Price</th>
				<th>Update</th>
				<th>Delete</th>
			</tr>

			<%
			for (Book b : list) {
			%>

			<tr>
				<td><%=b.getId()%></td>
				<td><%=b.getTitle()%></td>
				<td><%=b.getAuthor()%></td>
				<td>₹ <%=b.getPrice()%></td>
				<td> <a href="Update.jsp?id=<%=b.getId()%>&&title=<%=b.getTitle()%>&&author=<%=b.getAuthor()%>&&price=<%=b.getPrice()%>">Update</a></td>
				<td> <a href="did?id=<%=b.getId()%>">Delete</a></td>
			</tr>

			<%
			}
			%>

		</table>

		<%
		} else {
		%>

		<div class="message">No Books Present</div>

		<%
		}
		%>

	</div>

</body>
</html>