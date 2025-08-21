package com.exemplo;

import java.util.concurrent.atomic.AtomicInteger;

public class FakeConsumer implements Runnable {
	private FakeKafkaBroker broker;
	private AtomicInteger processedCount;

	public FakeConsumer(FakeKafkaBroker broker, AtomicInteger processedCount) {
		this.broker = broker;
		this.processedCount = processedCount;
	}

	@Override
	public void run() {
		while (true) {
			String msg = broker.consume();

			if (msg != null) {
				try {
					Thread.sleep(100);
				} catch (InterruptedException e) {
				}
				processedCount.incrementAndGet();
				System.out.println("Processando: " + msg);
			}
		}
	}
}
