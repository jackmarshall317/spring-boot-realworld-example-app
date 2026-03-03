package io.spring.infrastructure.user;

import io.spring.core.user.User;
import io.spring.core.user.UserRepository;
import io.spring.infrastructure.DbTestBase;
import io.spring.infrastructure.repository.MyBatisUserRepository;
import java.util.Optional;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Import;

@Import(MyBatisUserRepository.class)
public class MyBatisUserRepositoryTest2 extends DbTestBase {
  @Autowired private UserRepository userRepository;

  @Test
  public void should_find_user_by_id() {
    User user = new User("test@test.com", "testuser", "123", "bio", "image");
    userRepository.save(user);

    Optional<User> found = userRepository.findById(user.getId());
    Assertions.assertTrue(found.isPresent());
    Assertions.assertEquals(user, found.get());
  }

  @Test
  public void should_return_empty_for_nonexistent_user_by_id() {
    Optional<User> found = userRepository.findById("nonexistent-id");
    Assertions.assertFalse(found.isPresent());
  }

  @Test
  public void should_return_empty_for_nonexistent_user_by_username() {
    Optional<User> found = userRepository.findByUsername("nonexistent");
    Assertions.assertFalse(found.isPresent());
  }

  @Test
  public void should_return_empty_for_nonexistent_user_by_email() {
    Optional<User> found = userRepository.findByEmail("nonexistent@test.com");
    Assertions.assertFalse(found.isPresent());
  }

  @Test
  public void should_return_empty_for_nonexistent_follow_relation() {
    Optional<?> found = userRepository.findRelation("user1", "user2");
    Assertions.assertFalse(found.isPresent());
  }
}
