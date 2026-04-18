package com.zubayer.githubreporeader.service;

import java.util.*;
import java.nio.charset.StandardCharsets;

import lombok.extern.slf4j.Slf4j;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

// Local Imports
import com.zubayer.githubreporeader.dto.Topic;
import com.zubayer.githubreporeader.dto.SubTopic;
import com.zubayer.githubreporeader.feignclient.GitHubRepoReaderReadBlogClient;
import com.zubayer.githubreporeader.feignclient.GitHubRepoReaderReadIndicesClient;
import com.zubayer.githubreporeader.feignclient.GitHubRepoReaderReadContributionsClient;

@Service
@RequiredArgsConstructor
@Slf4j
public class GitHubRepoReaderService {

    private final GitHubRepoReaderReadBlogClient blogClient;
    private final GitHubRepoReaderReadIndicesClient indicesClient;
    private final GitHubRepoReaderReadContributionsClient contributionsClient;

    public List<Map<String, Object>> readContributions() {
        return contributionsClient.readContributors();
    }

    public List<Topic> readIndices() {

        List<Topic> topics = new ArrayList<>();

        List<String> topicNames = Arrays.asList(
                "datatype", "operator", "classesandobject", "theobjectclass", "wrapperclass",
                "exceptionhandling", "assertion", "string", "datetime", "formatter",
                "regex", "array", "inheritance", "interfaces", "enum",
                "java17", "qna"
        );

        for (String mainTopicName : topicNames) {

            List<SubTopic> subTopics = new ArrayList<>();

            List<Map<String, Object>> resultMainTopic = indicesClient.readIndices(mainTopicName);

            for (Map<String, Object> itemMainTopic : resultMainTopic) {

                String itemMainName = itemMainTopic.get("name").toString();
                String itemMainPath = itemMainTopic.get("path").toString();
                String itemMainType = itemMainTopic.get("type").toString();

                if (itemMainType.equals("dir")) {

                    List<Map<String, Object>> resultSubTopic = indicesClient.readIndices(itemMainPath);

                    for (Map<String, Object> itemSubTopic : resultSubTopic) {

                        String itemSubName = itemSubTopic.get("name").toString();
                        String itemSubType = itemSubTopic.get("type").toString();

                        if (itemSubType.equals("file") && itemSubName.equals("README.md")) {

                            SubTopic subTopic = SubTopic.builder()
                                    .subTopicName(itemMainName)
                                    .build();

                            subTopics.add(subTopic);
                            break;

                        }

                    }

                }

                if (itemMainType.equals("file") && itemMainName.equals("README.md")) {

                    SubTopic subTopic = SubTopic.builder()
                            .subTopicName(mainTopicName)
                            .build();

                    subTopics.add(subTopic);

                }

            }

            Topic topic = Topic.builder()
                    .topicName(mainTopicName)
                    .subTopicCount(subTopics.size())
                    .subTopics(subTopics)
                    .build();

            topics.add(topic);

        }

        return topics;
    }

    public String readBlog(String topicName, String subTopicName) {

        String blogName = topicName + "/" + subTopicName;

        List<Map<String, Object>> resultMainTopic = indicesClient.readIndices(blogName);

        for (Map<String, Object> itemMainTopic : resultMainTopic) {

            String itemMainName = itemMainTopic.get("name").toString();
            String itemMainPath = itemMainTopic.get("path").toString();
            String itemMainType = itemMainTopic.get("type").toString();

            if (itemMainType.equals("file") && itemMainName.equals("README.md")) {

                Map<String, Object> result = blogClient.readBlog(itemMainPath);

                String content = result.get("content").toString();
                String cleanedContent = content.replaceAll("\\s", "");

                byte[] decodedBytes = Base64.getDecoder().decode(cleanedContent);

                return new String(decodedBytes, StandardCharsets.UTF_8);

            }

        }

        return "";

    }

}
