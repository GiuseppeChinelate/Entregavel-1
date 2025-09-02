function mdc(a, b) {
    while (b !== 0) {
        let temp = b;
        b = a % b;
        a = temp;
    }
    return a;
}

console.log("\n--- Máximo Divisor Comum (MDC) ---");
console.log(`MDC de (48, 18): ${mdc(48, 18)}`);
console.log(`MDC de (101, 103): ${mdc(101, 103)}`);