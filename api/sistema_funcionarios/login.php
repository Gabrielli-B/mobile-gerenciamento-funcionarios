<?php

header('Content-Type: application/json');

$con = mysqli_connect(
    "localhost",
    "root",
    "",
    "sistema_funcionarios"
);

$input = json_decode(file_get_contents("php://input"), true);

$email = $input["email"];
$senha = $input["senha"];

$sql = "SELECT * FROM usuarios
WHERE email='$email'
AND senha='$senha'";

$result = mysqli_query($con,$sql);

if(mysqli_num_rows($result) > 0){

    $usuario = mysqli_fetch_assoc($result);

    echo json_encode($usuario);

}else{

    http_response_code(401);

    echo json_encode([
        "erro"=>"Login inválido"
    ]);

}

?>