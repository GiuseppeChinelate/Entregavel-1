function somatorio(numeros) {
    let soma = 0;
    for (let i = 0; i < numeros.length; i++) {
        soma += numeros[i]; 
    }
    return soma;
}

console.log("\n--- Somatório ---");
const meuArray = [1, 2, 3, 4, 5];
console.log(`Somatório de [${meuArray}] é: ${somatorio(meuArray)}`); 
const outroArray = [10, 20, 30];
console.log(`Somatório de [${outroArray}] é: ${somatorio(outroArray)}`); 