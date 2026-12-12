
package com.example.pemesanan_tiket_pam

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ConfirmationNumber
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TicketScreen()
        }
    }
}

@Composable
fun TicketScreen() {
    val hargaTiket = 25000

    var jumlahTiket by rememberSaveable { mutableIntStateOf(1) }
    var namaPembeli by rememberSaveable { mutableStateOf("") }
    var statusPesanan by rememberSaveable { mutableStateOf("Nama Masih Kosong") }
    var prosesPesanan by rememberSaveable { mutableIntStateOf(0) }

    val total = hargaTiket * jumlahTiket

    LaunchedEffect(prosesPesanan) {
        if (prosesPesanan > 0) {
            statusPesanan = "Memproses pesanan........."
            delay(5000)
            statusPesanan = "Tiket telah dipesan"
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F7FA))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .height(160.dp)
                .clip(RoundedCornerShape(bottomStart = 22.dp, bottomEnd = 22.dp))
                .background(Color(0xFF1688F5)),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Default.ConfirmationNumber,
                contentDescription = "Tiket",
                tint = Color.White,
                modifier = Modifier.size(42.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Pemesanan Tiket",
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(3.dp))

            Text(
                text = "Pesan tiket dengan mudah!",
                color = Color.White,
                fontSize = 13.sp
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            TicketPriceCard(hargaTiket)

            Spacer(modifier = Modifier.height(12.dp))

            TicketQuantityCard(
                jumlahTiket = jumlahTiket,
                onJumlahChange = { jumlahTiket = it }
            )

            Spacer(modifier = Modifier.height(12.dp))

            BuyerInputCard(
                namaPembeli = namaPembeli,
                onNamaChange = {
                    namaPembeli = it
                    if (statusPesanan == "Tiket telah dipesan") {
                        statusPesanan = "Nama Masih Kosong"
                    }
                }
            )

            Spacer(modifier = Modifier.height(12.dp))

            TicketCard {
                Text(
                    text = "Total",
                    color = Color(0xFF26364D),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = formatRupiah(total),
                    color = Color(0xFF07883F),
                    fontSize = 27.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            OrderStatusCard(statusPesanan)

            Spacer(modifier = Modifier.height(14.dp))

            Button(
                onClick = {
                    if (namaPembeli.isBlank()) {
                        statusPesanan = "Nama Masih Kosong"
                    } else {
                        prosesPesanan++
                    }
                },
                enabled = statusPesanan != "Memproses pesanan.........",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF1688F5)
                ),
                shape = RoundedCornerShape(9.dp)
            ) {
                Text(
                    text = "PESAN TIKET",
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    jumlahTiket = 1
                    namaPembeli = ""
                    statusPesanan = "Nama Masih Kosong"
                    prosesPesanan = 0
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFEF4444)
                ),
                shape = RoundedCornerShape(9.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Refresh,
                    contentDescription = "Reset"
                )

                Spacer(modifier = Modifier.width(6.dp))

                Text(
                    text = "RESET",
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun TicketPriceCard(hargaTiket: Int) {
    TicketCard {
        Text(
            text = "Harga Tiket",
            color = Color(0xFF26364D),
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = formatRupiah(hargaTiket),
            color = Color(0xFF1688F5),
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "per tiket",
            color = Color.Gray,
            fontSize = 13.sp
        )
    }
}

@Composable
fun TicketQuantityCard(
    jumlahTiket: Int,
    onJumlahChange: (Int) -> Unit
) {
    TicketCard {
        Text(
            text = "Jumlah Tiket",
            color = Color(0xFF26364D),
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            RoundButton(
                icon = Icons.Default.Remove,
                onClick = {
                    if (jumlahTiket > 1) {
                        onJumlahChange(jumlahTiket - 1)
                    }
                }
            )

            Box(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 10.dp)
                    .height(48.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFFF0F3F7)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = jumlahTiket.toString(),
                    color = Color(0xFF26364D),
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            RoundButton(
                icon = Icons.Default.Add,
                onClick = {
                    onJumlahChange(jumlahTiket + 1)
                }
            )
        }
    }
}

@Composable
fun BuyerInputCard(
    namaPembeli: String,
    onNamaChange: (String) -> Unit
) {
    TicketCard {
        Text(
            text = "Nama Pembeli",
            color = Color(0xFF26364D),
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = namaPembeli,
            onValueChange = onNamaChange,
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text("Masukkan nama pembeli")
            },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Text
            ),
            shape = RoundedCornerShape(10.dp)
        )
    }
}

@Composable
fun OrderStatusCard(status: String) {
    TicketCard {
        Text(
            text = "Status Pemesanan",
            color = Color(0xFF26364D),
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = status,
            color = when (status) {
                "Tiket telah dipesan" -> Color(0xFF07883F)
                "Memproses pesanan........." -> Color(0xFF1688F5)
                else -> Color(0xFFEF4444)
            },
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun TicketCard(
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Color.White)
            .padding(12.dp),
        content = content
    )
}

@Composable
fun RoundButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier.size(48.dp),
        shape = CircleShape,
        contentPadding = PaddingValues(0.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFF1688F5)
        )
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.size(27.dp)
        )
    }
}

fun formatRupiah(angka: Int): String {
    return "Rp" + String.format(
        "%,d",
        angka
    ).replace(",", ".")
}
