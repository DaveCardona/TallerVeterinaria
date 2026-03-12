/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.veterinaria.dao;

import com.mycompany.veterinaria.model.entity.Vacunacion;
import jakarta.persistence.EntityManager;

public class VacunacionDAO extends GenericDAO<Vacunacion, Long> {

    public VacunacionDAO(EntityManager em) {
        super(em, Vacunacion.class);
    }
}