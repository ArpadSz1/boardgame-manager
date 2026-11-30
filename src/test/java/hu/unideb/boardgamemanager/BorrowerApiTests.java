package hu.unideb.boardgamemanager;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.jayway.jsonpath.JsonPath;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class BorrowerApiTests {

  @Autowired
  private MockMvc mvc;

  @Test
  void borrowerLifecycle() throws Exception {
    String email = UUID.randomUUID() + "@example.com";
    String requestBody =
        """
        {
          "name": "John Doe",
          "email": "%s",
          "phone": "123456789"
        }
        """
            .formatted(email);

    // Create
    String response = mvc.perform(post("/api/borrowers")
            .contentType(MediaType.APPLICATION_JSON)
            .content(requestBody))
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.name").value("John Doe"))
        .andExpect(jsonPath("$.email").value(email))
        .andReturn().getResponse().getContentAsString();

    long id = ((Number) JsonPath.read(response, "$.id")).longValue();

    // Get All
    mvc.perform(get("/api/borrowers"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$").isArray());

    // Get By Id
    mvc.perform(get("/api/borrowers/" + id))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.id").value(id));

    // Update
    String updateBody =
        """
        {
          "name": "John Updated",
          "email": "%s",
          "phone": "987654321"
        }
        """
            .formatted(email);
    mvc.perform(put("/api/borrowers/" + id)
            .contentType(MediaType.APPLICATION_JSON)
            .content(updateBody))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.name").value("John Updated"));

    // Delete
    mvc.perform(delete("/api/borrowers/" + id))
        .andExpect(status().isNoContent());

    // Get By Id - Not Found
    mvc.perform(get("/api/borrowers/" + id))
        .andExpect(status().isNotFound());
  }

  @Test
  void createBorrowerConflict() throws Exception {
    String email = "duplicate@example.com";
    String body =
        """
        {
          "name": "User 1",
          "email": "%s",
          "phone": "1"
        }
        """
            .formatted(email);

    mvc.perform(post("/api/borrowers").contentType(MediaType.APPLICATION_JSON).content(body))
        .andExpect(status().isCreated());

    mvc.perform(post("/api/borrowers").contentType(MediaType.APPLICATION_JSON).content(body))
        .andExpect(status().isConflict());
  }
}
