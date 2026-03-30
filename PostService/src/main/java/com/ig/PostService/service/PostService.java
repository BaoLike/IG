package com.ig.PostService.service;

import com.ig.PostService.config.R2Config;
import com.ig.PostService.exception.UserNotFoundException;
import com.ig.PostService.model.Post;
import com.ig.PostService.payload.request.PostRequest;
import com.ig.PostService.payload.response.PostResponse;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Map;
import java.util.UUID;

@Service
public class PostService {
    private final String identityUrl = "http://localhost:8080/identity/user";

    @Autowired
    private S3Client r2Client;
    @Autowired
    private R2Config r2Config;
    @Autowired
    private CacheManager cacheManager;
    public PostResponse CreateNewPost(PostRequest request){
        if(!CheckUserExisted(request.getUserId())){
            throw new UserNotFoundException(request.getUserId());
        }
        Post newPost = new Post();
        newPost.s
        Cache postCache = cacheManager.getCache("Post");
        postCache.put();
    }


    private String uploadMediaToS3(String userId, MultipartFile media) throws IOException {
        UUID uuid = UUID.randomUUID();
        String fileName = uuid.toString() + media.getName();
        String dirName = String.format("stories/%s/%s", userId, fileName);

        PutObjectRequest request = PutObjectRequest.builder().bucket(r2Config.getBucketName())
                .key(dirName)
                .contentType(media.getContentType())
                .contentLength(media.getSize())
                .build();
        r2Client.putObject(request, RequestBody.fromInputStream(media.getInputStream(), media.getSize()));
        return r2Config.getPublicUrl() + "/" + dirName;
    }

    public boolean CheckUserExisted(String userId){
        HttpClient httpClient = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder(URI.create(identityUrl + "/getById/" + userId)).GET().build();
        String codeIdentityService = "1002";
        try {
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            ObjectMapper mapper = new ObjectMapper();
            Map dataRes = mapper.readValue(response.body(), Map.class);
            codeIdentityService = dataRes.get("code").toString();
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
        return codeIdentityService.equals("1000");
    }
}
