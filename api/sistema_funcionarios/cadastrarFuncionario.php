<?php

header('Content-Type: application/json');

$con = mysqli_connect(
    "localhost",
    "root",
    "",
    "sistema_funcionarios"
);

$input = json_decode(
    file_get_contents("php://input"),
    true
);

$nome = $input["nome"];
$idade = $input["idade"];
$cargo = $input["cargo"];
$telefone = $input["telefone"];

$sql = "INSERT INTO funcionarios
(nome, idade, cargo, telefone)
VALUES
('$nome','$idade','$cargo','$telefone')";

if(mysqli_query($con,$sql)){

    echo json_encode([
        "mensagem"=>"Funcionário cadastrado"
    ]);

}else{

    http_response_code(500);

    echo json_encode([
        "erro"=>"Erro ao salvar"
    ]);
}