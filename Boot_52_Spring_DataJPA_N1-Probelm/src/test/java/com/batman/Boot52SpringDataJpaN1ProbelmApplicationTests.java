package com.batman;

import static com.vladmihalcea.sql.SQLStatementCountValidator.assertSelectCount;
import static com.vladmihalcea.sql.SQLStatementCountValidator.reset;

import java.util.List;
import java.util.UUID;
import java.util.stream.IntStream;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestInstance.Lifecycle;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.batman.model.Post;
import com.batman.model.User;
import com.batman.service.AppService;
import com.batman.util.TestConfig;

@SpringBootTest(classes = { Boot52SpringDataJpaN1ProbelmApplication.class, TestConfig.class })
@TestInstance(Lifecycle.PER_CLASS)
class Boot52SpringDataJpaN1ProbelmApplicationTests {

	@Autowired
	private AppService service;


	@BeforeAll
	public void beforeAll() {
		IntStream.rangeClosed(1, 5).forEach(i -> insertData());
	}

	@AfterAll
	public void afterAll() {
		service.clearData();
	}
	
	@BeforeEach
	public void beforeEach() {
		reset();
	}

	private void insertData() {
		User user = getUser();
		service.insert(user);

	}

	private User getUser() {
		
		User user = User.builder().username(UUID.randomUUID().toString())
				.email(UUID.randomUUID().toString().concat("@mail.com")).build();
		List<Post> posts = List.of(Post.builder().content(UUID.randomUUID().toString()).author(user).build(),
				Post.builder().content(UUID.randomUUID().toString()).author(user).build());
		user.setPosts(posts);
		return user;

		 
	}
	
	@Test
	@Disabled
	void givenLazyListBasedUser_WhenFetchingAllUsers_ThenIssueOneRequests() {
		service.getAllUsers();
		assertSelectCount(1);// Since the posts are lazy fetch one request is 
	}

	
	@ParameterizedTest
	@ValueSource(longs = {1,2,3,4,5})
	@Disabled
	void givenLazyListBasedUser_WhenFetchingOneUser_ThenIssueTwoRequest(Long id) {
	    service.getUserById(id, user -> !user.getPosts().isEmpty());//this will be executed with the found user when calling predicate::test
	    assertSelectCount(2);//N + 1
	}
	
	@ParameterizedTest
	@ValueSource(longs = {1, 2, 3, 4, 5})
	@Order(value = 1)
	void givenEagerListBasedUser_WhenFetchingOneUser_ThenIssueOneRequest(Long id) {
	    service.getUserById(id);
	    assertSelectCount(1);
	}
	
	@Test
	void givenEagerListBasedUser_WhenFetchingAllUsers_ThenIssueNPlusOneRequests() {
	    List<User> users = service.getAllUsers();
	    System.out.println(users.size());
	    assertSelectCount(users.size() + 1);//At the same time, the situation with fetching all users changes. We’ll get N+1 straight away whether we want to use the Posts or not
	}
}
