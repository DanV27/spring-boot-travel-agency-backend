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

@Entity
@Table(name = "excursions")
@Getter
@Setter
@NoArgsConstructor
public class Excursion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "excursion_id")
    private Long id;

    // Angular expects snake_case in GET responses.
    @Column(name = "excursion_title")
    @JsonProperty("excursion_title")
    @JsonAlias({"excursion_title", "excursionTitle"})
    private String excursionTitle;

    // Angular expects snake_case in GET responses.
    @Column(name = "excursion_price")
    @JsonProperty("excursion_price")
    @JsonAlias({"excursion_price", "excursionPrice"})
    private BigDecimal excursionPrice;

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

    // Many excursions belong to one vacation.
    // Ignored in JSON to prevent infinite recursion in REST responses.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vacation_id", nullable = false)
    @JsonIgnore
    private Vacation vacation;
}


