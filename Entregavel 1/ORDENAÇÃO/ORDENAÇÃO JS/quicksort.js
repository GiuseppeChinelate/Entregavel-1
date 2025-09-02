function quickSort(arr) {
    if (arr.length <= 1) {
        return arr; 
    }

    const pivo = arr[Math.floor(arr.length / 2)]; 
    const menores = [];
    const maiores = [];
    const iguais = [];

    for (let i = 0; i < arr.length; i++) {
        if (arr[i] < pivo) {
            menores.push(arr[i]);
        } else if (arr[i] > pivo) {
            maiores.push(arr[i]);
        } else {
            iguais.push(arr[i]); 
        }
    }

    return [...quickSort(menores), ...iguais, ...quickSort(maiores)];
}

console.log("\n--- Ordenação (Quicksort) ---");
const arrayDesordenado = [9, 2, 5, 1, 7, 3, 8, 4, 6];
console.log(`Array desordenado: [${arrayDesordenado}]`);
console.log(`Array ordenado:    [${quickSort(arrayDesordenado)}]`); 

const arrayPequeno = [5, 2, 8, 1];
console.log(`Array desordenado: [${arrayPequeno}]`);
console.log(`Array ordenado:    [${quickSort(arrayPequeno)}]`); 