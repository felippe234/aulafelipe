package com.example.aulasspringboot.entity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "registro_visitacao")
public class RegistroVisitacao {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "id_hora_visitacao", nullable = false, referencedColumnName = "id", foreignKey = @ForeignKey(name = "fk_hora_visitacao"))
    private HoraVisitacao horaVisitacao;

    @ManyToOne
    @JoinColumn(name = "id_visitante", nullable = false, referencedColumnName = "id", foreignKey = @ForeignKey(name = "fk_visitante"))
    private Visitante visitante;

    @ManyToOne
    @JoinColumn(name = "id_usuario", nullable = false, referencedColumnName = "id", foreignKey = @ForeignKey(name = "fk_usuario"))
    private Usuario usuario;

    @Column(nullable = false, columnDefinition = "INT DEFAULT 1")
    private Integer quantidade = 1;

    @Column(name = "status_locacao", length = 50)
    private String statusLocacao;

    // Getters e Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public HoraVisitacao getHoraVisitacao() {
        return horaVisitacao;
    }

    public void setHoraVisitacao(HoraVisitacao horaVisitacao) {
        this.horaVisitacao = horaVisitacao;
    }

    public Visitante getVisitante() {
        return visitante;
    }

    public void setVisitante(Visitante visitante) {
        this.visitante = visitante;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public String getStatusLocacao() {
        return statusLocacao;
    }

    public void setStatusLocacao(String statusLocacao) {
        this.statusLocacao = statusLocacao;
    }
}
