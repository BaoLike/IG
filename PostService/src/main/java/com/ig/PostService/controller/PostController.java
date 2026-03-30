package com.ig.PostService.controller;

import com.ig.PostService.payload.request.PostRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
public class PostController {
    @PostMapping("/post")
    public ResponseEntity<?> CreatePost(@RequestBody PostRequest request, @RequestParam("meida") MultipartFile meida){
        return ResponseEntity.ok().body("ok");
    }
}
