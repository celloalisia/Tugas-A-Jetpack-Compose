package com.alisia.perpustakaanmini.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun StateDemoScreen() {
    // 1. State untuk nama peminjam dan kata kunci buku
    var nama by rememberSaveable { mutableStateOf("") }
    var keyword by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Demo State Pencarian Buku")

        // 2. OutlinedTextField tambahan untuk nama peminjam
        OutlinedTextField(
            value = nama,
            onValueChange = { nama = it },
            label = { Text("Ketik nama peminjam") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = keyword,
            onValueChange = { keyword = it },
            label = { Text("Ketik judul buku") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        // 3. Kalimat sapaan sesuai instruksi modul
        Text("Halo $nama, Anda mencari $keyword")
        Text("Kata kunci: $keyword")
        Text("Jumlah karakter: ${keyword.length}")

        // 4. Tombol Reset Semua untuk menghapus nama dan keyword
        Button(onClick = {
            nama = ""
            keyword = ""
        }) {
            Text("Reset Semua")
        }
    }
}