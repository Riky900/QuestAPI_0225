package com.example.meet10.ui.theme.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.meet10.repositori.RepositoryDataSiswa
import com.example.meet10.ui.theme.uicontroller.route.DestinasiEdit
import kotlinx.coroutines.launch

class EditViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoryDataSiswa: RepositoryDataSiswa
) : ViewModel() {

    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set

    private val idSiswa: Int = checkNotNull(savedStateHandle[DestinasiEdit.itemIdArg])

    init {
        viewModelScope.launch {
            try {
                val siswa = repositoryDataSiswa.getSatuSiswa(idSiswa)
                uiStateSiswa = siswa.toUiStateSiswa(isEntryValid = true)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun updateUiState(detailSiswa: DetailSiswa) {
        uiStateSiswa = UIStateSiswa(
            detailSiswa = detailSiswa,
            isEntryValid = detailSiswa.nama.isNotBlank() &&
                    detailSiswa.alamat.isNotBlank() &&
                    detailSiswa.telpon.isNotBlank()
        )
    }

    suspend fun editSatuSiswa() {
        if (uiStateSiswa.isEntryValid) {
            try {
                repositoryDataSiswa.editSatuSiswa(
                    id = idSiswa,
                    dataSiswa = uiStateSiswa.detailSiswa.toDataSiswa()
                )
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}