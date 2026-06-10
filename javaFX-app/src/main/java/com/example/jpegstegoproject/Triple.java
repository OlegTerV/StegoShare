package com.example.jpegstegoproject;

import java.awt.image.BufferedImage;
import java.util.ArrayList;

public class Triple {
    final Integer num;
    final ArrayList<BufferedImage> images;
    final ArrayList<String> extensions;

    Triple(Integer num, ArrayList<BufferedImage> images, ArrayList<String> extensions){
        this.num = num;
        this.images = images;
        this.extensions = extensions;
    }

    public Integer getNum(){
        return this.num;
    }

    public ArrayList<BufferedImage> getImages(){
        return this.images;
    }

    public ArrayList<String> getExtensions(){
        return this.extensions;
    }
}
