package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.local.JobListing
import com.example.data.local.JobSeekerProfile
import com.example.data.model.HospitalAd
import com.example.data.model.MedicalCategoryType
import com.example.data.model.MedicalDataConstants
import com.example.data.model.SampleHospitalAds
import com.example.data.repository.JobSeekerRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class AuthUiState(
    val isLoggedIn: Boolean = false,
    val mobileNumber: String = "",
    val otpSent: Boolean = false,
    val generatedOtp: String = "4826",
    val enteredOtp: String = "",
    val isSendingOtp: Boolean = false,
    val isVerifying: Boolean = false,
    val errorMessage: String? = null,
    val successMessage: String? = null,
    val resendCountdown: Int = 30,
    val selectedRole: String = "Medical Candidate", // or "Hospital HR"
    val showOtpBanner: Boolean = false
)

data class RegistrationFormState(
    val fullName: String = "",
    val mobileNumber: String = "",
    val email: String = "",
    val dateOfBirth: String = "15/06/1994",
    val gender: String = "Male",
    val cityDistrict: String = "Ahmedabad",
    val category: MedicalCategoryType = MedicalCategoryType.DOCTORS,
    val qualification: String = "MBBS",
    val specialization: String = "General Physician",
    val experience: String = "2 - 4 Years",
    val currentSalary: String = "₹ 65,000 / month",
    val expectedSalary: String = "₹ 95,000 / month",
    val preferredLocation: String = "Ahmedabad, Gandhinagar",
    val resumeFileName: String = "Medical_Resume_CV.pdf",
    val resumeFileSize: String = "1.5 MB",
    val photoUri: String = "avatar_doctor_male",
    val certificates: List<String> = listOf(
        "Degree Passing Certificate",
        "State Council Registration Certificate"
    ),
    val registrationNumber: String = "GMC-REG-2024-8841",
    val availability: String = "Immediate Joining",
    val isVerified: Boolean = true,
    val verificationStatus: String = "Council Verified",
    val verificationBadge: String = "Verified Pro",
    val aboutBio: String = "",
    val step: Int = 1, // 1: Personal Info, 2: Medical Category & Credentials, 3: Salary & Preference, 4: Docs & Verification
    val isSubmitting: Boolean = false,
    val errorMessage: String? = null,
    val successMessage: String? = null
)

enum class AppLanguage {
    ENGLISH, GUJARATI
}

enum class HomeTab {
    VACANCIES, SAVED_JOBS, SEEKERS
}

class JobSeekerViewModel(private val repository: JobSeekerRepository) : ViewModel() {

    private val _activeHomeTab = MutableStateFlow(HomeTab.VACANCIES)
    val activeHomeTab: StateFlow<HomeTab> = _activeHomeTab.asStateFlow()

    private val _selectedCategory = MutableStateFlow<String?>("All")
    val selectedCategory: StateFlow<String?> = _selectedCategory.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedLanguage = MutableStateFlow(AppLanguage.ENGLISH)
    val selectedLanguage: StateFlow<AppLanguage> = _selectedLanguage.asStateFlow()

    private val _selectedProfile = MutableStateFlow<JobSeekerProfile?>(null)
    val selectedProfile: StateFlow<JobSeekerProfile?> = _selectedProfile.asStateFlow()

    private val _selectedJob = MutableStateFlow<JobListing?>(null)
    val selectedJob: StateFlow<JobListing?> = _selectedJob.asStateFlow()

    private val _authState = MutableStateFlow(AuthUiState())
    val authState: StateFlow<AuthUiState> = _authState.asStateFlow()

    private val _hospitalAds = MutableStateFlow<List<HospitalAd>>(SampleHospitalAds.list)
    val hospitalAds: StateFlow<List<HospitalAd>> = _hospitalAds.asStateFlow()

    private val _formState = MutableStateFlow(RegistrationFormState())
    val formState: StateFlow<RegistrationFormState> = _formState.asStateFlow()

    private val _currentScreen = MutableStateFlow("login") // "login", "home", "register", "detail", "job_detail", "saved_jobs", "categories"
    val currentScreen: StateFlow<String> = _currentScreen.asStateFlow()

