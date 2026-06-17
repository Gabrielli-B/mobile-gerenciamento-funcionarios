<?php

header('Content-Type: application/json');

$con = mysqli_connect(
    "localhost",
    "root",
    "",
    "sistema_funcionarios"
);

$sql = "SELECT * FROM funcionarios";

$result = mysqli_query($con,$sql);

$funcionarios = [];

while($row = mysqli_fetch_assoc($result)){
    $funcionarios[] = $row;
}

echo json_encode($funcionarios);