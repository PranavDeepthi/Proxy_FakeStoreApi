package org.example.productservice150925.models;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;

@Getter
@Setter

@MappedSuperclass  //telling that this is a parent class will have inheritance
public class BaseModel {
    @Id //Marking id as a primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) //I need a auto increment on id
    private Long id;
    @CreationTimestamp  //automatically generate created dates
    private Date createdAt;
    @UpdateTimestamp //automatically generate updated dates
    private Date updatedAt;
    private boolean isDeleted = false;

}
