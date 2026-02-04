package com.wgu.travelagency.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "customers")
@Getter
@Setter
@NoArgsConstructor
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "customer_id")
    private Long id;

    @NotBlank
    @Size(min = 2, max = 45)
    @Column(name = "customer_first_name")
    private String firstName;

    @NotBlank
    @Size(min = 2, max = 45)
    @Column(name = "customer_last_name")
    private String lastName;

    @NotBlank
    @Size(min = 2, max = 255)
    @Column(name = "address")
    private String address;

    @Column(name = "postal_code")
    private String postalCode;

    @NotBlank
    @Size(min = 7, max = 20)
    @Pattern(
            regexp = "^[0-9+()\\-\\s]*$",
            message = "Invalid phone number"
    )
    @Column(name = "phone")
    private String phone;

    @CreationTimestamp
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "create_date", updatable = false)
    private Date createDate;

    @UpdateTimestamp
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "last_update")
    private Date lastUpdate;

    // Many customers belong to one division.
    @ManyToOne
    @JoinColumn(name = "division_id")
    private Division division;

    // One customer can have many carts.
    // Ignored to prevent infinite recursion in REST responses.
    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL)
    @JsonIgnore
    private Set<Cart> carts = new HashSet<>();

    /**
     * Convenience method to associate a cart with this customer.
     */
    public void add(Cart cart) {
        if (cart != null) {
            carts.add(cart);
            cart.setCustomer(this);
        }
    }
}



