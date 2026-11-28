package com.example.midterm

import android.widget.Toast
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.midterm.ui.theme.PizzeriaCream
import com.example.midterm.ui.theme.PizzeriaDarkRed
import com.example.midterm.ui.theme.PizzeriaRed
import com.google.firebase.auth.FirebaseAuth

@Composable
fun SignIn(navController: NavHostController) {
    val context = LocalContext.current
    val firebaseAuth = FirebaseAuth.getInstance()
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PizzeriaCream)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Banner Pizza có đường cong uốn lượn phía dưới giống thiết kế mẫu (Trang 8)
        PizzaHeaderBanner(modifier = Modifier.fillMaxWidth().height(270.dp))

        Spacer(modifier = Modifier.height(16.dp))

        // Tiêu đề: Wellcome Back PIZZERIA!
        Text(
            text = buildAnnotatedString {
                withStyle(
                    style = SpanStyle(
                        color = Color(0xFF1E1E1E),
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 22.sp
                    )
                ) {
                    append("Wellcome Back  ")
                }
                withStyle(
                    style = SpanStyle(
                        color = PizzeriaRed,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 22.sp
                    )
                ) {
                    append("PIZZERIA!")
                }
            }
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Ô nhập Email
        OutlinedTextField(
            value = username,
            onValueChange = { username = it },
            label = { Text("Email", color = PizzeriaDarkRed) },
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = PizzeriaRed,
                unfocusedBorderColor = PizzeriaDarkRed,
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp)
        )

        Spacer(modifier = Modifier.height(14.dp))

        // Ô nhập Password
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password", color = PizzeriaDarkRed) },
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            trailingIcon = {
                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Icon(
                        imageVector = Icons.Default.Lock,
                        contentDescription = "Lock Icon",
                        tint = PizzeriaRed
                    )
                }
            },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = PizzeriaRed,
                unfocusedBorderColor = PizzeriaDarkRed,
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp)
        )

        Spacer(modifier = Modifier.height(22.dp))

        // Nút Sign In & Sự kiện Click (Trang 8 - 9)
        Button(
            onClick = {
                if (username.isNotEmpty() && password.isNotEmpty()) {
                    firebaseAuth.signInWithEmailAndPassword(username, password)
                        .addOnCompleteListener {
                            if (it.isSuccessful) {
                                navController.navigate(Screen.Home.rout)
                            } else {
                                Toast.makeText(
                                    context,
                                    it.exception.toString(),
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        }
                } else {
                    Toast.makeText(
                        context,
                        "Empty Fields Are not Allowed !!",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            },
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = PizzeriaRed),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp)
                .height(52.dp)
                .shadow(8.dp, RoundedCornerShape(14.dp))
        ) {
            Text(
                text = "Sign In",
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Dòng "Is it first for you? Sign Up now!"
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Is it first for you?   ",
                color = Color(0xFF333333),
                fontSize = 15.sp
            )
            Text(
                text = "Sign Up now!",
                color = PizzeriaRed,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable {
                    navController.navigate(Screen.Signup.rout)
                }
            )
        }

        Spacer(modifier = Modifier.height(22.dp))

        // Dòng "OR Sign In with"
        Text(
            text = "OR Sign In with",
            color = Color(0xFF333333),
            fontSize = 15.sp
        )

        Spacer(modifier = Modifier.height(14.dp))

        // Nút tròn Google (G) và Facebook (f)
        Row(
            horizontalArrangement = Arrangement.spacedBy(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = CircleShape,
                color = Color.White,
                shadowElevation = 4.dp,
                modifier = Modifier
                    .size(46.dp)
                    .clickable {
                        Toast.makeText(context, "Google Sign-In clicked", Toast.LENGTH_SHORT).show()
                    }
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = "G",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFFEA4335)
                    )
                }
            }

            Surface(
                shape = CircleShape,
                color = Color.White,
                shadowElevation = 4.dp,
                modifier = Modifier
                    .size(46.dp)
                    .clickable {
                        Toast.makeText(context, "Facebook Sign-In clicked", Toast.LENGTH_SHORT).show()
                    }
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = "f",
                        fontSize = 26.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF1877F2)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
fun PizzaHeaderBanner(modifier: Modifier = Modifier) {
    Box(modifier = modifier) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height

            // Đường cắt lượn sóng phía dưới giống ảnh mẫu
            val wavePath = Path().apply {
                moveTo(0f, 0f)
                lineTo(w, 0f)
                lineTo(w, h * 0.78f)
                cubicTo(
                    w * 0.72f, h * 1.05f,
                    w * 0.32f, h * 0.65f,
                    0f, h * 0.85f
                )
                close()
            }

            // Nền gỗ tối ấm áp
            drawPath(
                path = wavePath,
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF2B120A),
                        Color(0xFF5A2714),
                        Color(0xFF3A180C)
                    )
                )
            )

            // Vẽ chiếc bánh Pizza nóng hổi ở trung tâm banner
            val pizzaCenter = Offset(w * 0.52f, h * 0.45f)
            val pizzaRadius = w * 0.34f

            // Viền bánh nướng vàng giòn
            drawCircle(
                color = Color(0xFFD9822B),
                radius = pizzaRadius,
                center = pizzaCenter
            )
            // Sốt cà chua đỏ
            drawCircle(
                color = Color(0xFFC02F1D),
                radius = pizzaRadius * 0.88f,
                center = pizzaCenter
            )
            // Phô mai Mozzarella tan chảy
            drawCircle(
                color = Color(0xFFF6C65B),
                radius = pizzaRadius * 0.82f,
                center = pizzaCenter
            )

            // Các lát Pepperoni & Olive & Lá húng quế (Basil)
            val toppings = listOf(
                Offset(-0.4f, -0.3f) to Color(0xFFB32017),
                Offset(0.35f, -0.25f) to Color(0xFFB32017),
                Offset(0.0f, -0.45f) to Color(0xFFB32017),
                Offset(-0.35f, 0.25f) to Color(0xFFB32017),
                Offset(0.4f, 0.2f) to Color(0xFFB32017),
                Offset(0.05f, 0.35f) to Color(0xFFB32017),
                Offset(-0.1f, -0.05f) to Color(0xFFB32017)
            )
            toppings.forEach { (rel, color) ->
                drawCircle(
                    color = color,
                    radius = pizzaRadius * 0.14f,
                    center = Offset(
                        pizzaCenter.x + rel.x * pizzaRadius,
                        pizzaCenter.y + rel.y * pizzaRadius
                    )
                )
            }

            // Olive đen
            val olives = listOf(
                Offset(-0.2f, -0.35f),
                Offset(0.25f, 0.05f),
                Offset(-0.22f, 0.15f),
                Offset(0.18f, -0.2f)
            )
            olives.forEach { rel ->
                drawCircle(
                    color = Color(0xFF1E1E1E),
                    radius = pizzaRadius * 0.06f,
                    center = Offset(
                        pizzaCenter.x + rel.x * pizzaRadius,
                        pizzaCenter.y + rel.y * pizzaRadius
                    )
                )
            }

            // Lá Basil xanh
            val herbs = listOf(
                Offset(-0.15f, -0.18f),
                Offset(0.15f, 0.22f),
                Offset(0.28f, -0.08f)
            )
            herbs.forEach { rel ->
                drawCircle(
                    color = Color(0xFF2E7D32),
                    radius = pizzaRadius * 0.07f,
                    center = Offset(
                        pizzaCenter.x + rel.x * pizzaRadius,
                        pizzaCenter.y + rel.y * pizzaRadius
                    )
                )
            }
        }
    }
}
