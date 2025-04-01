package uk.ac.rhul.teamproject.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uk.ac.rhul.teamproject.model.User;

/**
 * User repository.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
  /**
   * finds a user by their username.
   *
   * @param username username to search by.
   * @return user if found.
   */
  Optional<User> findByUsername(String username);

  /**
   * checks whether a username already exists.
   *
   * @param username username to be checked.
   * @return whether a user already has the username.
   */
  boolean existsByUsername(String username);

}
