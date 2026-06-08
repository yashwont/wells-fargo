package com.wellsfargo.counselor.entities;

import javax.persistence.*;

@Entity
@Table(name = "client")
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long clientId;

    // Many clients belong to one advisor — foreign key "advisor_id" lives in this table
    @ManyToOne
    @JoinColumn(name = "advisor_id", nullable = false)
    private Advisor advisor;

    @Column(nullable = false)
    private String clientName;

    @Column(nullable = false, unique = true)
    private String email;

    // One client owns one portfolio — the foreign key lives on the Portfolio side
    @OneToOne(mappedBy = "client", cascade = CascadeType.ALL, orphanRemoval = true)
    private Portfolio portfolio;

    // No-argument constructor required by JPA
    public Client() {}

    // Constructor that sets all non-ID fields
    public Client(Advisor advisor, String clientName, String email) {
        this.advisor = advisor;
        this.clientName = clientName;
        this.email = email;
    }

    // Getter for ID (no setter — ID is managed by the database)
    public Long getClientId() {
        return clientId;
    }

    public Advisor getAdvisor() {
        return advisor;
    }

    public void setAdvisor(Advisor advisor) {
        this.advisor = advisor;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Portfolio getPortfolio() {
        return portfolio;
    }

    public void setPortfolio(Portfolio portfolio) {
        this.portfolio = portfolio;
    }
}
