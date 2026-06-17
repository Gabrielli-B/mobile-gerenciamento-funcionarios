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

$funcionario_id = $input["funcionario_id"];
$valor = $input["valor"];
$bonus = $input["bonus"];
$data_pagamento = $input["dataPagamento"];

$sql = "INSERT INTO salarios
(funcionario_id, valor, bonus, data_pagamento)
VALUES
('$funcionario_id','$valor','$bonus','$data_pagamento')";

mysqli_query($con,$sql);

echo json_encode([
    "mensagem"=>"Salário cadastrado"
]);