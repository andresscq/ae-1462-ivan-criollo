package com.pucetec.ae1462exam1.entities

import jakarta.persistence.*

@Entity
@Table(name = "books")
data class Book(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    var title: String,

    var author: String,

    var priceUsd: Double
)