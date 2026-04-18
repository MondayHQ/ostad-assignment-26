package com.zubayer.githubreporeader.dto;

import java.util.List;

import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import com.fasterxml.jackson.annotation.JsonProperty;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Topic {

    @JsonProperty("topic_name")
    private String topicName;

    @JsonProperty("no_of_sub_topics")
    private Integer subTopicCount;

    @JsonProperty("subTopicList")
    private List<SubTopic> subTopics;

}
