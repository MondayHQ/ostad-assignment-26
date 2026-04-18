package com.zubayer.githubreporeader.controller;

import java.util.Map;
import java.util.List;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

// Local Imports
import com.zubayer.githubreporeader.dto.Topic;
import com.zubayer.githubreporeader.service.GitHubRepoReaderService;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/api/v1")
public class GitHubRepoReaderController {

    private final GitHubRepoReaderService gitHubRepoReaderService;

    @GetMapping(path = "/read_contributions")
    public ResponseEntity<List<Map<String, Object>>> readGitHubRepoContributors() {
        List<Map<String, Object>> result = gitHubRepoReaderService.readContributions();

        return ResponseEntity.ok(result);
    }

    @GetMapping(path = "/read_indices")
    public ResponseEntity<List<Topic>> readGitHubRepoIndices() {
        List<Topic> result = gitHubRepoReaderService.readIndices();

        return ResponseEntity.ok(result);
    }

    @GetMapping(path = "/read_blog")
    public ResponseEntity<String> readBlog(@RequestParam String topicName, @RequestParam String subTopicName) {
        String result = gitHubRepoReaderService.readBlog(topicName, subTopicName);

        return ResponseEntity.ok(result);
    }

}
