<!DOCTYPE html>
<html lang="pt-BR">
<head>
  <meta charset="UTF-8">
  <title>Cálculo de Média Semestral</title>
  <style>
    body {
      font-family: Arial, sans-serif;
      background-color: #f4f4f4;
      padding: 20px;
    }
    .container {
      background: #fff;
      padding: 20px;
      max-width: 400px;
      margin: auto;
      border-radius: 8px;
      box-shadow: 0 0 10px rgba(0,0,0,0.1);
    }
    input, button {
      width: 100%;
      padding: 10px;
      margin-top: 10px;
    }
    .resultado {
      margin-top: 15px;
      font-weight: bold;
    }
  </style>
</head>
<body>

<div class="container">
  <h2>Média Semestral</h2>

  <label>Nota 1:</label>
  <input type="number" id="nota1" step="0.1">

  <label>Nota 2:</label>
  <input type="number" id="nota2" step="0.1">

  <label>Nota 3:</label>
  <input type="number" id="nota3" step="0.1">

  <button onclick="calcularMedia()">Calcular</button>

  <div class="resultado" id="resultado"></div>
</div>

<script>
  function calcularMedia() {
    let n1 = parseFloat(document.getElementById('nota1').value);
    let n2 = parseFloat(document.getElementById('nota2').value);
    let n3 = parseFloat(document.getElementById('nota3').value);

    if (isNaN(n1) || isNaN(n2) || isNaN(n3)) {
      document.getElementById('resultado').innerText = "Preencha todas as notas!";
      return;
    }

    let media = (n1 + n2 + n3) / 3;
    let status = media >= 7 ? "Aprovado ✅" : "Reprovado ❌";

    document.getElementById('resultado').innerText =
      `Média: ${media.toFixed(2)} - ${status}`;
  }
</script>

</body>
</html>
