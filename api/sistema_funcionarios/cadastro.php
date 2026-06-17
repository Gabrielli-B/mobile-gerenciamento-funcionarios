<?php

header('Content-Type: application/json');

$con = mysqli_connect(
    "localhost",
    "root",
    "",
    "sistema_funcionarios"
);

$input = json_decode(file_get_contents("php://input"), true);

$nome = $input["nome"];
$email = $input["email"];
$senha = $input["senha"];

$sql = "INSERT INTO usuarios(nome,email,senha)
VALUES('$nome','$email','$senha')";

if(mysqli_query($con,$sql)){
    echo json_encode(["sucesso"=>true]);
}else{
    echo json_encode(["sucesso"=>false]);
}

?>