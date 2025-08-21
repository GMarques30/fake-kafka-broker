package com.exemplo;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class FakeKafkaBroker {
	private BlockingQueue<String> queue = new LinkedBlockingQueue<>();

	public void send(String message) {
		try {
			queue.put(message);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}

	public String consume() {
		try {
			return queue.take();
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			return null;
		}
	}

	public int getQueueSize() {
		return queue.size();
	}
}
