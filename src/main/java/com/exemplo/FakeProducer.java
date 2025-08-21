package com.exemplo;

public class FakeProducer {
	private FakeKafkaBroker broker;

	public FakeProducer(FakeKafkaBroker broker) {
		this.broker = broker;
	}

	public void send(String message) {
		broker.send(message);
	}
}
