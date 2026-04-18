package com.zubayer.githubreporeader.feignclient;

import java.util.Map;
import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestMapping;

@FeignClient(value = "github-api-client-blog", url = "https://api.github.com")
public interface GitHubRepoReaderReadIndicesClient {

    @RequestMapping(method = RequestMethod.GET, value = "/repos/abusaeed2433/JavaInREADME/contents/{topicName}")
    List<Map<String, Object>> readIndices(@PathVariable String topicName);

}
