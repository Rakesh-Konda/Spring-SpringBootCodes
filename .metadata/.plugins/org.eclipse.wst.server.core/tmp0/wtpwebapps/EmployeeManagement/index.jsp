<html>
<head>
	<title>Login Page</title>
</head>	

<body>
	
<h2 style="text-align: center; color: blue;">A normal Login page</h2>
<hr/>
<marquee>Rakesh is a Backend developer</marquee>
<hr/>

<form action="ftp/login" method="post">
	<h1>Login</h1>
	
	<label for="username">Username: </label>
	<input type="text" name="username" placeholder="Enter your username" /> <br/><br/>
	
	<label for="password">Password: </label>
	<input type="password" name="password" placeholder="Enter your password" /> <br/><br/>
	
	<input  type="submit" value="Login">
	
	<p>Are you a new user ? pls <a href="ftp/signup">Singup</a>  here</p>
	
</form>

</body>
</html>
