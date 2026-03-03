package io.spring.core.user;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class FollowRelationTest {

  @Test
  public void should_create_follow_relation() {
    FollowRelation relation = new FollowRelation("user1", "user2");
    assertEquals("user1", relation.getUserId());
    assertEquals("user2", relation.getTargetId());
  }

  @Test
  public void should_have_equals_based_on_all_fields() {
    FollowRelation rel1 = new FollowRelation("user1", "user2");
    FollowRelation rel2 = new FollowRelation("user1", "user2");
    assertEquals(rel1, rel2);
  }

  @Test
  public void should_not_equal_with_different_target() {
    FollowRelation rel1 = new FollowRelation("user1", "user2");
    FollowRelation rel2 = new FollowRelation("user1", "user3");
    assertNotEquals(rel1, rel2);
  }

  @Test
  public void should_not_equal_with_different_user() {
    FollowRelation rel1 = new FollowRelation("user1", "user2");
    FollowRelation rel2 = new FollowRelation("user3", "user2");
    assertNotEquals(rel1, rel2);
  }
}
