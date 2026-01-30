package com.wgu.travelagency.entities;



import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.wgu.travelagency.entities.Vacation;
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

    @JsonProperty("excursion_title")
    @Column(name = "excursion_title")
    private String excursionTitle;

    @JsonProperty("excursion_price")
    @Column(name = "excursion_price")
    private BigDecimal excursionPrice;

    //fixed
    @JsonProperty("image_URL")
    @Column(name = "image_url")
    private String imageURL;

    @CreationTimestamp
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "create_date", updatable = false)
    private Date createDate;

    @UpdateTimestamp
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "last_update")
    private Date lastUpdate;

    // Excursion -> Vacation (many excursions belong to one vacation)
    @ManyToOne
    @JoinColumn(name = "vacation_id", nullable = false)
    @JsonIgnore
    private Vacation vacation;
}

