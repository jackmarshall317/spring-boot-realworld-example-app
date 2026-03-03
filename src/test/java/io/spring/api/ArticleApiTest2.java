package io.spring.api;

import static io.restassured.module.mockmvc.RestAssuredMockMvc.given;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

import io.restassured.module.mockmvc.RestAssuredMockMvc;
import io.spring.JacksonCustomizations;
import io.spring.TestHelper;
import io.spring.api.security.WebSecurityConfig;
import io.spring.application.ArticleQueryService;
import io.spring.application.article.ArticleCommandService;
import io.spring.application.data.ArticleData;
import io.spring.core.article.Article;
import io.spring.core.article.ArticleRepository;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest({ArticleApi.class})
@Import({WebSecurityConfig.class, JacksonCustomizations.class})
public class ArticleApiTest2 extends TestWithCurrentUser {
  @Autowired private MockMvc mvc;

  @MockBean private ArticleQueryService articleQueryService;

  @MockBean private ArticleRepository articleRepository;

  @MockBean ArticleCommandService articleCommandService;

  @Override
  @BeforeEach
  public void setUp() throws Exception {
    super.setUp();
    RestAssuredMockMvc.mockMvc(mvc);
  }

  @Test
  public void should_get_404_when_update_article_not_found() throws Exception {
    Map<String, Object> updateParam =
        new HashMap<String, Object>() {
          {
            put(
                "article",
                new HashMap<String, Object>() {
                  {
                    put("title", "new title");
                    put("body", "new body");
                    put("description", "new desc");
                  }
                });
          }
        };

    when(articleRepository.findBySlug(eq("not-exists"))).thenReturn(Optional.empty());

    given()
        .contentType("application/json")
        .header("Authorization", "Token " + token)
        .body(updateParam)
        .when()
        .put("/articles/{slug}", "not-exists")
        .then()
        .statusCode(404);
  }

  @Test
  public void should_get_404_when_delete_article_not_found() throws Exception {
    when(articleRepository.findBySlug(eq("not-exists"))).thenReturn(Optional.empty());

    given()
        .header("Authorization", "Token " + token)
        .when()
        .delete("/articles/{slug}", "not-exists")
        .then()
        .statusCode(404);
  }

  @Test
  public void should_read_article_with_authenticated_user() throws Exception {
    String slug = "test-article";
    Article article =
        new Article("Test Article", "Desc", "Body", Arrays.asList("java"), user.getId());
    ArticleData articleData = TestHelper.getArticleDataFromArticleAndUser(article, user);

    when(articleQueryService.findBySlug(eq(slug), eq(user))).thenReturn(Optional.of(articleData));

    given()
        .header("Authorization", "Token " + token)
        .when()
        .get("/articles/{slug}", slug)
        .then()
        .statusCode(200);
  }
}
