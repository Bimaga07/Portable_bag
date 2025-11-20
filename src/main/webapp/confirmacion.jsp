<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Confirmación - Portablebag</title>
    <style>
        body { font-family: Arial, sans-serif; background-color: #f4f4f4; display: flex; justify-content: center; align-items: center; height: 100vh; margin: 0; }
        .container { background-color: #fff; padding: 2rem; border-radius: 8px; box-shadow: 0 4px 8px rgba(0,0,0,0.1); width: 100%; max-width: 500px; text-align: center; }
        h1 { color: #28a745; }
        .detalle { background-color: #f9f9f9; padding: 1rem; margin-top: 1rem; text-align: left; border-radius: 4px;}
    </style>
</head>
<body>
    <div class="container">
        <h1>¡Solicitud Recibida!</h1>
        <p>Gracias, <strong><%= request.getAttribute("req_nombre") %></strong>.</p>
        <div class="detalle">
            <p><strong>ID:</strong> <%= request.getAttribute("req_idSolicitud") %></p>
            <p><strong>Maleta:</strong> <%= request.getAttribute("req_tipoMaleta") %></p>
            <p><strong>Detalle:</strong> <%= request.getAttribute("req_personalizacion") %></p>
        </div>
        <br>
        <a href="index.html">Volver</a>
    </div>
</body>
</html>