package com.diksha.gst_reconciliation_agent.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "invoices")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Invoice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private InvoiceSource source;

    @Column(nullable = false, length = 15)
    private String supplierGstin;

    private String supplierName;

    @Column(nullable = false)
    private String invoiceNo;

    private String normalizedInvoiceNo;

    private LocalDate invoiceDate;

    @Column(precision = 15, scale = 2)
    private BigDecimal taxableValue;

    @Column(precision = 15, scale = 2)
    private BigDecimal cgst;

    @Column(precision = 15, scale = 2)
    private BigDecimal sgst;

    @Column(precision = 15, scale = 2)
    private BigDecimal igst;

    @Column(precision = 15, scale = 2)
    private BigDecimal total;
}
