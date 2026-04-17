package dwsc.eureka.client.manage.feign.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import dwsc.eureka.client.manage.feign.service.MovieService;

@RestController
public class MovieController {

	@Autowired
	MovieService movieService;

	@GetMapping("/insert/{title}")
	public String insertMovie(@PathVariable String title) {
		return movieService.insertMovie(title);
	}
}
