/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app.model;

import java.time.LocalDateTime;

public class Evento {

    private String nome;
    private String endereco;
    private CategoriaEvento categoria;
    private LocalDateTime horario;
    private String descricao;

    public Evento(String nome, String endereco,
                  CategoriaEvento categoria,
                  LocalDateTime horario,
                  String descricao) {
        this.nome = nome;
        this.endereco = endereco;
        this.categoria = categoria;
        this.horario = horario;
        this.descricao = descricao;
    }

    public LocalDateTime getHorario() {
        return horario;
    }

    public boolean isOcorrendoAgora() {
        LocalDateTime agora = LocalDateTime.now();
        return agora.isAfter(horario.minusHours(1))
            && agora.isBefore(horario.plusHours(2));
    }

    public boolean isPassado() {
        return horario.isBefore(LocalDateTime.now());
    }

    @Override
    public String toString() {
        return "\nEvento: " + nome +
               "\nEndereço: " + endereco +
               "\nCategoria: " + categoria +
               "\nHorário: " + horario +
               "\nDescrição: " + descricao;
    }

    // Para salvar no arquivo
    public String toDataString() {
        return nome + ";" + endereco + ";" + categoria + ";" + horario + ";" + descricao;
    }

    // Para carregar do arquivo
    public static Evento fromDataString(String linha) {
        String[] p = linha.split(";");

        return new Evento(
            p[0],
            p[1],
            CategoriaEvento.valueOf(p[2]),
            LocalDateTime.parse(p[3]),
            p[4]
        );
    }
}
