package com.story.ig.repo;

import com.mongodb.client.MongoCollection;
import com.story.ig.model.UserStories;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserStoriesRepo extends MongoRepository<UserStories, String> {
}
