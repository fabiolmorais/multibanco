package com.example.multibancos.domain;

import com.example.multibancos.domain.enums.Status;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static jakarta.persistence.EnumType.STRING;
import static jakarta.persistence.GenerationType.IDENTITY;

@Entity
@Table(name = "contrato_migrado")
@Builder
@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
public class ContratoMigrado {

    @Id
    @GeneratedValue(strategy = IDENTITY)
    private Long id; //

    @Column(name = "numeroContrato")
    private String numeroContrato; //

    private LocalDate dataEfetivacao; //

    private LocalDate dataExpiracao; //

//    @Enumerated(STRING)
//    private Status contratoStatus;

    private Long idApolice; //

    private String descricaoApolice; //

    private Long vigenciaApolice; //

    private Long idParceiroApolice; //

//    @Enumerated(STRING)
//    private Status apoliceStatus;

    private Long idCliente; //

//    @Enumerated(STRING)
//    private Status clienteStatus;

    private String nomeCliente; //

    private String emailCliente; //

    private String cpfCliente; //

    private LocalDate dataNascimentoCliente; //

    private Long usuarioId; //

    @ManyToOne
    @JoinColumn(name = "migracao_id")
    private Migracao migracao; //


    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime criadoEm; //

    @UpdateTimestamp
    private LocalDateTime alteradoEm; //
}
