function ehPrimo(numero) {
    if (numero <= 1) { 
        return false;
    }
    for (let i = 2; i <= Math.sqrt(numero); i++) {
        if (numero % i === 0) {
            return false;
        }
    }
    return true; 
}

console.log("--- Número é Primo ---");
console.log(`O número 7 é primo? ${ehPrimo(7)}`);  
console.log(`O número 10 é primo? ${ehPrimo(10)}`); 
console.log(`O número 2 é primo? ${ehPrimo(2)}`);   
console.log(`O número 1 é primo? ${ehPrimo(1)}`);   