package works.weave.socks.queuemaster;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import works.weave.socks.shipping.entities.Shipment;

@Component
public class ShippingTaskHandler {
	private final DockerSpawner docker;
	@Autowired
	public ShippingTaskHandler(DockerSpawner docker) {
		this.docker = docker;
	}

	public void handleMessage(Shipment shipment) {
		System.out.println("Received shipment task: " + shipment.getName());
		//docker.init();
		//docker.spawn();
	}
}
