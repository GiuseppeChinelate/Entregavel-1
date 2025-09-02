function fibonacci(n) {
    if (n <= 0) {
        return [];
    } else if (n === 1) {
        return [0];
    }

    let sequencia = [0, 1];
    while (sequencia.length < n) {
        let proximoTermo = sequencia[sequencia.length - 1] + sequencia[sequencia.length - 2];
        sequencia.push(proximoTermo);
    }
    return sequencia; 
}

console.log("\n--- Fibonacci ---");
console.log(`Sequência Fibonacci até N=5: ${fibonacci(5)}`);
console.log(`Sequência Fibonacci até N=8: ${fibonacci(8)}`); 