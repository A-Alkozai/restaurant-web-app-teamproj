package uk.ac.rhul.teamproject.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import uk.ac.rhul.teamproject.model.Token;

/**
 * Token repository.
 */
public interface TokenRepository extends JpaRepository<Token, Integer> {
  /**
   * finds all valid token by the user.
   *
   * @param id id.
   * @return List of token.
   */

  List<Token> findByUser_IdAndExpiredFalseAndRevokedFalse(Integer id);

  /**
   * Find by token.
   *
   * @param token token to be found.
   * @return token.
   */
  Optional<Token> findByToken(String token);
}
