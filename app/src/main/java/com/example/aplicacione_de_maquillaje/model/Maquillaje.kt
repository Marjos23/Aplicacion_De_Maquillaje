package com.example.aplicacione_de_maquillaje.model

import kotlinx.serialization.descriptors.SerialDescriptor

data class Maquillaje(
    val name : String ,
    val price : Float ,
    val descriptor: String,
    val stock : Int 

)
