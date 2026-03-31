package dev.vengateshm.adaptivetodolist.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.vengateshm.adaptivetodolist.data.local.TaskEntity
import dev.vengateshm.adaptivetodolist.ui.components.AddTaskInput
import dev.vengateshm.adaptivetodolist.ui.components.TaskItem
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    viewModel: TaskViewModel,
    windowWidthSizeClass: WindowWidthSizeClass
) {
    val tasks by viewModel.tasks.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Adaptive To-Do List") }
            )
        }
    ) { innerPadding ->
        when (windowWidthSizeClass) {
            WindowWidthSizeClass.Compact -> {
                CompactLayout(
                    tasks = tasks,
                    onAddTask = viewModel::addTask,
                    onToggleTask = viewModel::toggleTaskCompletion,
                    onDeleteTask = viewModel::deleteTask,
                    modifier = Modifier.padding(innerPadding)
                )
            }
            else -> {
                ExpandedLayout(
                    tasks = tasks,
                    onAddTask = viewModel::addTask,
                    onToggleTask = viewModel::toggleTaskCompletion,
                    onDeleteTask = viewModel::deleteTask,
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }
    }
}

@Composable
fun CompactLayout(
    tasks: List<TaskEntity>,
    onAddTask: (String) -> Unit,
    onToggleTask: (TaskEntity) -> Unit,
    onDeleteTask: (TaskEntity) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxSize()) {
        AddTaskInput(onAddTask = onAddTask)
        TaskList(
            tasks = tasks,
            onToggleTask = onToggleTask,
            onDeleteTask = onDeleteTask,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
fun ExpandedLayout(
    tasks: List<TaskEntity>,
    onAddTask: (String) -> Unit,
    onToggleTask: (TaskEntity) -> Unit,
    onDeleteTask: (TaskEntity) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(modifier = modifier.fillMaxSize()) {
        Column(modifier = Modifier.weight(1f).fillMaxHeight()) {
            Text(
                text = "Add Task",
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(16.dp)
            )
            AddTaskInput(onAddTask = onAddTask)
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Instructions",
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(16.dp)
            )
            Text(
                text = "Use the input above to add new tasks. Check them off as you complete them!",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }
        VerticalDivider()
        Column(modifier = Modifier.weight(1.5f).fillMaxHeight()) {
            Text(
                text = "Your Tasks",
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(16.dp)
            )
            TaskList(
                tasks = tasks,
                onToggleTask = onToggleTask,
                onDeleteTask = onDeleteTask,
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}

@Composable
fun TaskList(
    tasks: List<TaskEntity>,
    onToggleTask: (TaskEntity) -> Unit,
    onDeleteTask: (TaskEntity) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp)
    ) {
        items(tasks, key = { it.id }) { task ->
            TaskItem(
                title = task.title,
                isCompleted = task.isCompleted,
                onCheckedChange = { onToggleTask(task) },
                onDeleteClick = { onDeleteTask(task) }
            )
        }
    }
}
