package com.example.banque.dto;

import com.example.banque.entities.TypeCompte;
import lombok.Data;

@Data
public class CompteRequest {
    private double solde;
    private String dateCreation;
    private TypeCompte type;
}
