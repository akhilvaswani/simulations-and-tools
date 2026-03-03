# Recursive Methods

Two programs demonstrating recursion.

**SumArray** — recursively adds up array elements. Base case is `n == 0` returning 0, then builds up with `arr[n-1] + sumArray(arr, n-1)`.

**PrintDigits** — prints each digit of an integer by using `n % 10` (last digit) and `n / 10` (rest). Prints digits in reverse order.

### How to run
```bash
javac SumArray.java
java SumArray
```

### Concepts
Recursion, base cases, modulus for digit extraction, recursive array processing
