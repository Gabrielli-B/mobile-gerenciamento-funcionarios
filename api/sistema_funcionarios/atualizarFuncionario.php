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

$id = $input["id"];
$nome = $input["nome"];
$idade = $input["idade"];
$cargo = $input["cargo"];
$telefone = $input["telefone"];

$sql = "UPDATE funcionarios
SET
nome='$nome',
idade='$idade',
cargo='$cargo',
telefone='$telefone'
WHERE id='$id'";

mysqli_query($con,$sql);

echo json_encode([
    "mensagem"=>"Atualizado"
]);