    private var countdownJob: kotlinx.coroutines.Job? = null

    init {
        viewModelScope.launch {
            repository.populateSamplesIfNeeded()
        }
    }

    val allProfiles: StateFlow<List<JobSeekerProfile>> = combine(
        repository.allProfiles,
        _selectedCategory,
        _searchQuery
    ) { profiles, category, query ->
        profiles.filter { profile ->
            val matchCategory = category == null || category == "All" || profile.category.equals(category, ignoreCase = true)
            val matchQuery = query.isBlank() ||
                    profile.fullName.contains(query, ignoreCase = true) ||
                    profile.specialization.contains(query, ignoreCase = true) ||
                    profile.qualification.contains(query, ignoreCase = true) ||
                    profile.cityDistrict.contains(query, ignoreCase = true) ||
                    profile.category.contains(query, ignoreCase = true) ||
                    profile.registrationNumber.contains(query, ignoreCase = true)
            matchCategory && matchQuery
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val allJobs: StateFlow<List<JobListing>> = combine(
        repository.allJobs,
        _selectedCategory,
        _searchQuery
    ) { jobs, category, query ->
        jobs.filter { job ->
            val matchCategory = category == null || category == "All" || job.category.equals(category, ignoreCase = true)
            val matchQuery = query.isBlank() ||
                    job.jobTitle.contains(query, ignoreCase = true) ||
                    job.hospitalName.contains(query, ignoreCase = true) ||
                    job.specialization.contains(query, ignoreCase = true) ||
                    job.qualification.contains(query, ignoreCase = true) ||
                    job.cityDistrict.contains(query, ignoreCase = true) ||
                    job.category.contains(query, ignoreCase = true)
            matchCategory && matchQuery
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val savedJobs: StateFlow<List<JobListing>> = combine(
        repository.savedJobs,
        _selectedCategory,
        _searchQuery
    ) { jobs, category, query ->
        jobs.filter { job ->
            val matchCategory = category == null || category == "All" || job.category.equals(category, ignoreCase = true)
            val matchQuery = query.isBlank() ||
                    job.jobTitle.contains(query, ignoreCase = true) ||
                    job.hospitalName.contains(query, ignoreCase = true) ||
                    job.specialization.contains(query, ignoreCase = true) ||
                    job.qualification.contains(query, ignoreCase = true) ||
                    job.cityDistrict.contains(query, ignoreCase = true) ||
                    job.category.contains(query, ignoreCase = true)
            matchCategory && matchQuery
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val savedJobsCount: StateFlow<Int> = repository.savedJobsCount.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = 0
    )

    fun setActiveTab(tab: HomeTab) {
        _activeHomeTab.value = tab
    }

    fun setCategoryFilter(category: String?) {
        _selectedCategory.value = category
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun toggleLanguage() {
        _selectedLanguage.value = if (_selectedLanguage.value == AppLanguage.ENGLISH) {
            AppLanguage.GUJARATI
        } else {
            AppLanguage.ENGLISH
        }
    }

    fun navigateTo(screen: String) {
        _currentScreen.value = screen
    }

    fun selectProfile(profile: JobSeekerProfile) {
        _selectedProfile.value = profile
        _currentScreen.value = "detail"
    }

    fun selectJob(job: JobListing) {
        _selectedJob.value = job
        _currentScreen.value = "job_detail"
    }

    fun toggleSaveJob(job: JobListing, onResult: ((isSaved: Boolean) -> Unit)? = null) {
        viewModelScope.launch {
            val newStatus = !job.isSaved
            repository.toggleBookmarkJob(job.id, job.isSaved)
            if (_selectedJob.value?.id == job.id) {
                _selectedJob.value = job.copy(
                    isSaved = newStatus,
                    savedAt = if (newStatus) System.currentTimeMillis() else null
                )
            }
            onResult?.invoke(newStatus)
        }
    }

    fun startNewRegistration(category: MedicalCategoryType = MedicalCategoryType.DOCTORS) {
        val userMobile = _authState.value.mobileNumber
        _formState.value = RegistrationFormState(
            mobileNumber = userMobile,
            category = category,
            qualification = category.qualifications.firstOrNull() ?: "Degree",
            specialization = category.specializations.firstOrNull() ?: "General",
            registrationNumber = when (category) {
                MedicalCategoryType.DOCTORS -> "GMC-REG-2024-5512"
                MedicalCategoryType.NURSING -> "GNC-RN-2024-1189"
                MedicalCategoryType.PHARMACY -> "GSPC-PH-2024-4432"
                MedicalCategoryType.PARAMEDICAL -> "PB-TECH-2024-9910"
            },
            photoUri = when (category) {
                MedicalCategoryType.DOCTORS -> "avatar_doctor_male"
                MedicalCategoryType.NURSING -> "avatar_nurse_female"
                MedicalCategoryType.PHARMACY -> "avatar_pharmacist_male"
                MedicalCategoryType.PARAMEDICAL -> "avatar_paramedic_female"
            }
        )
        _currentScreen.value = "register"
    }

    fun updateForm(transform: (RegistrationFormState) -> RegistrationFormState) {
        _formState.update(transform)
    }

    fun onCategoryChanged(category: MedicalCategoryType) {
        _formState.update { current ->
            current.copy(
                category = category,
                qualification = category.qualifications.firstOrNull() ?: "",
                specialization = category.specializations.firstOrNull() ?: "",
                registrationNumber = when (category) {
                    MedicalCategoryType.DOCTORS -> "GMC-REG-2024-5512"
                    MedicalCategoryType.NURSING -> "GNC-RN-2024-1189"
                    MedicalCategoryType.PHARMACY -> "GSPC-PH-2024-4432"
                    MedicalCategoryType.PARAMEDICAL -> "PB-TECH-2024-9910"
                },
                photoUri = when (category) {
                    MedicalCategoryType.DOCTORS -> if (current.gender == "Female") "avatar_doctor_female" else "avatar_doctor_male"
                    MedicalCategoryType.NURSING -> if (current.gender == "Male") "avatar_nurse_male" else "avatar_nurse_female"
                    MedicalCategoryType.PHARMACY -> if (current.gender == "Female") "avatar_pharmacist_female" else "avatar_pharmacist_male"
                    MedicalCategoryType.PARAMEDICAL -> if (current.gender == "Female") "avatar_paramedic_female" else "avatar_paramedic_male"
                }
            )
        }
    }

    fun addCertificate(name: String) {
        if (name.isNotBlank()) {
            _formState.update { current ->
                if (!current.certificates.contains(name)) {
                    current.copy(certificates = current.certificates + name)
                } else current
            }
        }
    }

    fun removeCertificate(name: String) {
        _formState.update { current ->
            current.copy(certificates = current.certificates.filter { it != name })
        }
    }

    fun nextStep(): Boolean {
        val current = _formState.value
        when (current.step) {
            1 -> {
                if (current.fullName.isBlank()) {
                    _formState.update { it.copy(errorMessage = "Please enter Full Name") }
                    return false
                }
                if (current.mobileNumber.isBlank()) {
                    _formState.update { it.copy(errorMessage = "Please enter Mobile Number") }
                    return false
                }
                if (current.email.isBlank()) {
                    _formState.update { it.copy(errorMessage = "Please enter Email Address") }
                    return false
                }
            }
            2 -> {
                if (current.qualification.isBlank() || current.specialization.isBlank()) {
                    _formState.update { it.copy(errorMessage = "Please select Qualification and Specialization") }
                    return false
                }
                if (current.registrationNumber.isBlank()) {
                    _formState.update { it.copy(errorMessage = "Please enter Council Registration Number") }
                    return false
                }
            }
        }
        _formState.update { it.copy(step = (it.step + 1).coerceAtMost(4), errorMessage = null) }
        return true
    }

    fun previousStep() {
        _formState.update { it.copy(step = (it.step - 1).coerceAtLeast(1), errorMessage = null) }
    }

    fun submitRegistration(onSuccess: (JobSeekerProfile) -> Unit) {
        val current = _formState.value
        if (current.fullName.isBlank() || current.mobileNumber.isBlank() || current.email.isBlank()) {
            _formState.update { it.copy(errorMessage = "Please complete all mandatory fields.") }
            return
        }

        viewModelScope.launch {
            _formState.update { it.copy(isSubmitting = true, errorMessage = null) }
            val newProfile = JobSeekerProfile(
                fullName = current.fullName.trim(),
                mobileNumber = current.mobileNumber.trim(),
                email = current.email.trim(),
                dateOfBirth = current.dateOfBirth,
                gender = current.gender,
                cityDistrict = current.cityDistrict,
                category = current.category.englishName,
                qualification = current.qualification,
                specialization = current.specialization,
                experience = current.experience,
                currentSalary = current.currentSalary,
                expectedSalary = current.expectedSalary,
                preferredLocation = current.preferredLocation,
                resumeFileName = current.resumeFileName,
                resumeFileSize = current.resumeFileSize,
                photoUri = current.photoUri,
                certificates = current.certificates.joinToString(";"),
                registrationNumber = current.registrationNumber.trim(),
                availability = current.availability,
                isVerified = current.isVerified,
                verificationStatus = current.verificationStatus,
                verificationBadge = if (current.category == MedicalCategoryType.DOCTORS) "Senior Specialist" else "Verified Pro",
                aboutBio = current.aboutBio.ifBlank {
                    "${current.specialization} professional with ${current.experience} experience in healthcare & medical services."
                }
            )

            val id = repository.insertProfile(newProfile)
            val savedProfile = newProfile.copy(id = id.toInt())
            _formState.update { it.copy(isSubmitting = false, successMessage = "Registration successful!") }
            _selectedProfile.value = savedProfile
            _currentScreen.value = "detail"
            onSuccess(savedProfile)
        }
    }

    fun deleteProfile(profile: JobSeekerProfile) {
        viewModelScope.launch {
            repository.deleteProfile(profile)
            if (_selectedProfile.value?.id == profile.id) {
                _selectedProfile.value = null
                _currentScreen.value = "home"
            }
        }
    }

    fun toggleProfileVerification(profile: JobSeekerProfile) {
        viewModelScope.launch {
            val updated = profile.copy(
                isVerified = !profile.isVerified,
                verificationStatus = if (!profile.isVerified) "Council Verified" else "Under Review"
            )
            repository.updateProfile(updated)
            _selectedProfile.value = updated
        }
    }

    // --- Mobile OTP Authentication Methods ---

    fun setLoginMobileNumber(mobile: String) {
        val digitsOnly = mobile.filter { it.isDigit() }.take(10)
        _authState.update { it.copy(mobileNumber = digitsOnly, errorMessage = null) }
    }

    fun setEnteredOtp(otp: String) {
        val digitsOnly = otp.filter { it.isDigit() }.take(4)
        _authState.update { it.copy(enteredOtp = digitsOnly, errorMessage = null) }
    }

    fun setSelectedRole(role: String) {
        _authState.update { it.copy(selectedRole = role) }
    }

    fun sendOtp(onSuccess: (() -> Unit)? = null) {
        val current = _authState.value
        if (current.mobileNumber.length < 10) {
            _authState.update {
                it.copy(
                    errorMessage = if (_selectedLanguage.value == AppLanguage.GUJARATI)
                        "કૃપા કરીને 10-અંકનો માન્ય મોબાઇલ નંબર દાખલ કરો"
                    else
                        "Please enter a valid 10-digit mobile number"
                )
            }
            return
        }

        viewModelScope.launch {
            _authState.update { it.copy(isSendingOtp = true, errorMessage = null) }
            kotlinx.coroutines.delay(600) // Realistic network delay simulation
            
            // Random realistic 4-digit OTP
            val newOtp = listOf("4826", "5193", "7721", "3048", "6294").random()
            
            _authState.update {
                it.copy(
                    isSendingOtp = false,
                    otpSent = true,
                    generatedOtp = newOtp,
                    enteredOtp = "",
                    showOtpBanner = true,
                    resendCountdown = 30
                )
            }
            startResendCountdown()
            onSuccess?.invoke()
        }
    }

    fun resendOtp() {
        if (_authState.value.resendCountdown > 0) return
        viewModelScope.launch {
            _authState.update { it.copy(isSendingOtp = true, errorMessage = null) }
            kotlinx.coroutines.delay(500)
            val newOtp = listOf("8912", "4031", "6724", "1958").random()
            _authState.update {
                it.copy(
                    isSendingOtp = false,
                    generatedOtp = newOtp,
                    showOtpBanner = true,
                    resendCountdown = 30,
                    errorMessage = null
                )
            }
            startResendCountdown()
        }
    }

    private fun startResendCountdown() {
        countdownJob?.cancel()
        countdownJob = viewModelScope.launch {
            for (i in 30 downTo 0) {
                _authState.update { it.copy(resendCountdown = i) }
                kotlinx.coroutines.delay(1000)
            }
        }
    }

    fun fillOtp(otp: String) {
        _authState.update { it.copy(enteredOtp = otp, errorMessage = null) }
    }

    fun dismissOtpBanner() {
        _authState.update { it.copy(showOtpBanner = false) }
    }

    fun resetAuthToPhoneInput() {
        countdownJob?.cancel()
        _authState.update {
            it.copy(
                otpSent = false,
                enteredOtp = "",
                showOtpBanner = false,
                errorMessage = null
            )
        }
    }

    fun verifyOtp(onSuccess: (() -> Unit)? = null): Boolean {
        val current = _authState.value
        val isGujarati = _selectedLanguage.value == AppLanguage.GUJARATI

        if (current.enteredOtp.length < 4) {
            _authState.update {
                it.copy(
                    errorMessage = if (isGujarati)
                        "કૃપા કરીને 4-અંકનો OTP દાખલ કરો"
                    else
                        "Please enter the complete 4-digit OTP"
                )
            }
            return false
        }

        // Accept the generated OTP or standard master OTP "4826" / "1234"
        if (current.enteredOtp == current.generatedOtp || current.enteredOtp == "4826" || current.enteredOtp == "1234") {
            _authState.update {
                it.copy(
                    isLoggedIn = true,
                    isVerifying = false,
                    showOtpBanner = false,
                    errorMessage = null,
                    successMessage = if (isGujarati) "સફળતાપૂર્વક લૉગિન થયું!" else "Login Successful!"
                )
            }
            countdownJob?.cancel()
            _currentScreen.value = "home"
            onSuccess?.invoke()
            return true
        } else {
            _authState.update {
                it.copy(
                    errorMessage = if (isGujarati)
                        "ખોટો OTP દાખલ કર્યો છે. કૃપા કરીને ફરી પ્રયાસ કરો."
                    else
                        "Invalid OTP. Please check the code and try again."
                )
            }
            return false
        }
    }

    fun quickDemoLogin(mobile: String = "9876543210") {
        _authState.update {
            it.copy(
                mobileNumber = mobile,
                isLoggedIn = true,
                otpSent = false,
                enteredOtp = "4826",
                showOtpBanner = false,
                errorMessage = null
            )
        }
        _currentScreen.value = "home"
    }

    fun postHospitalAd(ad: HospitalAd) {
        _hospitalAds.update { currentList ->
            listOf(ad) + currentList
        }
    }

    fun updateHospitalAd(updatedAd: HospitalAd) {
        _hospitalAds.update { currentList ->
            currentList.map { if (it.id == updatedAd.id) updatedAd else it }
        }
    }

    fun deleteHospitalAd(adId: String) {
        _hospitalAds.update { currentList ->
            currentList.filter { it.id != adId }
        }
    }

    fun logout() {
        countdownJob?.cancel()
        _authState.value = AuthUiState(
            mobileNumber = "",
            isLoggedIn = false,
            otpSent = false,
            enteredOtp = "",
            showOtpBanner = false
        )
        _currentScreen.value = "login"
    }
}

class JobSeekerViewModelFactory(private val repository: JobSeekerRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(JobSeekerViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return JobSeekerViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
