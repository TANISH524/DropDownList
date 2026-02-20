package com.example.studentmanagement

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.studentmanagement.ui.theme.StudentManagementTheme
import org.w3c.dom.NameList

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
SimpleDrop()
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Preview(showSystemUi = true)
@Composable
fun SimpleDrop() {

    // 1 List of names
    val nameList = listOf("Tanish Jaswal", "Anuj Katoch", "Aditya Katoch", "Adi Guleria")

    // 2⃣ State for selected item
    var selectedItem by remember { mutableStateOf(nameList[0]) }

    //  State to control dropdown visibility
    var expand by remember { mutableStateOf(false) }

Column(
    modifier = Modifier.fillMaxSize().padding(top = 50.dp),
    horizontalAlignment = Alignment.CenterHorizontally

) {
    ExposedDropdownMenuBox(
        expanded = expand,
        onExpandedChange = {expand=!expand}
    ){
        OutlinedTextField(
            value = selectedItem,
            onValueChange = {selectedItem=it},
            label = {Text("select Text")},
            trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = expand)
            },
            modifier = Modifier.menuAnchor()
        )
        ExposedDropdownMenu(
            expanded = expand,
            onDismissRequest = {expand=false}
        ) {
            nameList.forEach { name->
                DropdownMenuItem(
                    text = {Text(name)},
                    onClick = {
                        selectedItem=name
                        expand=false
                    }

                )

            }
        }
    }

}}