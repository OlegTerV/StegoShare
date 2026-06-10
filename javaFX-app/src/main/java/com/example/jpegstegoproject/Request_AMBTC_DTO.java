package com.example.jpegstegoproject;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.util.ArrayList;

@JsonPropertyOrder({ "x_row", "y_row", "coeffs", "field" })
@JsonAutoDetect
public class Request_AMBTC_DTO {
    private Integer[] x_row;
    private Integer[] y_row;
    private ArrayList<Integer> coeffs;
    private Integer field;

    public Request_AMBTC_DTO(@JsonProperty("x_row") Integer[] x_row, @JsonProperty("y_row") Integer[] y_row, @JsonProperty("coeffs") ArrayList<Integer> coeffs, @JsonProperty("field") Integer field){
        this.x_row = x_row;
        this.y_row = y_row;
        this.coeffs = coeffs;
        this.field = field;
    }

    @JsonProperty("x_row")
    public Integer[] getXRow() {
        return this.x_row;
    }

    @JsonProperty("y_row")
    public Integer[] getYRow(){
        return this.y_row;
    }

    @JsonProperty("coeffs")
    public ArrayList<Integer> getCoeffs(){
        return this.coeffs;
    }

    @JsonProperty("field")
    public Integer getField(){
        return this.field;
    }
}
