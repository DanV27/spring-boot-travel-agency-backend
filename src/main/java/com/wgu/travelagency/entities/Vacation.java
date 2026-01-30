package com.wgu.travelagency.entities;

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

    @Column(name = "vacation_title")
    private String vacationTitle;

    private String description;

    // fixed: Match the ACTUAL DB column name
    @Column(name = "travel_fare_price")
    private BigDecimal travelPrice;

    // fixed:  Match Angular’s image_URL binding
    @Column(name = "image_url")
    @JsonProperty("image_URL")
    private String imageURL;

    @CreationTimestamp
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "create_date", updatable = false)
    private Date createDate;

    @UpdateTimestamp
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "last_update")
    private Date lastUpdate;

    // Vacation -> Excursions
    @OneToMany(mappedBy = "vacation")
    @JsonIgnore
    private Set<Excursion> excursions = new HashSet<>();

    @JsonProperty("travel_price")
    public BigDecimal getTravel_price() {
        return travelPrice;
    }

}


