package com.hb.cda.projetrest.controller.dto;

import jakarta.validation.constraints.NotBlank;

public class TricountRequestDTO {

    @NotBlank(message = "Titre du tricount obligatoire")
    private String title;

    private String description;

    @NotBlank(message = "Nom du créateur obligatoire")
    private String creatorName;

    public TricountRequestDTO() {
    }

    public TricountRequestDTO(String title, String description, String creatorName) {
        this.title = title;
        this.description = description;
        this.creatorName = creatorName;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCreatorName() {
        return creatorName;
    }

    public void setCreatorName(String creatorName) {
        this.creatorName = creatorName;
    }
}
