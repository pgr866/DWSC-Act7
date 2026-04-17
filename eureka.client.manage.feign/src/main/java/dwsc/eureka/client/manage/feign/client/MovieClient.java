package dwsc.eureka.client.manage.feign.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient("EUREKA.CLIENT.CHECK")
public interface MovieClient {
	@GetMapping("/validate/{title}")
	String validate(@PathVariable String title);
}
