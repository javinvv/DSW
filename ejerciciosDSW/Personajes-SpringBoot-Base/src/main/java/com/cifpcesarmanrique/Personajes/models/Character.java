package com.cifpcesarmanrique.Personajes.models;

import jakarta.persistence.*;

@Entity
@Table(name = "`Character`")  // CHARACTER es palabra reservada en MySQL: hay que entrecomillarla
public class Character {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, length = 150)
    private String name;

    private String alias;
    private String universe;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String power;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    /** Usuario que ha creado el personaje (null = personaje del sistema, solo editable por ADMIN). */
    @ManyToOne
    @JoinColumn(name = "owner_id")
    private User owner;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAlias() { return alias; }
    public void setAlias(String alias) { this.alias = alias; }
    public String getUniverse() { return universe; }
    public void setUniverse(String universe) { this.universe = universe; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getPower() { return power; }
    public void setPower(String power) { this.power = power; }
    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }
    public User getOwner() { return owner; }
    public void setOwner(User owner) { this.owner = owner; }
}
