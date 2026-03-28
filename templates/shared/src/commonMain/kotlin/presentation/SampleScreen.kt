package {{PACKAGE_NAME}}.presentation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import {{PACKAGE_NAME}}.model.SampleModel
import org.koin.compose.koinInject

@Composable
fun SampleScreen(
    onItemClick: (Int) -> Unit = {}
) {
    val viewModel: SampleViewModel = koinInject()
    val samples by viewModel.samples.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()

    var showDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("{{APP_NAME}}") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showDialog = true }) {
                Icon(Icons.Default.Add, contentDescription = "Add Sample")
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when {
                isLoading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
                error != null -> {
                    Column(
                        modifier = Modifier.align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = error ?: "",
                            color = MaterialTheme.colors.error
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Button(onClick = { viewModel.loadSamples() }) {
                            Text("Retry")
                        }
                    }
                }
                samples.isEmpty() -> {
                    Text(
                        text = "No samples yet. Tap + to add one.",
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
                else -> {
                    SampleList(
                        samples = samples,
                        onItemClick = onItemClick,
                        onDelete = { viewModel.deleteSample(it.id) }
                    )
                }
            }
        }
    }

    if (showDialog) {
        AddSampleDialog(
            onDismiss = { showDialog = false },
            onAdd = { name, description ->
                viewModel.addSample(name, description)
                showDialog = false
            }
        )
    }
}

@Composable
private fun SampleList(
    samples: List<SampleModel>,
    onItemClick: (Int) -> Unit,
    onDelete: (SampleModel) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(samples, key = { it.id }) { sample ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onItemClick(sample.id) },
                elevation = 2.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = sample.name,
                            style = MaterialTheme.typography.h6
                        )
                        Text(
                            text = sample.description,
                            style = MaterialTheme.typography.body2
                        )
                    }
                    IconButton(onClick = { onDelete(sample) }) {
                        Icon(
                            Icons.Default.Delete,
                            contentDescription = "Delete"
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun AddSampleDialog(
    onDismiss: () -> Unit,
    onAdd: (name: String, description: String) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add Sample") },
        text = {
            Column {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Name") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Description") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = { onAdd(name, description) },
                enabled = name.isNotBlank()
            ) {
                Text("Add")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}
