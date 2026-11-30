package hu.unideb.boardgamemanager;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.jayway.jsonpath.JsonPath;
import java.time.LocalDate;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class LoanApiTests {

  @Autowired MockMvc mvc;

  @Test
  void loanCanBeCreatedReturnedAndBorrowedAgain() throws Exception {
    long gameId = createGame();
    long borrowerId = createBorrower();

    LocalDate dueDate = LocalDate.now().plusDays(14);
    String request = loanRequest(gameId, borrowerId, dueDate);

    String response =
        mvc.perform(post("/api/loans").contentType(MediaType.APPLICATION_JSON).content(request))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.gameId").value(gameId))
            .andExpect(jsonPath("$.borrowerId").value(borrowerId))
            .andExpect(jsonPath("$.returned").value(false))
            .andReturn()
            .getResponse()
            .getContentAsString();

    long loanId = idOf(response);

    // Retrieve a specific loan.
    mvc.perform(get("/api/loans/" + loanId))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.id").value(loanId));

    // Retrieve all loans.
    mvc.perform(get("/api/loans")).andExpect(status().isOk()).andExpect(jsonPath("$").isArray());

    // The same game cannot be borrowed twice.
    mvc.perform(post("/api/loans").contentType(MediaType.APPLICATION_JSON).content(request))
        .andExpect(status().isConflict());

    // Return the game.
    mvc.perform(put("/api/loans/" + loanId + "/return"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.returned").value(true))
        .andExpect(jsonPath("$.returnDate").isNotEmpty());

    // A loan cannot be returned twice.
    mvc.perform(put("/api/loans/" + loanId + "/return")).andExpect(status().isConflict());

    // The returned game can be borrowed again.
    mvc.perform(post("/api/loans").contentType(MediaType.APPLICATION_JSON).content(request))
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.returned").value(false));
  }

  @Test
  void loanCreationRejectsMissingReferencesAndPastDueDate() throws Exception {

    long gameId = createGame();
    long borrowerId = createBorrower();

    LocalDate futureDate = LocalDate.now().plusDays(14);
    LocalDate pastDate = LocalDate.now().minusDays(1);

    // The game does not exist.
    mvc.perform(
            post("/api/loans")
                .contentType(MediaType.APPLICATION_JSON)
                .content(loanRequest(999999L, borrowerId, futureDate)))
        .andExpect(status().isNotFound());

    // The borrower does not exist.
    mvc.perform(
            post("/api/loans")
                .contentType(MediaType.APPLICATION_JSON)
                .content(loanRequest(gameId, 999999L, futureDate)))
        .andExpect(status().isNotFound());

    // The due date cannot be in the past.
    mvc.perform(
            post("/api/loans")
                .contentType(MediaType.APPLICATION_JSON)
                .content(loanRequest(gameId, borrowerId, pastDate)))
        .andExpect(status().isBadRequest());
  }

  @Test
  void loanCreationRequiresAllFields() throws Exception {
    mvc.perform(
            post("/api/loans")
                .contentType(MediaType.APPLICATION_JSON)
                .content(
                    """
                    {
                      "gameId": 1
                    }
                    """))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.status").value(400));
  }

  private long createGame() throws Exception {
    String body =
        """
        {
          "name": "Test game %s",
          "description": "Created for LoanApiTests",
          "minPlayers": 2,
          "maxPlayers": 4,
          "playTimeMinutes": 60,
          "category": "Test"
        }
        """
            .formatted(UUID.randomUUID());

    String response =
        mvc.perform(post("/api/games").contentType(MediaType.APPLICATION_JSON).content(body))
            .andExpect(status().isCreated())
            .andReturn()
            .getResponse()
            .getContentAsString();

    return idOf(response);
  }

  private long createBorrower() throws Exception {
    String email = UUID.randomUUID() + "@example.com";

    String body =
        """
        {
          "name": "Test Borrower",
          "email": "%s",
          "phone": "+36301234567"
        }
        """
            .formatted(email);

    String response =
        mvc.perform(post("/api/borrowers").contentType(MediaType.APPLICATION_JSON).content(body))
            .andExpect(status().isCreated())
            .andReturn()
            .getResponse()
            .getContentAsString();

    return idOf(response);
  }

  private String loanRequest(long gameId, long borrowerId, LocalDate dueDate) {
    return
        """
        {
          "gameId": %d,
          "borrowerId": %d,
          "dueDate": "%s"
        }
        """
            .formatted(gameId, borrowerId, dueDate);
  }

  private static long idOf(String json) {
    return ((Number) JsonPath.read(json, "$.id")).longValue();
  }
}
