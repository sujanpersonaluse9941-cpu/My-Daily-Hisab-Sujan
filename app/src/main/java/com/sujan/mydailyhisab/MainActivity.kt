package com.sujan.mydailyhisab

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class Transaction(
    val type: String,
    val amount: Double,
    val date: String,
    val category: String,
    val method: String,
    val description: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { HisabApp() }
    }
}

@Composable
fun HisabApp() {
    val transactions = remember { mutableStateListOf<Transaction>() }
    var amount by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("01-12-2026") }
    var category by remember { mutableStateOf("") }
    var method by remember { mutableStateOf("Cash") }
    var description by remember { mutableStateOf("") }
    var type by remember { mutableStateOf("Income") }

    val income = transactions.filter { it.type == "Income" }.sumOf { it.amount }
    val expense = transactions.filter { it.type == "Expense" }.sumOf { it.amount }

    MaterialTheme {
        Scaffold { padding ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                item {
                    Text("My Daily Hisab", style = MaterialTheme.typography.headlineMedium)
                    Text("Welcome, Sujan Sarker")
                    Spacer(Modifier.height(12.dp))
                    Text("Total Income: ₹$income")
                    Text("Total Expenses: ₹$expense")
                    Text("Current Balance: ₹${income - expense}")
                    Spacer(Modifier.height(20.dp))
                    Text("Add Transaction", style = MaterialTheme.typography.titleLarge)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(onClick = { type = "Income" }) { Text("Income") }
                        Button(onClick = { type = "Expense" }) { Text("Expense") }
                    }
                    OutlinedTextField(
                        amount, { amount = it },
                        label = { Text("Amount (₹)") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        date, { date = it },
                        label = { Text("Date") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        category, { category = it },
                        label = { Text("Category") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        method, { method = it },
                        label = { Text("Payment Method") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        description, { description = it },
                        label = { Text("Description / Reason") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Button(
                        onClick = {
                            val value = amount.toDoubleOrNull()
                            if (value != null && value > 0 &&
                                category.isNotBlank() &&
                                description.isNotBlank()
                            ) {
                                transactions.add(
                                    Transaction(type, value, date, category, method, description)
                                )
                                amount = ""
                                category = ""
                                description = ""
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Save Transaction")
                    }
                    Spacer(Modifier.height(20.dp))
                    Text("Transaction History", style = MaterialTheme.typography.titleLarge)
                }
                items(transactions) { item ->
                    Card(Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(12.dp)) {
                            Text("${item.type}: ₹${item.amount}")
                            Text("${item.date} • ${item.category}")
                            Text("${item.method} • ${item.description}")
                        }
                    }
                }
            }
        }
    }
}
