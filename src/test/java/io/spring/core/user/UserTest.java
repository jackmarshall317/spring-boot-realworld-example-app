package io.spring.core.user;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class UserTest {

  @Test
  public void should_create_user_with_all_fields() {
    User user = new User("test@example.com", "testuser", "password123", "my bio", "image.jpg");
    assertNotNull(user.getId());
    assertEquals("test@example.com", user.getEmail());
    assertEquals("testuser", user.getUsername());
    assertEquals("password123", user.getPassword());
    assertEquals("my bio", user.getBio());
    assertEquals("image.jpg", user.getImage());
  }

  @Test
  public void should_generate_unique_ids() {
    User user1 = new User("a@test.com", "user1", "pass", "", "");
    User user2 = new User("b@test.com", "user2", "pass", "", "");
    assertNotEquals(user1.getId(), user2.getId());
  }

  @Test
  public void should_update_email_only() {
    User user = new User("old@test.com", "username", "password", "bio", "image");
    user.update("new@test.com", "", "", "", "");
    assertEquals("new@test.com", user.getEmail());
    assertEquals("username", user.getUsername());
    assertEquals("password", user.getPassword());
    assertEquals("bio", user.getBio());
    assertEquals("image", user.getImage());
  }

  @Test
  public void should_update_username_only() {
    User user = new User("test@test.com", "oldname", "password", "bio", "image");
    user.update("", "newname", "", "", "");
    assertEquals("test@test.com", user.getEmail());
    assertEquals("newname", user.getUsername());
  }

  @Test
  public void should_update_password_only() {
    User user = new User("test@test.com", "username", "oldpass", "bio", "image");
    user.update("", "", "newpass", "", "");
    assertEquals("newpass", user.getPassword());
    assertEquals("username", user.getUsername());
  }

  @Test
  public void should_update_bio_only() {
    User user = new User("test@test.com", "username", "password", "oldbio", "image");
    user.update("", "", "", "newbio", "");
    assertEquals("newbio", user.getBio());
  }

  @Test
  public void should_update_image_only() {
    User user = new User("test@test.com", "username", "password", "bio", "oldimage");
    user.update("", "", "", "", "newimage");
    assertEquals("newimage", user.getImage());
  }

  @Test
  public void should_update_multiple_fields() {
    User user = new User("test@test.com", "username", "password", "bio", "image");
    user.update("new@test.com", "newname", "newpass", "newbio", "newimage");
    assertEquals("new@test.com", user.getEmail());
    assertEquals("newname", user.getUsername());
    assertEquals("newpass", user.getPassword());
    assertEquals("newbio", user.getBio());
    assertEquals("newimage", user.getImage());
  }

  @Test
  public void should_not_update_with_null_values() {
    User user = new User("test@test.com", "username", "password", "bio", "image");
    user.update(null, null, null, null, null);
    assertEquals("test@test.com", user.getEmail());
    assertEquals("username", user.getUsername());
    assertEquals("password", user.getPassword());
    assertEquals("bio", user.getBio());
    assertEquals("image", user.getImage());
  }

  @Test
  public void should_have_equals_based_on_id() {
    User user1 = new User("a@test.com", "user1", "pass", "", "");
    User user2 = new User("b@test.com", "user2", "pass", "", "");
    assertNotEquals(user1, user2);
    assertEquals(user1, user1);
  }
}
