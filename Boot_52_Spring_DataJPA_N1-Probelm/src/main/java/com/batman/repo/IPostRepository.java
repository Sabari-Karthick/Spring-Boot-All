package com.batman.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.batman.model.Post;

public interface IPostRepository extends JpaRepository<Post, Long> {

}
