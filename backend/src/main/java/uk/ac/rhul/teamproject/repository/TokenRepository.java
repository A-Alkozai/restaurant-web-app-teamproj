package uk.ac.rhul.teamproject.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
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
  @Query(value = """
      select t from Token t inner join User u\s
      on t.user.id = u.id\s
      where u.id = :id and (t.expired = false or t.revoked = false)\s
      """)
  List<Token> findAllValidTokenByUser(Integer id);

  /**
   * Find by token.
   *
   * @param token token to be found.
   * @return token.
   */
  Optional<Token> findByToken(String token);
}
