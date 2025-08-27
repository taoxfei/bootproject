package com.tao.bootproject;

import lombok.Data;
import org.springframework.stereotype.Component;

@Component
@Data
public class Card {
    private String mediaName;
    private Media media;

    public String mediaValue(){
        if (media == null) {
            media = new Media();
        }
        media.getMedia();
        return media.getMediaName();
    }

    public Media media(){
        if (media == null) {
            this.media = new Media();
        }
        return this.media;
    }
}
