package com.exemplo;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicInteger;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;

import org.primefaces.model.file.UploadedFile;

@ManagedBean
@ViewScoped
public class FileUploadBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -4011294555690368679L;

	private UploadedFile file;
	private FakeKafkaBroker broker;
	private FakeProducer producer;
	private AtomicInteger processedCount = new AtomicInteger(0);

	public FileUploadBean() {
		broker = new FakeKafkaBroker();
		producer = new FakeProducer(broker);

		new Thread(new FakeConsumer(broker, processedCount)).start();
	}

	public void upload() {
		try (BufferedReader reader = new BufferedReader(new InputStreamReader(file.getInputStream()))) {
			String line;
			while ((line = reader.readLine()) != null) {
				producer.send(line);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public int getProcessedCount() {
		return processedCount.get();
	}

	public UploadedFile getFile() {
		return file;
	}

	public void setFile(UploadedFile file) {
		this.file = file;
	}

}
