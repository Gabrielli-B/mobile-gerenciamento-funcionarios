<?php

header('Content-Type: application/json');

$con = mysqli_connect(
    "localhost",
    "root",
    "",
    "sistema_funcionarios"
);

$sql = "
SELECT
s.id,
s.funcionario_id,
f.nome as nomeFuncionario,
s.valor,
s.bonus,
s.data_pagamento as dataPagamento

FROM salarios s

INNER JOIN funcionarios f
ON s.funcionario_id = f.id
";

$result = mysqli_query($con,$sql);

$salarios = [];

while($row = mysqli_fetch_assoc($result)){
    $salarios[] = $row;
}

echo json_encode($salarios);