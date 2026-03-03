package io.spring.core.article;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import org.joda.time.DateTime;
import org.junit.jupiter.api.Test;

public class ArticleTest {

  @Test
  public void should_get_right_slug() {
    Article article = new Article("a new   title", "desc", "body", Arrays.asList("java"), "123");
    assertThat(article.getSlug(), is("a-new-title"));
  }

  @Test
  public void should_get_right_slug_with_number_in_title() {
    Article article = new Article("a new title 2", "desc", "body", Arrays.asList("java"), "123");
    assertThat(article.getSlug(), is("a-new-title-2"));
  }

  @Test
  public void should_get_lower_case_slug() {
    Article article = new Article("A NEW TITLE", "desc", "body", Arrays.asList("java"), "123");
    assertThat(article.getSlug(), is("a-new-title"));
  }

  @Test
  public void should_handle_other_language() {
    Article article = new Article("中文：标题", "desc", "body", Arrays.asList("java"), "123");
    assertThat(article.getSlug(), is("中文-标题"));
  }

  @Test
  public void should_handle_commas() {
    Article article = new Article("what?the.hell,w", "desc", "body", Arrays.asList("java"), "123");
    assertThat(article.getSlug(), is("what-the-hell-w"));
  }

  @Test
  public void should_create_article_with_correct_fields() {
    Article article = new Article("title", "desc", "body", Arrays.asList("java", "spring"), "user1");
    assertNotNull(article.getId());
    assertEquals("title", article.getTitle());
    assertEquals("desc", article.getDescription());
    assertEquals("body", article.getBody());
    assertEquals("user1", article.getUserId());
    assertEquals(2, article.getTags().size());
    assertNotNull(article.getCreatedAt());
    assertNotNull(article.getUpdatedAt());
  }

  @Test
  public void should_create_article_with_custom_datetime() {
    DateTime time = new DateTime(2020, 1, 1, 0, 0);
    Article article = new Article("title", "desc", "body", Arrays.asList("java"), "user1", time);
    assertEquals(time, article.getCreatedAt());
    assertEquals(time, article.getUpdatedAt());
  }

  @Test
  public void should_deduplicate_tags() {
    Article article =
        new Article("title", "desc", "body", Arrays.asList("java", "java", "spring"), "user1");
    assertEquals(2, article.getTags().size());
  }

  @Test
  public void should_update_title_and_slug() {
    Article article = new Article("old title", "desc", "body", Arrays.asList("java"), "user1");
    DateTime originalUpdatedAt = article.getUpdatedAt();
    article.update("new title", "", "");
    assertEquals("new title", article.getTitle());
    assertEquals("new-title", article.getSlug());
    assertEquals("desc", article.getDescription());
    assertEquals("body", article.getBody());
  }

  @Test
  public void should_update_description_only() {
    Article article = new Article("title", "old desc", "body", Arrays.asList("java"), "user1");
    article.update("", "new desc", "");
    assertEquals("title", article.getTitle());
    assertEquals("new desc", article.getDescription());
    assertEquals("body", article.getBody());
  }

  @Test
  public void should_update_body_only() {
    Article article = new Article("title", "desc", "old body", Arrays.asList("java"), "user1");
    article.update("", "", "new body");
    assertEquals("title", article.getTitle());
    assertEquals("desc", article.getDescription());
    assertEquals("new body", article.getBody());
  }

  @Test
  public void should_not_update_with_empty_values() {
    Article article = new Article("title", "desc", "body", Arrays.asList("java"), "user1");
    article.update("", "", "");
    assertEquals("title", article.getTitle());
    assertEquals("desc", article.getDescription());
    assertEquals("body", article.getBody());
  }

  @Test
  public void should_have_equals_based_on_id() {
    Article article1 = new Article("title", "desc", "body", Arrays.asList("java"), "user1");
    Article article2 = new Article("title", "desc", "body", Arrays.asList("java"), "user1");
    assertNotEquals(article1, article2);
    assertEquals(article1, article1);
  }
}
