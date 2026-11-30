package hu.unideb.boardgamemanager;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class GameApiTests {

  @Autowired
  private MockMvc mvc;

  @Test
  void gameLifecycle() throws Exception {
    String body =
        """
        {
          "name": "Catan",
          "description": "Strategy",
          "minPlayers": 3,
          "maxPlayers": 4,
          "playTimeMinutes": 90,
          "category": "Strategy"
        }
        """;

    // Create
    String response = mvc.perform(post("/api/games")
            .contentType(MediaType.APPLICATION_JSON)
            .content(body))
        .andExpect(status().isCreated())
        .andReturn().getResponse().getContentAsString();

    long id = ((Number) JsonPath.read(response, "$.id")).longValue();

    // Get All
    mvc.perform(get("/api/games"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$").isArray());

    // Get By Id
    mvc.perform(get("/api/games/" + id))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.id").value(id));

    // Update
    String updateBody =
        """
        {
          "name": "Catan Updated",
          "description": "Strategy",
          "minPlayers": 2,
          "maxPlayers": 4,
          "playTimeMinutes": 90,
          "category": "Strategy"
        }
        """;
    mvc.perform(put("/api/games/" + id)
            .contentType(MediaType.APPLICATION_JSON)
            .content(updateBody))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.name").value("Catan Updated"));

    // Delete
    mvc.perform(delete("/api/games/" + id))
        .andExpect(status().isNoContent());

    // Get By Id - Not Found
    mvc.perform(get("/api/games/" + id))
        .andExpect(status().isNotFound());
  }

  @Test
  void createGameInvalidPlayerCount() throws Exception {
    String body =
        """
        {
          "name": "Invalid",
          "description": "Desc",
          "minPlayers": 5,
          "maxPlayers": 4,
          "playTimeMinutes": 60,
          "category": "Party"
        }
        """;

    mvc.perform(post("/api/games").contentType(MediaType.APPLICATION_JSON).content(body))
        .andExpect(status().isBadRequest());
  }
}
