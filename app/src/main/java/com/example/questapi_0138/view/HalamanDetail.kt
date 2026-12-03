package com.example.questapi_0138.view

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.questapi_0138.uicontroller.route.DestinasiDetail
import com.example.questapi_0138.viewmodel.DetailSiswa
import com.example.questapi_0138.viewmodel.DetailViewModel
import com.example.questapi_0138.viewmodel.PenyediaViewModel

@OptIn(ExperimentalMaterial3Api::class)

@Composable
fun DetailSiswa(
    navigateToEditItem: (Int) -> Unit,
    navigateBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: DetailViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    Scaffold(
        topBar = {
            SiswaTopAppBar(
                title = stringResource(DestinasiDetail.titleRes),
                canavigateBack = true,
                navigateUp = navigateBack
            )
        },
    )
}