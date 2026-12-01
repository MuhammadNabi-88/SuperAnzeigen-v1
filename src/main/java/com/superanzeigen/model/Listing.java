package com.superanzeigen.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "listings")
public class Listing {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private Double price;
    private String category;
    private String city;
    @Column(length = 2000)
    private String description;
    private String condition = "Gebraucht";
    private String sellerName;
    private String sellerEmail;
    private boolean featured = false;
    private boolean active = true;
    private LocalDateTime createdAt = LocalDateTime.now();

    @ElementCollection
    @CollectionTable(name = "listing_images", joinColumns = @JoinColumn(name = "listing_id"))
    @Column(name = "image_url")
    private List<String> imageUrls = new ArrayList<>();

    // Getters + Setters
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getTitle(){return title;} public void setTitle(String t){this.title=t;}
    public Double getPrice(){return price;} public void setPrice(Double p){this.price=p;}
    public String getCategory(){return category;} public void setCategory(String c){this.category=c;}
    public String getCity(){return city;} public void setCity(String c){this.city=c;}
    public String getDescription(){return description;} public void setDescription(String d){this.description=d;}
    public String getCondition(){return condition;} public void setCondition(String c){this.condition=c;}
    public String getSellerName(){return sellerName;} public void setSellerName(String s){this.sellerName=s;}
    public String getSellerEmail(){return sellerEmail;} public void setSellerEmail(String s){this.sellerEmail=s;}
    public boolean isFeatured(){return featured;} public void setFeatured(boolean f){this.featured=f;}
    public boolean isActive(){return active;} public void setActive(boolean a){this.active=a;}
    public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime t){this.createdAt=t;}
    public List<String> getImageUrls(){return imageUrls;} public void setImageUrls(List<String> l){this.imageUrls=l;}
    public String getFirstImage(){
        if(imageUrls != null && !imageUrls.isEmpty()) return imageUrls.get(0);
        return "https://via.placeholder.com/600x400?text=SuperAnzeigen";
    }
}