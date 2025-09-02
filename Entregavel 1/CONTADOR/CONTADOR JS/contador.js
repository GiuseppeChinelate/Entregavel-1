function contarNoIntervalo(conjuntoDados, limiteSuperiorN) {
    if (conjuntoDados.length === 0) {
        return 0;
    }

    const primeiroDado = conjuntoDados[0];
    let contador = 0;

    const inicioIntervalo = Math.min(primeiroDado, limiteSuperiorN);
    const fimIntervalo = Math.max(primeiroDado, limiteSuperiorN);

    for (let i = 0; i < conjuntoDados.length; i++) {
        const valorAtual = conjuntoDados[i];
        if (valorAtual >= inicioIntervalo && valorAtual <= fimIntervalo) {
            contador++;
        }
    }
    return contador;
}

console.log("\n--- Contagem no Intervalo Específico ---");
const dados1 = [10, 2, 15, 7, 10, 30, 5, 20];
const n1 = 20; 
console.log(`Conjunto: [${dados1}], Primeiro dado: ${dados1[0]}, Limite N: ${n1}`);
console.log(`Contagem entre ${dados1[0]} e ${n1}: ${contarNoIntervalo(dados1, n1)}`); 

const dados2 = [5, 1, 3, 6, 8, 2];
const n2 = 4; 
console.log(`Conjunto: [${dados2}], Primeiro dado: ${dados2[0]}, Limite N: ${n2}`);
console.log(`Contagem entre ${dados2[0]} e ${n2}: ${contarNoIntervalo(dados2, n2)}`); 

const dados3 = [20, 5, 10, 25, 18, 3];
const n3 = 10;
console.log(`Conjunto: [${dados3}], Primeiro dado: ${dados3[0]}, Limite N: ${n3}`);
console.log(`Contagem entre ${dados3[0]} e ${n3}: ${contarNoIntervalo(dados3, n3)}`); 