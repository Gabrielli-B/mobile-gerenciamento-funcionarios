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
$valor = $input["valor"];
$bonus = $input["bonus"];
$dataPagamento = $input["dataPagamento"];

$sql = "
UPDATE salarios
SET
valor='$valor',
bonus='$bonus',
data_pagamento='$dataPagamento'
WHERE id='$id'
";

mysqli_query($con,$sql);

echo json_encode([
    "mensagem"=>"Salário atualizado"
]);