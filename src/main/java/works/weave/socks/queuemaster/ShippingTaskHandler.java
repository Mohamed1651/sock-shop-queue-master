package works.weave.socks.queuemaster;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import works.weave.socks.shipping.entities.Shipment;

@Component
public class ShippingTaskHandler {
	private final DockerSpawner docker;
	private final Logger logger = LoggerFactory.getLogger(this.getClass());
	@Autowired
	public ShippingTaskHandler(DockerSpawner docker) {
		this.docker = docker;
	}

	public void handleMessage(Shipment shipment) {
		logger.info("Received shipment task: " + shipment.getName());
		//docker.init();
		//docker.spawn();
	}
}
