package com.example.labcomp.Screens

data class Resource(
    val id: Int,
    val name: String,
    val category: String,
    val lender: String,
    val isAvailable: Boolean,
    val note: String?
)


val Resources: List<Resource> = listOf(
    Resource(1,"Tablet", "Tecnología", "Pepito",true,null),
    Resource(2,"Lapicero","Utiles","Antonio",false,"Se lo prestamos a Juanito")
    ,Resource(3,"Mouse" ,"Tecnología","Antonia",true, "devolver antes del sabado")
    ,Resource(4,"Calcetines","Ropa","Pepita",false,null),
    Resource(5,"Corrector","Utiles","Juanito",true,"A veces mancha")
)

