package com.example.jpegstegoproject;

import java.util.Arrays;

public class Triplet {
    final double H;
    final double L;
    final int x_start;
    final int y_start;
    final Integer[][] Bin_Mat;
    final Integer[][] Dec_Mat;

    Triplet(double H, double L, int x_start, int y_start, Integer[][] Bin_Mat, Integer[][] Dec_Mat) {
        this.H = H;
        this.L = L;
        this.x_start = x_start;
        this.y_start = y_start;
        this.Bin_Mat = Bin_Mat;
        this.Dec_Mat = Dec_Mat;
    }

    @Override
    public String toString(){
        String all_data = "{ H: " + this.H + ";\nL: " + this.L + ";\nx_start: " + this.x_start + ";\ny_start: " + this.y_start + ";\nBM_Binary: " + Arrays.deepToString(Bin_Mat) + ";\nBM_Dec: " + Arrays.deepToString(Dec_Mat) + "}\n";
        return all_data;
    }
}


