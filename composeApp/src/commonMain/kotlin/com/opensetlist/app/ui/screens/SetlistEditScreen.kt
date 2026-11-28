package com.opensetlist.app.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.opensetlist.app.AppStrings
import com.opensetlist.app.data.combineDateAndTime
import com.opensetlist.app.data.formatEpochTime
import com.opensetlist.app.data.fromDatePickerMillis
import com.opensetlist.app.data.parseClockTime
import com.opensetlist.app.data.toDatePickerMillis
import com.opensetlist.app.model.Setlist

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SetlistEditScreen(
    setlist: Setlist?,
    onSave: (name: String, date: Long, location: String) -> Unit,
    modifier: Modifier = Modifier
) {
    key(setlist?.id) {
        var name by remember { mutableStateOf(setlist?.name ?: "") }
        var location by remember { mutableStateOf(setlist?.location ?: "") }
        val initialDate = setlist?.date?.takeIf { it > 0 }
        val datePickerState = rememberDatePickerState(
            initialSelectedDateMillis = initialDate?.let { toDatePickerMillis(fromDatePickerMillis(it)) }
        )
        val clock = initialDate?.let { parseClockTime(formatEpochTime(it)) }
        val timePickerState = rememberTimePickerState(
            initialHour = clock?.first ?: 0,
            initialMinute = clock?.second ?: 0,
            is24Hour = true
        )

        Column(
            modifier = modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text(AppStrings.titleLabel) },
                placeholder = { Text(AppStrings.name) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = location,
                onValueChange = { location = it },
                label = { Text(AppStrings.locationLabel) },
                placeholder = { Text(AppStrings.locationPlaceholder) },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp)
            )
            DatePicker(
                state = datePickerState,
                title = { Text(AppStrings.dateLabel, modifier = Modifier.padding(top = 8.dp, start = 24.dp)) },
                showModeToggle = false,
                modifier = Modifier.padding(top = 8.dp)
            )
            if (datePickerState.selectedDateMillis != null) {
                TextButton(onClick = { datePickerState.selectedDateMillis = null }) {
                    Text(AppStrings.clearDate)
                }
            }
            Text(
                text = AppStrings.timeLabel,
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(top = 8.dp, start = 24.dp)
            )
            TimePicker(
                state = timePickerState,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = {
                    val date = datePickerState.selectedDateMillis?.let { selected ->
                        combineDateAndTime(selected, timePickerState.hour, timePickerState.minute)
                    } ?: 0L
                    onSave(name.trim(), date, location.trim())
                },
                enabled = name.isNotBlank(),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(AppStrings.save)
            }
        }
    }
}
