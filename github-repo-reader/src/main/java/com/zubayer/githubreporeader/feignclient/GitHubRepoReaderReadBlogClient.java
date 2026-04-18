package com.zubayer.githubreporeader.feignclient;

import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestMapping;

@FeignClient(value = "github-api-client-indices", url = "https://api.github.com")
public interface GitHubRepoReaderReadBlogClient {

    @RequestMapping(method = RequestMethod.GET, value = "/repos/abusaeed2433/JavaInREADME/contents/{topicName}")
    Map<String, Object> readBlog(@PathVariable String topicName);

}
