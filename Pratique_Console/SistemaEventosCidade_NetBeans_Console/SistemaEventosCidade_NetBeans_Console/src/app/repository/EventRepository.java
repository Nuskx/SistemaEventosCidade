/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app.repository;

import app.model.Evento;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class EventRepository {

    private final String filename = "events.data";

    public List<Evento> carregar() {
        List<Evento> eventos = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String linha;

            while ((linha = br.readLine()) != null) {
                eventos.add(Evento.fromDataString(linha));
            }

        } catch (IOException e) {
            // Arquivo ainda não existe (primeira execução)
        }

        return eventos;
    }

    public void salvar(List<Evento> eventos) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {

            for (Evento evento : eventos) {
                bw.write(evento.toDataString());
                bw.newLine();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}