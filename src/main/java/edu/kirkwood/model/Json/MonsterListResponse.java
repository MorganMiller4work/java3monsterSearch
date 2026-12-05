package edu.kirkwood.model.Json;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class MonsterListResponse {
    private int count;
    private List<MonsterSearchResult> results;

    public MonsterListResponse(){}
    
    public int getCount() {
        return count;
    }
    public void setCount(int count) {
        this.count = count;
    }
    public List<MonsterSearchResult> getResults() {
        return results;
    }
    public void setResults(List<MonsterSearchResult> results) {
        this.results = results;
    }
}
