package com.example.cartshare.features.group.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cartshare.features.auth.domain.model.User
import com.example.cartshare.features.auth.domain.usecase.GetCurrentUserUseCase
import com.example.cartshare.features.group.domain.model.ShoppingListItem
import com.example.cartshare.features.group.domain.usecase.AddShoppingListItemUseCase
import com.example.cartshare.features.group.domain.usecase.SearchProductsUseCase
import com.example.cartshare.features.product.domain.model.MeasurementType
import com.example.cartshare.features.product.domain.model.Product
import com.example.cartshare.features.product.domain.usecase.GetAllMeasurementTypesUseCase
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.Instant

data class AddShoppingListItemUiState(
    val itemName: String = "",
    val quantity: String = "",
    val selectedMeasurementType: MeasurementType? = null,
    val measurementTypes: List<MeasurementType> = emptyList(),
    val note: String = "",
    val isUrgent: Boolean = false,
    val isOptional: Boolean = false,
    val isLoadingMeasurementTypes: Boolean = false,
    val error: String? = null,
    val isItemAddedSuccessfully: Boolean = false,
    val isMeasurementDropdownExpanded: Boolean = false,
    val isProductDropdownExpanded: Boolean = false,
    val productsDropdown: List<Product> = emptyList(),
    val selectedProduct: Product? = null,
)

class AddShoppingListItemViewModel(
    private val addShoppingListItemUseCase: AddShoppingListItemUseCase,
    private val getAllMeasurementTypesUseCase: GetAllMeasurementTypesUseCase,
    private val getCurrentUserUseCase: GetCurrentUserUseCase,
    private val searchProductsUseCase: SearchProductsUseCase,
) : ViewModel() {
    private val _uiState = MutableStateFlow(AddShoppingListItemUiState())
    val uiState: StateFlow<AddShoppingListItemUiState> = _uiState

    init {
        loadMeasurementTypes()
    }

    fun onItemNameChanged(name: String) {
        _uiState.value = _uiState.value.copy(itemName = name, isProductDropdownExpanded = true, error = null)
        onProductSearch(name)
    }

    fun onQuantityChanged(quantity: String) {
        _uiState.value = _uiState.value.copy(quantity = quantity, error = null)
    }

    fun onMeasurementTypeSelected(measurementType: MeasurementType?) {
        _uiState.value = _uiState.value.copy(selectedMeasurementType = measurementType, isMeasurementDropdownExpanded = false, error = null)
    }

    fun onNoteChanged(note: String) {
        _uiState.value = _uiState.value.copy(note = note, error = null)
    }

    fun onIsUrgentChanged(isUrgent: Boolean) {
        _uiState.value = _uiState.value.copy(isUrgent = isUrgent, error = null)
    }

    fun onIsOptionalChanged(isOptional: Boolean) {
        _uiState.value = _uiState.value.copy(isOptional = isOptional, error = null)
    }

    fun onMeasurementDropdownExpandedChanged(isExpanded: Boolean) {
        _uiState.value = _uiState.value.copy(isMeasurementDropdownExpanded = isExpanded)
    }

    fun onMeasurementDropdownDismiss() {
        _uiState.value = _uiState.value.copy(isMeasurementDropdownExpanded = false)
    }

    fun onProductDropdownExpandedChanged(isExpanded: Boolean) {
        if (!isExpanded || (_uiState.value.measurementTypes.isNotEmpty())) {
            _uiState.value = _uiState.value.copy(isProductDropdownExpanded = isExpanded)
        }
    }

    fun onProductDropdownDismiss() {
        _uiState.value = _uiState.value.copy(isProductDropdownExpanded = false)
    }

    fun onProductSelected(product: Product) {
        _uiState.value =
            _uiState.value.copy(
                isProductDropdownExpanded = false,
                selectedProduct = product,
                itemName = product.name,
            )
        if (product.defaultMeasurementType != null) {
            onMeasurementTypeSelected(product.defaultMeasurementType)
        }
    }

    private var searchJob: Job? = null

    private fun onProductSearch(prefix: String) {
        searchJob?.cancel()
        searchJob =
            viewModelScope.launch {
                val products = searchProductsUseCase(prefix)
                _uiState.update { it.copy(productsDropdown = products) }
            }
    }

    private fun loadMeasurementTypes() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoadingMeasurementTypes = true, error = null) }
            try {
                val measurementTypes = getAllMeasurementTypesUseCase()
                _uiState.update {
                    it.copy(
                        measurementTypes = measurementTypes,
                        isLoadingMeasurementTypes = false,
                        error = null,
                    )
                }
            } catch (e: Exception) {
                _uiState.update { it.copy(isLoadingMeasurementTypes = false, error = e.message) }
            }
        }
    }

    fun addShoppingListItem(groupId: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(error = null, isItemAddedSuccessfully = false) }
            try {
                val itemName = _uiState.value.itemName
                val quantity = _uiState.value.quantity.toFloatOrNull() ?: 0F
                val measurementType = _uiState.value.selectedMeasurementType
                val note = _uiState.value.note

                val addedByUser: User = getCurrentUserUseCase() ?: throw Exception("User not found")
                val isUrgent = _uiState.value.isUrgent
                val isOptional = _uiState.value.isOptional

                val shoppingListItem =
                    ShoppingListItem(
                        id = "",
                        product = null,
                        name = itemName,
                        quantity = quantity,
                        measurementType = measurementType,
                        note = note,
                        isPurchased = false,
                        addedByUser = addedByUser,
                        purchasedByUser = null,
                        addedAt = Instant.now(),
                        purchasedAt = null,
                        urgent = isUrgent,
                        optional = isOptional,
                    )

                addShoppingListItemUseCase(groupId, shoppingListItem)
                _uiState.update { it.copy(isItemAddedSuccessfully = true) }
                Log.d("ShoppingListViewModel", "Item added successfully")
            } catch (e: Exception) {
                _uiState.update { it.copy(error = e.message) }
                Log.d("ShoppingListViewModel", "ERROR $e.message")
            }
        }
    }
}
