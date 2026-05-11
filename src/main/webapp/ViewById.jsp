<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" isELIgnored="false"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Book Details</title>

<style>
body{
    font-family: Arial, Helvetica, sans-serif;
    background-color:#f4f6f9;
    margin:0;
    padding:0;
}

.container{
    width:40%;
    margin:80px auto;
}

.card{
    background:white;
    padding:30px;
    border-radius:10px;
    box-shadow:0px 4px 15px rgba(0,0,0,0.15);
}

.card h2{
    text-align:center;
    color:#333;
    margin-bottom:25px;
}

table{
    width:100%;
    border-collapse:collapse;
}

td{
    padding:12px;
    border-bottom:1px solid #ddd;
}

.label{
    font-weight:bold;
    color:#555;
    width:40%;
}

.value{
    color:#222;
}
</style>

</head>
<body>

<%
Object data = request.getAttribute("data");
%>

<% if(data==null) { %>

<p>No data found on this id</p>

<% } else { %>

<div class="container">
    <div class="card">

        <h2>Book Information</h2>

        <table>

            <tr>
                <td class="label">Book ID</td>
                <td class="value">${data.id}</td>
            </tr>

            <tr>
                <td class="label">Title</td>
                <td class="value">${data.title}</td>
            </tr>

            <tr>
                <td class="label">Author</td>
                <td class="value">${data.author}</td>
            </tr>

            <tr>
                <td class="label">Price</td>
                <td class="value">₹ ${data.price}</td>
            </tr>

        </table>

    </div>
</div>

<% } %>

</body>
</html>