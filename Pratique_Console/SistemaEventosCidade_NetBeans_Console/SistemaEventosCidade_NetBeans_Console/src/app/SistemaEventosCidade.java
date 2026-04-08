/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package app;

import app.model.*;
import app.repository.EventRepository;
import app.service.EventService;


import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;


public class SistemaEventosCidade {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EventRepository repository = new EventRepository();
        EventService service = new EventService();

        List<Evento> eventos = repository.carregar();

        Usuario usuario = new Usuario(
                "Lucas",
                "lucas@email.com",
                "11999999999"
        );

        int opcao;

        do {
            System.out.println("\n=== Sistema de Eventos da Cidade ===");
            System.out.println("1 - Cadastrar evento");
            System.out.println("2 - Listar eventos");
            System.out.println("3 - Confirmar participacao");
            System.out.println("4 - Meus eventos");
            System.out.println("5 - Listar eventos FUTUROS");
            System.out.println("6 - Eventos OCORRENDO AGORA");
            System.out.println("7 - Eventos JA OCORRIDOS");
            System.out.println("0 - Sair");
            System.out.print("Opcao: ");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();

                    System.out.print("Endereco: ");
                    String endereco = sc.nextLine();

                    System.out.print("Categoria (FESTA, SHOW, ESPORTE, CULTURAL, OUTROS): ");
                    CategoriaEvento categoria =
                            CategoriaEvento.valueOf(sc.nextLine().toUpperCase());

                   
                    System.out.print("Data (dd/MM/yyyy): ");
                    String dataTexto = sc.nextLine();

                    System.out.print("Hora (HH:mm): ");
                    String horaTexto = sc.nextLine();

                    DateTimeFormatter dataFormatter =
                        DateTimeFormatter.ofPattern("dd/MM/yyyy");
                    DateTimeFormatter horaFormatter =
                        DateTimeFormatter.ofPattern("HH:mm");

                    LocalDate data = LocalDate.parse(dataTexto, dataFormatter);
                    LocalTime hora = LocalTime.parse(horaTexto, horaFormatter);

                    LocalDateTime horario = LocalDateTime.of(data, hora);


                    System.out.print("Descricao: ");
                    String descricao = sc.nextLine();

                    Evento evento = new Evento(
                            nome, endereco, categoria, horario, descricao
                    );

                    eventos.add(evento);
                    repository.salvar(eventos);
                    break;

                case 2:
                    service.ordenarPorHorario(eventos);
                    eventos.forEach(System.out::println);
                    break;

                case 3:
                    eventos.forEach(System.out::println);
                    System.out.print("Digite o nome do evento: ");
                    String busca = sc.nextLine();

                    for (Evento e : eventos) {
                        if (e.toString().contains(busca)) {
                            usuario.confirmarEvento(e);
                        }
                    }
                    break;

                case 4:
                    usuario.getEventosConfirmados().forEach(System.out::println);
                    break;
                            
               case 5:
                    System.out.println("Eventos futuros:");
                    service.ordenarPorHorario(eventos);

                    for (Evento e : eventos) {
                        if (!e.isPassado()) {
                                System.out.println(e);
            
        }
    }
                    break;
    
                case 6:
                    System.out.println("Eventos ocorrendo agora:");
                    boolean encontrou = false;

                     for (Evento e : eventos) {
                        if (e.isOcorrendoAgora()) {
                            System.out.println(e);
                                encontrou = true;
        }
    }

    if (!encontrou) {
        System.out.println("Nenhum evento ocorrendo no momento.");
    }
    break;
    
    
    
                
                 case 7:
                    System.out.println("Eventos ja ocorridos:");

                    for (Evento e : eventos) {
                        if (e.isPassado()) {
                         System.out.println(e);
        }
    }
    break;

            }

        } while (opcao != 0);

        sc.close();
    }
}