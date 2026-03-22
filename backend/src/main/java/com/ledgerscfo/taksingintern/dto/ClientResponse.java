package com.ledgerscfo.taksingintern.dto;

public class ClientResponse {
    private Long id;
    private String companyName;
    private String country;
    private String entityType;

    public ClientResponse() {
    }

    public ClientResponse(Long id, String companyName, String country, String entityType) {
        this.id = id;
        this.companyName = companyName;
        this.country = country;
        this.entityType = entityType;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
    public String getEntityType() { return entityType; }
    public void setEntityType(String entityType) { this.entityType = entityType; }
}
