package com.tao.bootproject;

import lombok.Data;

@Data
public class Media {
    private String mediaType;
    private String mediaName;
    public String getMedia(){
        this.mediaName = "介质";
        return mediaName;
    }

}
