package com.example.myapplication

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController


@Composable
fun Navigation() {
    val navController = rememberNavController()

    // Hoist state ke atas
    var phone by remember { mutableStateOf("0812352000") }
    var email by remember { mutableStateOf("farrelmalvin@gmail.com") }
    var education by remember { mutableStateOf("Bina Nusantara") }

    NavHost(navController = navController, startDestination = "profile") {

        composable("profile") {
            MainScreen(
                navController = navController,
                phone = phone,
                email = email,
                education = education,
                onEditClick = { navController.navigate("edit")
                },
                onDetailClick = { navController.navigate("profiledetail")}
            )
        }

        composable("profiledetail") {
            DetailScreen(
                phone = phone,
                email = email,
                education = education,
                onBack = { navController.navigate("profile")},
                onEditClick = { navController.navigate("edit")}
            )

        }


        composable("edit") {
            EditScreen(
                phone = phone,
                email = email,
                education = education,
                onPhoneChange = { phone = it },
                onEmailChange = { email = it },
                onEducationChange = { education = it },
                onSave = { navController.popBackStack() },
                onDetailBack = { navController.navigate("profiledetail")}

            )
        }
    }
}


@Composable
fun MainScreen(
    navController: NavController,
    phone: String,
    email: String,
    education: String,
    onEditClick: () -> Unit,
    onDetailClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Profile()

        Spacer(modifier = Modifier.height(16.dp))

        ProfileDetail(phone = phone, email = email, education = education)

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            horizontalArrangement = Arrangement.SpaceEvenly,
            modifier = Modifier.fillMaxWidth()
        ) {
            Button(onClick = onEditClick) {
                Text("Edit Profile")
            }
            Button(onClick = onDetailClick) {
                Text(text = "Detail")
            }
        }
    }
}

@Composable
fun Profile() {
    Column(
        modifier = Modifier
            .padding(top = 40.dp, start = 20.dp, end = 20.dp)
            .wrapContentHeight(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Profile",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(16.dp))

        Icon(
            imageVector = Icons.Default.AccountCircle,
            contentDescription = "Foto Profil",
            tint = Color.Gray,
            modifier = Modifier
                .size(100.dp)
                .clip(CircleShape)
        )
        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Farrel Malvin",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun ProfileDetail(phone: String, email: String, education: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFFF5F5F5))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Phone, contentDescription = null, tint = Color.Black)
            Spacer(Modifier.width(8.dp))
            Text(text = phone, fontSize = 16.sp)
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Email, contentDescription = null, tint = Color.Black)
            Spacer(Modifier.width(8.dp))
            Text(text = email, fontSize = 16.sp)
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Person, contentDescription = null, tint = Color.Black)
            Spacer(Modifier.width(8.dp))
            Text(text = education, fontSize = 16.sp)
        }
    }
}

@Composable
fun EditScreen(
    phone: String,
    email: String,
    education: String,
    onPhoneChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onEducationChange: (String) -> Unit,
    onSave: () -> Unit,
    onDetailBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Edit Profile", fontSize = 22.sp, fontWeight = FontWeight.Bold)

        OutlinedTextField(
            value = phone,
            onValueChange = onPhoneChange,
            label = { Text("Phone") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = email,
            onValueChange = onEmailChange,
            label = { Text("Email") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = education,
            onValueChange = onEducationChange,
            label = { Text("Education") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(20.dp))
        Row(
            horizontalArrangement = Arrangement.SpaceEvenly,
            modifier = Modifier.fillMaxWidth()
        ) {
            Button(onClick = onDetailBack) {
                Text("Back detail")
            }
            Button(onClick = onSave) {
                Text("Save")
            }
        }
    }
}

@Composable
fun DetailScreen(
    phone: String,
    email: String,
    education: String,
    onEditClick: () -> Unit,
    onBack: () -> Unit
){
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFFF5F5F5))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Detail Profile", fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Phone, contentDescription = null, tint = Color.Black)
            Spacer(Modifier.width(8.dp))
            Text(text = phone, fontSize = 16.sp)
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Email, contentDescription = null, tint = Color.Black)
            Spacer(Modifier.width(8.dp))
            Text(text = email, fontSize = 16.sp)
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Person, contentDescription = null, tint = Color.Black)
            Spacer(Modifier.width(8.dp))
            Text(text = education, fontSize = 16.sp)
        }
        Row(
            horizontalArrangement = Arrangement.SpaceEvenly,
            modifier = Modifier.fillMaxWidth()
        ) {
            Button(onClick = onEditClick) {
                Text("Edit Profile")
            }
            Button(onClick = onBack) {
                Text(text = "back")
            }
        }

    }
}

