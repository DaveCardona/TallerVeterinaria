/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.veterinaria.dao;

import com.mycompany.veterinaria.model.entity.Tratamiento;
import jakarta.persistence.EntityManager;
import java.util.List;

public class TrataminetoDAO extends GenericDAO<Tratamiento, Long> {

    public TrataminetoDAO(EntityManager em) {
        super(em, Tratamiento.class);
    }

    public List<Tratamiento> buscarPorHistorial(Long idHistorial) {
        return em.createQuery(
            "SELECT t FROM Tratamiento t WHERE t.historial.idHistorial = :id",
            Tratamiento.class
        ).setParameter("id", idHistorial)
         .getResultList();
    }
}
