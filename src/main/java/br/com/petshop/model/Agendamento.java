package br.com.petshop.model;

import java.time.LocalDate;
import java.time.LocalTime;
import jakarta.persistence.*;

@Entity
public class Agendamento {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate data;
    private LocalTime horario;
    private String status;
    @ManyToOne(optional = false) private Usuario cliente;
    @ManyToOne(optional = false) private Pet pet;
    @ManyToOne(optional = false) private Servico servico;
    public Agendamento() {}
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }
    public LocalTime getHorario() { return horario; }
    public void setHorario(LocalTime horario) { this.horario = horario; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Usuario getCliente() { return cliente; }
    public void setCliente(Usuario cliente) { this.cliente = cliente; }
    public Pet getPet() { return pet; }
    public void setPet(Pet pet) { this.pet = pet; }
    public Servico getServico() { return servico; }
    public void setServico(Servico servico) { this.servico = servico; }
}
