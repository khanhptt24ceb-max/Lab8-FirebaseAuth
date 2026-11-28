package com.example.midterm

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.midterm.ui.theme.PizzeriaRed
import com.example.midterm.ui.theme.PizzeriaYellow
import com.google.firebase.auth.FirebaseAuth

@Composable
fun HomeScreen(navController: NavHostController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PizzeriaYellow)
            .padding(top = 48.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Tiêu đề PIZZERIA màu đỏ đổ bóng đen (Trang 10)
        Text(
            text = "P I Z Z E R I A",
            style = TextStyle(
                color = Color(0xFFD91E2A),
                fontSize = 36.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 4.sp,
                shadow = Shadow(
                    color = Color.Black,
                    offset = Offset(4f, 4f),
                    blurRadius = 1f
                )
            )
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Slogan: Delivering Deliciousness right to your door!
        Text(
            text = "Delivering\nDeliciousness right\nto your door!",
            color = Color(0xFF231F20),
            fontSize = 28.sp,
            lineHeight = 36.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Thanh chỉ báo 3 chấm ngang (trắng - đen - trắng)
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(width = 18.dp, height = 6.dp)
                    .background(Color.White.copy(alpha = 0.8f), RoundedCornerShape(3.dp))
            )
            Box(
                modifier = Modifier
                    .size(width = 18.dp, height = 6.dp)
                    .background(Color(0xFF231F20), RoundedCornerShape(3.dp))
            )
            Box(
                modifier = Modifier
                    .size(width = 18.dp, height = 6.dp)
                    .background(Color.White.copy(alpha = 0.8f), RoundedCornerShape(3.dp))
            )
        }

        Spacer(modifier = Modifier.height(28.dp))

        // Nút START ORDER (Trang 10)
        Button(
            onClick = { },
            shape = RoundedCornerShape(24.dp),
            colors = ButtonDefaults.buttonColors(containerColor = PizzeriaRed),
            modifier = Modifier
                .width(190.dp)
                .height(48.dp)
                .shadow(8.dp, RoundedCornerShape(24.dp))
        ) {
            Text(
                text = "START ORDER",
                color = Color.White,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(40.dp))

        // Nút SignOut & Code xử lý (Trang 10 & 11)
        Button(
            onClick = {
                var firebaseAuth = FirebaseAuth.getInstance()
                firebaseAuth.signOut()
                navController.navigate(Screen.Signin.rout)
            },
            shape = RoundedCornerShape(24.dp),
            colors = ButtonDefaults.buttonColors(containerColor = PizzeriaRed),
            modifier = Modifier
                .width(140.dp)
                .height(48.dp)
                .shadow(8.dp, RoundedCornerShape(24.dp))
        ) {
            Text(
                text = "SignOut",
                color = Color.White,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        // Hình minh họa giao hàng Pizza bằng xe Scooter vàng phía dưới (Trang 10)
        DeliveryScooterIllustration(
            modifier = Modifier
                .fillMaxWidth()
                .height(230.dp)
        )
    }
}

@Composable
fun DeliveryScooterIllustration(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        // Hộp bánh Pizza bên trái
        drawRoundRect(
            color = Color(0xFFD7A97C),
            topLeft = Offset(w * 0.04f, h * 0.18f),
            size = Size(w * 0.44f, h * 0.16f),
            cornerRadius = CornerRadius(10f, 10f)
        )
        // Bánh pizza bên trong hộp mở
        drawOval(
            color = Color(0xFFD93829),
            topLeft = Offset(w * 0.07f, h * 0.06f),
            size = Size(w * 0.38f, h * 0.18f)
        )
        drawOval(
            color = Color(0xFFF6C65B),
            topLeft = Offset(w * 0.10f, h * 0.08f),
            size = Size(w * 0.32f, h * 0.14f)
        )

        // Thân người giao hàng (áo trắng + dây đeo)
        drawRoundRect(
            color = Color(0xFFF5F5F5),
            topLeft = Offset(w * 0.45f, h * 0.25f),
            size = Size(w * 0.34f, h * 0.55f),
            cornerRadius = CornerRadius(40f, 40f)
        )

        // Đầu xe Scooter cổ điển màu vàng & Đèn pha tròn
        drawRoundRect(
            color = Color(0xFFE5B822),
            topLeft = Offset(w * 0.34f, h * 0.68f),
            size = Size(w * 0.52f, h * 0.22f),
            cornerRadius = CornerRadius(32f, 32f)
        )
        // Tay lái bên trái
        drawRoundRect(
            color = Color(0xFF2B2B2B),
            topLeft = Offset(w * 0.16f, h * 0.74f),
            size = Size(w * 0.18f, h * 0.06f),
            cornerRadius = CornerRadius(12f, 12f)
        )
        // Gương chiếu hậu inox
        drawCircle(
            color = Color(0xFFBDBDBD),
            radius = w * 0.06f,
            center = Offset(w * 0.20f, h * 0.45f)
        )
        // Đèn pha xe máy tròn lớn ở giữa
        drawCircle(
            color = Color(0xFFD6D6D6),
            radius = w * 0.13f,
            center = Offset(w * 0.58f, h * 0.78f)
        )
        drawCircle(
            color = Color(0xFFF5F5F5),
            radius = w * 0.10f,
            center = Offset(w * 0.58f, h * 0.78f)
        )
    }
}
