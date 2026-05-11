<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Book Management</title>

<style>

body{
    font-family: Arial, Helvetica, sans-serif;
    background-color:#f4f6f9;
    display:flex;
    justify-content:center;
    align-items:center;
    height:100vh;
}

.container{
    text-align:center;
    background:white;
    padding:40px;
    border-radius:10px;
    box-shadow:0px 4px 15px rgba(0,0,0,0.2);
}

h2{
    margin-bottom:30px;
    color:#333;
}

button{
    width:220px;
    padding:12px;
    margin:10px;
    border:none;
    border-radius:6px;
    background-color:#007BFF;
    cursor:pointer;
}

button:hover{
    background-color:#0056b3;
}

button a{
    text-decoration:none;
    color:white;
    font-size:15px;
    font-weight:bold;
    display:block;
}

</style>
</head>

<body>

<div class="container">

<h2>Welcome to Book Management</h2>

<button><a href="Addbook.jsp">Add Book</a></button><br>

<button><a href="fetchById.jsp">Fetch Book By ID</a></button><br>

<button><a href="DeleteById.jsp">Delete Book By ID</a></button><br>

<button><a href="fall">Fetch All Books</a></button><br>

<button><a href="dall">Delete All Books</a></button>

</div>

</body>
</html>