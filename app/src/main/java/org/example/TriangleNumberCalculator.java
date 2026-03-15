package org.example;

public class TriangleNumberCalculator {
    // Recursive triangular number: T(n) = n + T(n-1)
    public int value(int n) {
        if (n <= 1) {
            return n;
        }
        return n + value(n - 1);
    }

    // Add two triangular numbers
    public int add(int n, int m) {
        return value(n) + value(m);
    }

    // Subtract two triangular numbers
    public int subtract(int n, int m) {
        return value(n) - value(m);
    }

    // Add-on: multiply two triangular numbers
    public int multiply(int n, int m) {
        return value(n) * value(m);
    }

    // Add-on: divide two triangular numbers
    public double divide(int n, int m) {
        if (m == 0) {
            throw new ArithmeticException("Division by zero");
        }
        return (double) value(n) / value(m);
    }
}