package com.batman.service;

import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.batman.model.Post;
import com.batman.model.User;
import com.batman.repo.IPostRepository;
import com.batman.repo.IUserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class AppService {

	private final IPostRepository postRepository;

	private final IUserRepository userRepository;

	public <T> void insert(T object) {
		if (object instanceof User) {
			userRepository.save((User) object);
		} else {
			postRepository.save((Post) object);
		}
	}

	public List<User> getAllUsers() {
		System.out.println("********Fetching All Users*********");
		return userRepository.findAll();
	}

	public List<Post> getAllPosts() {
		System.out.println("********Fetching All Posts*********");
		return postRepository.findAll();
	}
	
	public Optional<User> getUserById(Long userId,Predicate<User> predicate) {
		System.out.println("********Fetching User By ID ***********");
		Optional<User> user = userRepository.findById(userId);
		user.ifPresent(predicate::test);
		return user;
	}
	
	public User getUserById(Long userId) {
		System.out.println("********Fetching User By ID Eager***********");
		Optional<User> user = userRepository.findById(userId);
		return user.get();
	}

	public void clearData() {
		postRepository.deleteAll();
		userRepository.deleteAll();
	}
	
	
}
