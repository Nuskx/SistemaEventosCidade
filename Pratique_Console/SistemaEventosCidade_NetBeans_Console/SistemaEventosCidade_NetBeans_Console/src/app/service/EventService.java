/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app.service;

import app.model.Evento;
import java.util.Comparator;
import java.util.List;

public class EventService {

    public void ordenarPorHorario(List<Evento> eventos) {
        eventos.sort(Comparator.comparing(Evento::getHorario));
    }
}