package {{PACKAGE_NAME}}.presentation

import {{PACKAGE_NAME}}.domain.GetSamplesUseCase
import {{PACKAGE_NAME}}.domain.AddSampleUseCase
import {{PACKAGE_NAME}}.domain.DeleteSampleUseCase
import {{PACKAGE_NAME}}.model.SampleModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

class SampleViewModel(
    private val getSamplesUseCase: GetSamplesUseCase,
    private val addSampleUseCase: AddSampleUseCase,
    private val deleteSampleUseCase: DeleteSampleUseCase
) : ViewModel() {

    private val _samples = MutableStateFlow<List<SampleModel>>(emptyList())
    val samples: StateFlow<List<SampleModel>> = _samples.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    init {
        loadSamples()
    }

    fun loadSamples() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            getSamplesUseCase()
                .catch { e ->
                    _error.value = e.message ?: "Unknown error"
                    _isLoading.value = false
                }
                .collect { list ->
                    _samples.value = list
                    _isLoading.value = false
                }
        }
    }

    fun addSample(name: String, description: String) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                addSampleUseCase(name, description)
                loadSamples()
            } catch (e: Exception) {
                _error.value = e.message ?: "Failed to add sample"
                _isLoading.value = false
            }
        }
    }

    fun getSampleById(id: Int): SampleModel? {
        return _samples.value.find { it.id == id }
    }

    fun deleteSample(id: Int) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                deleteSampleUseCase(id)
                loadSamples()
            } catch (e: Exception) {
                _error.value = e.message ?: "Failed to delete sample"
                _isLoading.value = false
            }
        }
    }
}
