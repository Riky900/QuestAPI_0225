package com.example.meet10.ui.theme.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.meet10.modeldata.DataSiswa
import com.example.meet10.repositori.RepositoryDataSiswa
import com.example.meet10.ui.theme.uicontroller.route.DestinasiDetail
import kotlinx.coroutines.launch

sealed interface UiStateDetail {
    data class Success(val siswa: DataSiswa) : UiStateDetail
    object Error : UiStateDetail
    object Loading : UiStateDetail
}

class DetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoryDataSiswa: RepositoryDataSiswa
) : ViewModel() {

    private val idSiswa: Int = checkNotNull(savedStateHandle[DestinasiDetail.itemIdArg])

    var uiStateDetail: UiStateDetail by mutableStateOf(UiStateDetail.Loading)
        private set

    init {
        getSatuSiswa()
    }

    fun getSatuSiswa() {
        viewModelScope.launch {
            uiStateDetail = UiStateDetail.Loading
            uiStateDetail = try {
                UiStateDetail.Success(repositoryDataSiswa.getSatuSiswa(idSiswa))
            } catch (e: Exception) {
                UiStateDetail.Error
            }
        }
    }

    suspend fun deleteSatuSiswa() {
        try {
            repositoryDataSiswa.hapusSatuSiswa(idSiswa)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}