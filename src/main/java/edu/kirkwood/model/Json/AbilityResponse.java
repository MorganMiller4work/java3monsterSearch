package edu.kirkwood.model.Json;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/** One entry of special_abilities, actions, reactions or legendary_actions in the API JSON. */
@JsonIgnoreProperties(ignoreUnknown = true)
public class AbilityResponse {
    private String name;
    private String desc;

    public AbilityResponse() {
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDesc() { return desc; }
    public void setDesc(String desc) { this.desc = desc; }
}
