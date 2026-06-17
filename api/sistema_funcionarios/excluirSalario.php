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

$sql = "DELETE FROM salarios WHERE id = '$id'";

mysqli_query($con, $sql);

echo json_encode([
    "mensagem" => "Salário excluído"
]);