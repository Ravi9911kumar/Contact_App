package com.example.call_app.screens

import android.widget.Toast
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults

import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.example.call_app.navigation.Routes
import com.example.call_app.viewmodel.MyviewModel

@Composable

fun HomeScreen(
    viewmodel: MyviewModel = hiltViewModel(),
    navController: NavController,

) {
    val contactState = viewmodel.contacts.collectAsState()
    val context = LocalContext.current
    var expandedCardId by remember { mutableStateOf<Int?>(null) }

    LaunchedEffect(Unit) {
        viewmodel.getContacts()
    }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    navController.navigate(Routes.DetailsScreen)
                },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = Color.White
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add")
            }
        }
    ) { innerPadding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start
        ) {
            items(contactState.value) { contact ->
                val isExpanded = expandedCardId == contact.id
                Card(
                    modifier = Modifier
                        .padding(16.dp)
                        .fillMaxWidth()
                        .height(150.dp).clickable {
                            expandedCardId = if (isExpanded) null else contact.id
                        }.animateContentSize(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFFAFAFA),
                        contentColor = Color.Black
                    ),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 8.dp
                    ),
                    border = BorderStroke(1.dp, Color.LightGray),

                    ) {
                    Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 5.dp)) {
                        Row(modifier = Modifier.fillMaxWidth().padding(5.dp)) {
                            AsyncImage(model = "${contact.image}",
                                contentDescription = "Person",
                                modifier = Modifier.size(100.dp))
                        }

                        Text(
                            text = " ${contact.name}",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = " ${contact.email}",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = " ${contact.phoneNumber}",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = " ${contact.address}",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                        if (isExpanded) {

                            Row(modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween) {

                                Button(
                                    onClick = {
                                        viewmodel.deleteContact(contact)
                                        Toast.makeText(
                                            context,
                                            "Deleted ${contact.name}",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Delete,
                                        contentDescription = "Add",
                                        modifier = Modifier.size(50.dp)
                                    )
                                }
                                Button(
                                    onClick = {
                                        navController.navigate(Routes.DetailsScreen(
                                            id = contact.id,
                                            name = contact.name,
                                            phoneNumber = contact.phoneNumber,
                                            email = contact.email,
                                            address = contact.address


                                        ))


                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = Color.Green),


                                    ) {
                                    Icon(
                                        imageVector = Icons.Default.Edit,
                                        contentDescription = "Add",
                                        modifier = Modifier.size(50.dp)
                                    )
                                }
                                Button(
                                    onClick = {
                                        Toast.makeText(context, "Calling ${contact.phoneNumber}", Toast.LENGTH_SHORT).show()
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = Color.Green),

                                    ) {
                                    Icon(
                                        imageVector = Icons.Default.Call,
                                        contentDescription = "Add",
                                        modifier = Modifier.size(50.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
