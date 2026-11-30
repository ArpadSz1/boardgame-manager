package hu.unideb.boardgamemanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main application class for the Boardgame Manager.
 */
@SpringBootApplication
public class BoardgameManagerApplication {

  /**
   * Main method to start the Spring Boot application.
   *
   * @param args command line arguments
   */
  public static void main(String[] args) {
    SpringApplication.run(BoardgameManagerApplication.class, args);
  }
}
