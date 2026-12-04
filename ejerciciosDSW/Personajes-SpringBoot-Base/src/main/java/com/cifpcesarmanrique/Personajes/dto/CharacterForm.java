package com.cifpcesarmanrique.Personajes.dto;

import com.cifpcesarmanrique.Personajes.models.Character;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class CharacterForm {
    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 150, message = "Máximo 150 caracteres")
    private String name;

    @Size(max = 150, message = "Máximo 150 caracteres")
    private String alias;

    @Size(max = 100, message = "Máximo 100 caracteres")
    private String universe;

    @Size(max = 2000, message = "Máximo 2000 caracteres")
    private String description;

    @Size(max = 255, message = "Máximo 255 caracteres")
    private String power;

    @NotNull(message = "Selecciona una categoría")
    private Integer categoryId;

    public static CharacterForm from(Character c) {
        CharacterForm f = new CharacterForm();
        f.name = c.getName();
        f.alias = c.getAlias();
        f.universe = c.getUniverse();
        f.description = c.getDescription();
        f.power = c.getPower();
        f.categoryId = c.getCategory() != null ? c.getCategory().getId() : null;
        return f;
    }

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
    public Integer getCategoryId() { return categoryId; }
    public void setCategoryId(Integer categoryId) { this.categoryId = categoryId; }
}
