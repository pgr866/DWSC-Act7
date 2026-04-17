package dwsc.eureka.client.manage.feign.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import dwsc.eureka.client.manage.feign.client.MovieClient;

@Service
public class MovieServiceImpl implements MovieService {

	@Autowired
	MovieClient movieClient;

	@Override
	public String insertMovie(String title) {
		try {
			String response = movieClient.validate(title);
			if (response != null && response.startsWith("YES")) {
				return "SUCCESS: The movie '" + title + "' can be inserted. [" + response + "]";
			} else {
				return "FAILURE: The movie '" + title + "' cannot be inserted. [" + response + "]";
			}
		} catch (Exception e) {
			return "CRITICAL ERROR: No validation services available in Eureka.";
		}
	}
}
