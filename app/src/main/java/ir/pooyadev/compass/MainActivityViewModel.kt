package ir.pooyadev.compass

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class MainActivityViewModel @Inject constructor(
    application: Application,
    private val compassSensorManager: CompassSensorManager
) :
    AndroidViewModel(application) {

    val compassState: StateFlow<CompassUiState> =
        compassSensorManager.directionFlow
            .map { direction ->
                CompassUiState(
                    direction = direction,
                    directionName = CompassDirection.fromDirection(direction).diName
                )
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = CompassUiState(0f, "N")
            )

    fun startCompass() {
        compassSensorManager.start()
    }

    fun stopCompass() {
        compassSensorManager.stop()
    }

}