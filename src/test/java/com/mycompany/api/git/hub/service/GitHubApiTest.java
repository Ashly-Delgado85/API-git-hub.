package com.mycompany.api.git.hub.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mycompany.api.git.hub.domain.User;
import com.mycompany.api.git.hub.domain.Repo;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GitHubApiTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    public void testParseUserJson() throws Exception {
        String json = """
        {
          "login": "ashlydelgado",
          "name": "Ashly Delgado",
          "bio": "Desarrolladora Java",
          "followers": 10,
          "following": 5
        }
        """;

        User user = mapper.readValue(json, User.class);

        assertEquals("ashlydelgado", user.getLogin());
        assertEquals("Ashly Delgado", user.getName());
        assertEquals(10, user.getFollowers());
        assertEquals(5, user.getFollowing());
    }

    @Test
    public void testParseRepoListJson() throws Exception {
        String json = """
        [
          {
            "name": "Proyecto1",
            "language": "Java",
            "stargazers_count": 5,
            "forks_count": 1,
            "updated_at": "2025-10-29T01:00:00Z"
          },
          {
            "name": "Proyecto2",
            "language": "Python",
            "stargazers_count": 10,
            "forks_count": 2,
            "updated_at": "2025-10-28T20:00:00Z"
          }
        ]
        """;

        Repo[] repos = mapper.readValue(json, Repo[].class);
        List<Repo> repoList = List.of(repos);

        assertEquals(2, repoList.size());
        assertEquals("Java", repoList.get(0).getLanguage());
        assertEquals(10, repoList.get(1).getStargazers_count());
    }
}
