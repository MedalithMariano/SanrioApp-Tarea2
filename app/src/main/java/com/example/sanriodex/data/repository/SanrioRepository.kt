package com.example.sanriodex.data.repository

import com.example.sanriodex.data.local.SanrioData
import com.example.sanriodex.domain.model.CharacterDetail
import com.example.sanriodex.domain.model.CharacterItem

class SanrioRepository {

    fun getCharacterList(): List<CharacterItem> {
        return SanrioData.getList()
    }

    fun getCharacterDetail(id: Int): CharacterDetail {
        return SanrioData.getById(id)
    }
}
