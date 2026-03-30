package com.story.ig.model;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Generated;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalDateTime;
import java.util.Date;

@Document(collection = "stories")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Story {
    @Id
    private String id;
    @Field("user_id")
    private String userId;
    @Field("urel_meida")
    private String urlMedia;
    @Field("liked")
    private Long liked;
    @Field("create_at")
    private LocalDateTime createAt;
    @Field("description")
    private String description;
}
