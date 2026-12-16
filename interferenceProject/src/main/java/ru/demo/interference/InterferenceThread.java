package ru.demo.interference;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Класс для инкрементирования общей переменной
 */

public class InterferenceThread extends Thread {
    private final InterferenceExample checker;
    private static final AtomicInteger i = new AtomicInteger();

    InterferenceThread(InterferenceExample checker) {
        this.checker = checker;
    }

    private void increment() {
        i.incrementAndGet();
    }

    int getI() {
        return i.get();
    }

    public void run() {
        while (!checker.stop()) {
            increment();
        }
    }
}