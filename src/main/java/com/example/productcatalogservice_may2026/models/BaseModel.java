package com.example.productcatalogservice_may2026.models;

import lombok.Data;

import java.util.Date;


@Data
public abstract class BaseModel {

    private Long id;

    private String name;

    private Date createdAt;

    private Date lastUpdate;

    private State state;

}
