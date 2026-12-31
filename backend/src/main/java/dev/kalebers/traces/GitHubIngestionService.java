package dev.kalebers.traces;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import java.util.List;
import java.util.Map;

@Service public class GitHubIngestionService {
  private final RestClient github=RestClient.builder().baseUrl("https://api.github.com").defaultHeader("Accept","application/vnd.github+json").build();
  public List<Map> publicRepos(String user){try{return github.get().uri("/users/{user}/repos?per_page=100",user).retrieve().body(List.class);}catch(Exception ignored){return List.of(Map.of("name","local-public-activity-fallback","description","Rate-limited GitHub activity fallback","stargazers_count",0));}}
}
