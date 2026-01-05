package com.example.call_app.screens

import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.example.call_app.data.database.ContactDataClass
import com.example.call_app.viewmodel.MyviewModel
// For GetContent()
import androidx.activity.result.contract.ActivityResultContracts



@Composable
fun AddContactScreen(
    viewmodel: MyviewModel = hiltViewModel(), navController: NavController,
    id: Int?,
    name: String,
    phoneNumber: String,
    email: String,
    address: String,
) {

    val _name = remember { mutableStateOf(name) }
    val _id = remember { mutableStateOf(id?:"") }
    val _phoneNumber = remember { mutableStateOf(phoneNumber) }
    val _email = remember { mutableStateOf(email) }
    val _address = remember { mutableStateOf(address) }
    val imageUri = remember { mutableStateOf<Uri?>(null) }
    val imagecontant = remember { mutableStateOf<ByteArray?>(null) }
    val context = LocalContext.current
    val imagepicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        if (uri != null) {
            imageUri.value = uri


            val inputStream = uri.let { context.contentResolver.openInputStream(uri) }
            val bytes = inputStream?.readBytes()
            imagecontant.value = bytes
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(2.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth()) {


            if (imageUri.value != null) {

                AsyncImage(
                    model = imageUri.value,
                    contentDescription = "Person",
                    contentScale = androidx.compose.ui.layout.ContentScale.Crop,
                    modifier = Modifier
                        .size(350.dp)
                        .align(Alignment.Center)
                )
            } else {
                Image(
                    imageVector = Icons.Default.Person, contentDescription = "Person",
                    contentScale = androidx.compose.ui.layout.ContentScale.Crop,
                    modifier = Modifier
                        .size(350.dp)
                        .align(Alignment.Center)
                )

            }


            Button(
                onClick = {
                    imagepicker.launch("image/*")
                },
                modifier = Modifier.align(Alignment.BottomEnd),
                shape = MaterialTheme.shapes.small,
                colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary,
                ),
                enabled = true,
            ) {
                Text(text = "Pick Image")
            }

        }

        OutlinedTextField(
            value = _name.value,
            onValueChange = { _name.value = it },
            label = { Text("Name") },
            modifier = Modifier.padding(8.dp),
            singleLine = true,
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Email Icon"
                )
            }
        )
        OutlinedTextField(
            value = _phoneNumber.value,
            onValueChange = { _phoneNumber.value = it },
            label = { Text("Phone Number") },
            modifier = Modifier.padding(8.dp),
            singleLine = true,
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Call,
                    contentDescription = "Email Icon"
                )
            }
        )
        OutlinedTextField(
            value = _email.value,
            onValueChange = { _email.value = it },
            label = { Text("Email") },
            modifier = Modifier.padding(8.dp),
            singleLine = true,
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Email,
                    contentDescription = "Email Icon"
                )
            }
        )
        OutlinedTextField(
            value = _address.value,
            onValueChange = { _address.value = it },
            label = { Text("Address") },
            modifier = Modifier.padding(8.dp),
            singleLine = true,
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.LocationOn,
                    contentDescription = "Email Icon"
                )
            })

        ElevatedButton(
            onClick = {
                viewmodel.upsertContact(
                    ContactDataClass(
                        id = _id.value as Int?,
                        name = _name.value,
                        phoneNumber = _phoneNumber.value,
                        email = _email.value,
                        address = _address.value,
                    )
                )
                Toast.makeText(context, "Saved", Toast.LENGTH_SHORT).show()
            },
            modifier = Modifier.padding(8.dp),
            shape = MaterialTheme.shapes.small,
            colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
            ),
            enabled = true,
        ) {
            Text(text = "Save")

        }
    }


}