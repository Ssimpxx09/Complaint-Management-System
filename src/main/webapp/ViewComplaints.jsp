<%@ page import="java.sql.*" %>
<%@ page import="java.util.*" %>

<html>
<head>
    <title>View Complaints</title>
    <style>
        body {
            font-family: Arial;
            background-color: #f2f2f2;
        }
        h2 {
            text-align: center;
        }
        table {
            margin: auto;
            border-collapse: collapse;
            width: 80%;
            background: white;
        }
        th, td {
            padding: 10px;
            border: 1px solid black;
            text-align: center;
        }
        th {
            background-color: #4CAF50;
            color: white;
        }
    </style>
</head>
<body>

<h2>All Complaints</h2>

<table>
<tr>
    <th>Category</th>
    <th>Description</th>
    <th>Action</th>
    <th>Status</th>
</tr>

<%
Connection con = null;
PreparedStatement ps = null;
ResultSet rs = null;

try {
    Class.forName("com.mysql.cj.jdbc.Driver");
    con = DriverManager.getConnection(
        "jdbc:mysql://localhost:3306/complaint_db", "root", "root123");

    String query = "SELECT * FROM complaints";
    ps = con.prepareStatement(query);
    rs = ps.executeQuery();

    while(rs.next()) {
%>

<tr>
    <td><%= rs.getString("category") %></td>
    <td><%= rs.getString("description") %></td>
    <td><a href="DeleteServlet?id=<%= rs.getInt("id") %>">Delete</a></td>
    <td><%= rs.getString("status") %></td>
</tr>

<%
    }
} catch(Exception e) {
    out.println(e);
}
%>

</table>

</body>
</html>