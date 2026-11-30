package org.example;

@FunctionalInterface
interface MyChecker<T, U> {
    boolean check(T t, U u);
}

@FunctionalInterface
interface MyTransformer<T, R> {
    R transform(T t);
}