package com.zubayer.githubreporeader.dto;

import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import com.fasterxml.jackson.annotation.JsonProperty;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SubTopic {

    @JsonProperty("sub_topic_name")
    private String subTopicName;

}
