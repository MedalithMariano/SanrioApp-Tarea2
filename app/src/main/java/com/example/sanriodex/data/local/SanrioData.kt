package com.example.sanriodex.data.local

import com.example.sanriodex.domain.model.CharacterDetail
import com.example.sanriodex.domain.model.CharacterItem

object SanrioData {

    val characters = listOf(
        CharacterDetail(1,"Hello Kitty","Gatita icónica dulce y amable","Sanrio","https://static.wikia.nocookie.net/hellokitty/images/1/15/Hello_Kitty_PNG.png"),
        CharacterDetail(2,"My Melody","Conejita dulce con capucha rosa","Sanrio","https://static.wikia.nocookie.net/hellokitty/images/b/b3/My_Melody_PNG.png"),
        CharacterDetail(3,"Kuromi","Conejita traviesa rival de My Melody","Sanrio","https://static.wikia.nocookie.net/hellokitty/images/d/d4/Kuromi_PNG.png"),
        CharacterDetail(4,"Cinnamoroll","Perrito blanco que vuela con sus orejas","Sanrio","https://static.wikia.nocookie.net/hellokitty/images/e/e0/Cinnamoroll_PNG.png"),
        CharacterDetail(5,"Keroppi","Rana alegre amante de la aventura","Sanrio","https://static.wikia.nocookie.net/hellokitty/images/7/7a/Keroppi_PNG.png"),
        CharacterDetail(6,"Badtz-Maru","Pingüino rebelde y sarcástico","Sanrio","https://static.wikia.nocookie.net/hellokitty/images/e/e3/Badtz-Maru_PNG.png"),
        CharacterDetail(7,"Pompompurin","Perrito amarillo amante del pudding","Sanrio","https://static.wikia.nocookie.net/hellokitty/images/e/eb/Pompompurin_PNG.png"),
        CharacterDetail(8,"Chococat","Gato negro inteligente y curioso","Sanrio","https://static.wikia.nocookie.net/hellokitty/images/0/08/Chococat.png"),
        CharacterDetail(9,"Little Twin Stars","Gemelos Kiki y Lala mágicos","Sanrio","https://static.wikia.nocookie.net/hellokitty/images/e/e8/Little_Twin_Stars_PNG.png"),
        CharacterDetail(10,"Tuxedosam","Pingüino elegante amante de la moda","Sanrio","https://static.wikia.nocookie.net/hellokitty/images/5/5d/Tuxedosam.png")
    )

    fun getList(): List<CharacterItem> {
        return characters.map {
            CharacterItem(it.id, it.name, it.imageUrl)
        }
    }

    fun getById(id: Int): CharacterDetail {
        return characters.first { it.id == id }
    }
}
