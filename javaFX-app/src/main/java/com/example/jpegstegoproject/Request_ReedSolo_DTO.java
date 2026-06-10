package com.example.jpegstegoproject;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({ "redundancy", "data" })
@JsonAutoDetect
public class Request_ReedSolo_DTO {
    private Integer redundancy;
    private Integer[] data;

    public Request_ReedSolo_DTO(@JsonProperty("redundancy") Integer redundancy, @JsonProperty("data") Integer[] data){
        this.redundancy = redundancy;
        this.data = data;
    }

    public int getRedundancy() {
        return redundancy;
    }

    public Integer[] getData(){
        return data;
    }
}
