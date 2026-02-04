package com.wgu.travelagency.entities;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "vacations")
@Getter
@Setter
@NoArgsConstructor
public class Vacation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "vacation_id")
    private Long id;

    // Angular expects snake_case in GET responses; accept either naming style on POST.
    @Column(name = "vacation_title")
    @JsonProperty("vacation_title")
    @JsonAlias({"vacation_title", "vacationTitle"})
    private String vacationTitle;

    // Angular expects "travel_price" in GET responses; accept either naming style on POST.
    @Column(name = "travel_fare_price")
    @JsonProperty("travel_price")
    @JsonAlias({"travel_price", "travelPrice"})
    private BigDecimal travelPrice;

    @Column(name = "description")
    private String description;

    // Angular expects "image_URL" in GET responses.
    @Column(name = "image_url")
    @JsonProperty("image_URL")
    @JsonAlias({"image_URL", "imageUrl", "image_url"})
    private String imageURL;

    @CreationTimestamp
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "create_date", updatable = false)
    private Date createDate;

    @UpdateTimestamp
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "last_update")
    private Date lastUpdate;

    // One vacation can have many excursions.
    // Ignored in JSON to prevent infinite recursion in REST responses.
    @OneToMany(mappedBy = "vacation", cascade = CascadeType.ALL)
    @JsonIgnore
    private Set<Excursion> excursions = new HashSet<>();
}



