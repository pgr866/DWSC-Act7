package dwsc.eureka.client.check.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import java.util.Map;

@RestController
public class MovieCheckController {

	@Value("${tmdb-api-key}")
    private String apiKey;

	private final String API_BASE_URL = "https://api.themoviedb.org/3/search/movie";

	@GetMapping("/validate/{title}")
	public String validateMovie(@PathVariable String title) {
		RestTemplate restTemplate = new RestTemplate();
		String url = API_BASE_URL + "?api_key=" + apiKey + "&query=" + title;
		try {
			Map<?, ?> response = restTemplate.getForObject(url, Map.class);
			if (response != null && response.get("total_results") != null && (int)response.get("total_results") > 0) {
				return "YES (Validated by TMDb)";
			} else {
				return "NO (Not found in TMDb)";
			}
		} catch (Exception e) {
			return "ERROR calling TMDb";
		}
	}
}
