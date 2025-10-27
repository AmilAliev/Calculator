package com.app.calculator.model;

public enum Operation {
    ADD {
        @Override
        public double apply(long a, long b) {
            return a + b;
        }
    },
    SUBTRACT {
        @Override
        public double apply(long a, long b) {
            return a - b;
        }
    },
    MULTIPLY {
        @Override
        public double apply(long a, long b) {
            return a * b;
        }
    },
    DIVIDE {
        @Override
        public double apply(long a, long b) {
            if (b == 0) throw new IllegalArgumentException("Cannot divide by zero");
            return (double) a / b;
        }
    };

    public abstract double apply(long a, long b);
}
