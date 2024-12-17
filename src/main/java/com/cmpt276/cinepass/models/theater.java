package com.cmpt276.cinepass.models;
import jakarta.persistence.*;

@Entity
@Table(name="theaters")
public class theater
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int uid;

    private String imageURL;
    private String tags;
    private String name;
    private String location;
    private String city;

    public theater(){};

    public theater(String name,String location,String city,String tags,String imageURL)
    {
    
        this.name=name;
        this.city=city;
        this.location=location;
        this.tags=tags;
        this.imageURL=imageURL;
    }


    public int getUid() {
        return uid;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getImageURL() {
        return imageURL;
    }

    public void setImageURL(String imageURL) {
        this.imageURL = imageURL;
    }

    public String getTags() {
        return tags;
    }

    public void setTags(String tags) {
        this.tags = tags;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

}
