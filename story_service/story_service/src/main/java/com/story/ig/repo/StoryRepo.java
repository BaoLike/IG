package com.story.ig.repo;

import com.story.ig.model.Story;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface StoryRepo extends MongoRepository<Story, String> {
}
