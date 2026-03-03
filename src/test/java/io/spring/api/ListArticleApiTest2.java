package io.spring.api;

import static io.restassured.module.mockmvc.RestAssuredMockMvc.given;
import static io.spring.TestHelper.articleDataFixture;
import static java.util.Arrays.asList;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

import io.restassured.module.mockmvc.RestAssuredMockMvc;
import io.spring.JacksonCustomizations;
import io.spring.api.security.WebSecurityConfig;
import io.spring.application.ArticleQueryService;
import io.spring.application.Page;
import io.spring.application.article.ArticleCommandService;
import io.spring.application.data.ArticleDataList;
import io.spring.core.article.ArticleRepository;
import java.util.ArrayList;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(ArticlesApi.class)
@Import({WebSecurityConfig.class, JacksonCustomizations.class})
public class ListArticleApiTest2 extends TestWithCurrentUser {
  @MockBean private ArticleRepository articleRepository;

  @MockBean private ArticleQueryService articleQueryService;

  @MockBean private ArticleCommandService articleCommandService;

  @Autowired private MockMvc mvc;

  @Override
  @BeforeEach
  public void setUp() throws Exception {
    super.setUp();
    RestAssuredMockMvc.mockMvc(mvc);
  }

  @Test
  public void should_get_articles_with_tag_filter() throws Exception {
    ArticleDataList articleDataList =
        new ArticleDataList(asList(articleDataFixture("1", user)), 1);
    when(articleQueryService.findRecentArticles(
            eq("java"), eq(null), eq(null), eq(new Page(0, 20)), eq(null)))
        .thenReturn(articleDataList);
    RestAssuredMockMvc.when()
        .get("/articles?tag=java")
        .then()
        .statusCode(200);
  }

  @Test
  public void should_get_articles_with_author_filter() throws Exception {
    ArticleDataList articleDataList =
        new ArticleDataList(asList(articleDataFixture("1", user)), 1);
    when(articleQueryService.findRecentArticles(
            eq(null), eq("johnjacob"), eq(null), eq(new Page(0, 20)), eq(null)))
        .thenReturn(articleDataList);
    RestAssuredMockMvc.when()
        .get("/articles?author=johnjacob")
        .then()
        .statusCode(200);
  }

  @Test
  public void should_get_articles_with_favorited_filter() throws Exception {
    ArticleDataList articleDataList =
        new ArticleDataList(asList(articleDataFixture("1", user)), 1);
    when(articleQueryService.findRecentArticles(
            eq(null), eq(null), eq("johnjacob"), eq(new Page(0, 20)), eq(null)))
        .thenReturn(articleDataList);
    RestAssuredMockMvc.when()
        .get("/articles?favorited=johnjacob")
        .then()
        .statusCode(200);
  }

  @Test
  public void should_get_articles_with_pagination() throws Exception {
    ArticleDataList articleDataList =
        new ArticleDataList(new ArrayList<>(), 0);
    when(articleQueryService.findRecentArticles(
            eq(null), eq(null), eq(null), eq(new Page(10, 5)), eq(null)))
        .thenReturn(articleDataList);
    RestAssuredMockMvc.when()
        .get("/articles?offset=10&limit=5")
        .then()
        .statusCode(200);
  }

  @Test
  public void should_get_feed_with_pagination() throws Exception {
    ArticleDataList articleDataList =
        new ArticleDataList(asList(articleDataFixture("1", user)), 1);
    when(articleQueryService.findUserFeed(eq(user), eq(new Page(5, 10))))
        .thenReturn(articleDataList);

    given()
        .header("Authorization", "Token " + token)
        .when()
        .get("/articles/feed?offset=5&limit=10")
        .then()
        .statusCode(200);
  }
}
