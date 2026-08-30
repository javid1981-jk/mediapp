package com.example.ui.screens

import android.app.DatePickerDialog
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AttachFile
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CloudUpload
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Healing
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.LocalPharmacy
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.UploadFile
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.JobSeekerProfile
import com.example.data.model.MedicalCategoryType
import com.example.data.model.MedicalDataConstants
import com.example.ui.components.DigitalMedicalIdCard
import com.example.ui.components.MedicalAvatar
import com.example.ui.components.MedicalStepProgress
import com.example.ui.theme.SleekPurpleDark
import com.example.ui.theme.SleekPurplePrimary
import com.example.ui.theme.VerifiedGreen
import com.example.ui.viewmodel.AppLanguage
import com.example.ui.viewmodel.JobSeekerViewModel
import java.util.Calendar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistrationScreen(
    viewModel: JobSeekerViewModel,
    onBack: () -> Unit,
    onSuccess: (JobSeekerProfile) -> Unit,
    modifier: Modifier = Modifier
) {
    val formState by viewModel.formState.collectAsState()
    val language by viewModel.selectedLanguage.collectAsState()
    val isGujarati = language == AppLanguage.GUJARATI

    val stepTitles = if (isGujarati) listOf(
        "વ્યક્તિગત માહિતી",
        "મેડિકલ લાયકાત",
        "પગાર અને સ્થળ",
        "દસ્તાવેજ અને વેરિફિકેશન"
    ) else listOf(
        "Personal Info",
        "Medical Credentials",
        "Salary & Preference",
        "Documents & Verification"
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = if (isGujarati) "👨⚕️ જોબ સીકર રજીસ્ટ્રેશન" else "👨⚕️ Job Seeker Registration",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (isGujarati) "મેડિકલ પ્રોફાઇલ બનાવો" else "Medical Career Profile",
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("reg_back_button")) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        },
        modifier = modifier
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background)
        ) {
            // Stepper Header
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Box(modifier = Modifier.padding(14.dp)) {
                    MedicalStepProgress(
                        currentStep = formState.step,
                        totalSteps = 4,
                        stepsTitles = stepTitles
                    )
                }
            }

            // Error Banner
            formState.errorMessage?.let { err ->
                Surface(
                    color = MaterialTheme.colorScheme.errorContainer,
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 4.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            Icons.Default.ErrorOutline,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.error
                        )
                        Text(
                            text = err,
                            color = MaterialTheme.colorScheme.onErrorContainer,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }

            // Form Body (Scrollable)
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    when (formState.step) {
                        1 -> Step1PersonalInfo(viewModel = viewModel, isGujarati = isGujarati)
                        2 -> Step2MedicalCredentials(viewModel = viewModel, isGujarati = isGujarati)
                        3 -> Step3SalaryAndPreference(viewModel = viewModel, isGujarati = isGujarati)
                        4 -> Step4DocsAndVerification(viewModel = viewModel, isGujarati = isGujarati)
                    }

                    Spacer(modifier = Modifier.height(24.dp))
                }
            }

            // Bottom Navigation Actions
            Surface(
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 6.dp,
                shadowElevation = 8.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (formState.step > 1) {
                        OutlinedButton(
                            onClick = { viewModel.previousStep() },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("form_prev_button"),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(if (isGujarati) "પાછળ" else "Previous")
                        }
                    }

                    Button(
                        onClick = {
                            if (formState.step < 4) {
                                viewModel.nextStep()
                            } else {
                                viewModel.submitRegistration(onSuccess)
                            }
                        },
                        enabled = !formState.isSubmitting,
                        modifier = Modifier
                            .weight(if (formState.step > 1) 1.5f else 1f)
                            .testTag("form_next_submit_button"),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                    ) {
                        if (formState.isSubmitting) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(20.dp),
                                color = Color.White,
                                strokeWidth = 2.dp
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(if (isGujarati) "સબમિટ થઈ રહ્યું છે..." else "Submitting...")
                        } else {
                            Text(
                                text = when (formState.step) {
                                    1 -> if (isGujarati) "આગળ (મેડિકલ વિગત)" else "Next: Credentials"
                                    2 -> if (isGujarati) "આગળ (પગાર અને સ્થળ)" else "Next: Compensation"
                                    3 -> if (isGujarati) "આગળ (દસ્તાવેજો)" else "Next: Documents"
                                    else -> if (isGujarati) "✓ પ્રોફાઇલ સબમિટ કરો" else "✓ Submit Registration"
                                },
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}

// --------------------------------------------------------------------------
// STEP 1: PERSONAL INFORMATION
// --------------------------------------------------------------------------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Step1PersonalInfo(
    viewModel: JobSeekerViewModel,
    isGujarati: Boolean
) {
    val formState by viewModel.formState.collectAsState()
    val context = LocalContext.current

    // Date Picker Dialog setup
    val calendar = Calendar.getInstance()
    val datePickerDialog = remember {
        DatePickerDialog(
            context,
            { _, year, month, dayOfMonth ->
                val formatted = String.format("%02d/%02d/%d", dayOfMonth, month + 1, year)
                viewModel.updateForm { it.copy(dateOfBirth = formatted) }
            },
            1995, 5, 15
        )
    }

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text(
            text = if (isGujarati) "1. વ્યક્તિગત માહિતી (Personal Information)"
            else "1. Personal Information",
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        // Photo Selection Avatar Row
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text(
                    text = if (isGujarati) "પ્રોફાઇલ ફોટો / અવતાર (Photo)" else "Profile Photo / Avatar",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    MedicalAvatar(
                        category = formState.category.englishName,
                        gender = formState.gender,
                        photoUri = formState.photoUri,
                        size = 64
                    )
                    Column {
                        Text(
                            text = if (isGujarati) "પ્રોફાઇલ ફોટો પસંદ કર્યો છે" else "Active Medical Avatar",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = MaterialTheme.colorScheme.primaryContainer,
                                modifier = Modifier
                                    .clickable {
                                        viewModel.updateForm {
                                            it.copy(photoUri = if (it.gender == "Female") "avatar_doc_f" else "avatar_doc_m")
                                        }
                                    }
                                    .padding(4.dp)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(Icons.Default.PhotoCamera, contentDescription = null, modifier = Modifier.size(14.dp))
                                    Text(if (isGujarati) "ફોટો અપલોડ" else "Upload Photo", fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                                }
                            }
                        }
                    }
                }
            }
        }

        // Full Name
        OutlinedTextField(
            value = formState.fullName,
            onValueChange = { value -> viewModel.updateForm { it.copy(fullName = value) } },
            label = { Text(if (isGujarati) "પૂરું નામ (Full Name) *" else "Full Name *") },
            placeholder = { Text("e.g. Dr. Rajesh Patel / Priya Shah") },
            leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("reg_fullname_input"),
            singleLine = true,
            shape = RoundedCornerShape(12.dp)
        )

        // Mobile Number
        OutlinedTextField(
            value = formState.mobileNumber,
            onValueChange = { value -> viewModel.updateForm { it.copy(mobileNumber = value) } },
            label = { Text(if (isGujarati) "મોબાઇલ નંબર (Mobile Number) *" else "Mobile Number *") },
            placeholder = { Text("e.g. +91 98250 12345") },
            leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("reg_mobile_input"),
            singleLine = true,
            shape = RoundedCornerShape(12.dp)
        )

        // Email
        OutlinedTextField(
            value = formState.email,
            onValueChange = { value -> viewModel.updateForm { it.copy(email = value) } },
            label = { Text(if (isGujarati) "ઇમેઇલ (Email) *" else "Email Address *") },
            placeholder = { Text("e.g. doctor@hospital.com") },
            leadingIcon = { Icon(Icons.Default.Email, contentDescription = null) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("reg_email_input"),
            singleLine = true,
            shape = RoundedCornerShape(12.dp)
        )

        // Date of Birth & Gender Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Date of Birth
            OutlinedTextField(
                value = formState.dateOfBirth,
                onValueChange = {},
                readOnly = true,
                label = { Text(if (isGujarati) "જન્મ તારીખ (DOB)" else "Date of Birth") },
                trailingIcon = {
                    IconButton(onClick = { datePickerDialog.show() }) {
                        Icon(Icons.Default.CalendarMonth, contentDescription = "Pick Date")
                    }
                },
                modifier = Modifier
                    .weight(1f)
                    .clickable { datePickerDialog.show() }
                    .testTag("reg_dob_input"),
                shape = RoundedCornerShape(12.dp)
            )

            // Gender Selector
            Column(modifier = Modifier.weight(1.1f)) {
                Text(
                    text = if (isGujarati) "જાતિ (Gender)" else "Gender",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    MedicalDataConstants.GENDERS.forEach { gender ->
                        val isSelected = formState.gender == gender
                        FilterChip(
                            selected = isSelected,
                            onClick = {
                                viewModel.updateForm { it.copy(gender = gender) }
                            },
                            label = { Text(gender, fontSize = 11.sp) },
                            shape = RoundedCornerShape(8.dp),
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = Color.White
                            )
                        )
                    }
                }
            }
        }

        // City / District Dropdown
        var cityDropdownExpanded by remember { mutableStateOf(false) }
        ExposedDropdownMenuBox(
            expanded = cityDropdownExpanded,
            onExpandedChange = { cityDropdownExpanded = !cityDropdownExpanded },
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedTextField(
                value = formState.cityDistrict,
                onValueChange = { value -> viewModel.updateForm { it.copy(cityDistrict = value) } },
                label = { Text(if (isGujarati) "શહેર / જિલ્લો (City / District) *" else "City / District *") },
                leadingIcon = { Icon(Icons.Default.LocationOn, contentDescription = null) },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = cityDropdownExpanded) },
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor()
                    .testTag("reg_city_input"),
                shape = RoundedCornerShape(12.dp)
            )

            ExposedDropdownMenu(
                expanded = cityDropdownExpanded,
                onDismissRequest = { cityDropdownExpanded = false }
            ) {
                MedicalDataConstants.CITIES_DISTRICTS.forEach { city ->
                    DropdownMenuItem(
                        text = { Text(city) },
                        onClick = {
                            viewModel.updateForm { it.copy(cityDistrict = city) }
                            cityDropdownExpanded = false
                        }
                    )
                }
            }
        }
    }
}

// --------------------------------------------------------------------------
// STEP 2: MEDICAL CATEGORY & CREDENTIALS
// --------------------------------------------------------------------------
@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun Step2MedicalCredentials(
    viewModel: JobSeekerViewModel,
    isGujarati: Boolean
) {
    val formState by viewModel.formState.collectAsState()

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text(
            text = if (isGujarati) "2. મેડિકલ કેટેગરી અને લાયકાત (Medical Credentials)"
            else "2. Medical Credentials & Category",
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        // Medical Category Selection (4 Categories: Doctors, Nursing, Pharmacy, Paramedical)
        Text(
            text = if (isGujarati) "મેડિકલ કેટેગરી પસંદ કરો (Select Medical Category) *"
            else "Select Medical Category *",
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            MedicalCategoryType.entries.forEach { cat ->
                val isSelected = formState.category == cat
                Surface(
                    onClick = { viewModel.onCategoryChanged(cat) },
                    shape = RoundedCornerShape(12.dp),
                    color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
                    border = androidx.compose.foundation.BorderStroke(
                        if (isSelected) 2.dp else 1.dp,
                        if (isSelected) SleekPurpleDark else MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("cat_button_${cat.name.lowercase()}")
                ) {
                    Column(
                        modifier = Modifier.padding(vertical = 10.dp, horizontal = 4.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        val icon = when (cat) {
                            MedicalCategoryType.DOCTORS -> Icons.Default.MedicalServices
                            MedicalCategoryType.NURSING -> Icons.Default.LocalHospital
                            MedicalCategoryType.PHARMACY -> Icons.Default.LocalPharmacy
                            MedicalCategoryType.PARAMEDICAL -> Icons.Default.Science
                        }
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = if (isSelected) Color.White else MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = if (isGujarati) cat.gujaratiName else cat.englishName,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface,
                            maxLines = 1
                        )
                    }
                }
            }
        }

        // Council Registration Number
        OutlinedTextField(
            value = formState.registrationNumber,
            onValueChange = { value -> viewModel.updateForm { it.copy(registrationNumber = value) } },
            label = {
                Text(
                    if (isGujarati) "કાઉન્સિલ રજીસ્ટ્રેશન નંબર (${formState.category.councilName}) *"
                    else "Council Registration Number *"
                )
            },
            placeholder = { Text("e.g. GMC-49201 / GNC-88214 / GSPC-71049") },
            leadingIcon = { Icon(Icons.Default.Badge, contentDescription = null) },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("reg_council_no_input"),
            singleLine = true,
            shape = RoundedCornerShape(12.dp)
        )

        // Qualification (Dropdown + Chips)
        var qualDropdownExpanded by remember { mutableStateOf(false) }
        ExposedDropdownMenuBox(
            expanded = qualDropdownExpanded,
            onExpandedChange = { qualDropdownExpanded = !qualDropdownExpanded },
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedTextField(
                value = formState.qualification,
                onValueChange = { value -> viewModel.updateForm { it.copy(qualification = value) } },
                label = { Text(if (isGujarati) "લાયકાત / ડિગ્રી (Qualification) *" else "Qualification / Degree *") },
                placeholder = { Text("e.g. MBBS, MD, B.Sc Nursing, B.Pharm, DMLT") },
                leadingIcon = { Icon(Icons.Default.Healing, contentDescription = null) },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = qualDropdownExpanded) },
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor()
                    .testTag("reg_qualification_input"),
                shape = RoundedCornerShape(12.dp)
            )

            ExposedDropdownMenu(
                expanded = qualDropdownExpanded,
                onDismissRequest = { qualDropdownExpanded = false }
            ) {
                formState.category.qualifications.forEach { qual ->
                    DropdownMenuItem(
                        text = { Text(qual, fontWeight = FontWeight.Medium) },
                        onClick = {
                            viewModel.updateForm { it.copy(qualification = qual) }
                            qualDropdownExpanded = false
                        }
                    )
                }
            }
        }

        // Quick Qualification Chips
        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            formState.category.qualifications.take(8).forEach { qual ->
                val isSelected = formState.qualification == qual
                FilterChip(
                    selected = isSelected,
                    onClick = { viewModel.updateForm { it.copy(qualification = qual) } },
                    label = { Text(qual, fontSize = 11.sp) },
                    shape = RoundedCornerShape(8.dp),
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                        selectedLabelColor = Color.White
                    )
                )
            }
        }

        // Specialization (Dropdown + Chips)
        var specDropdownExpanded by remember { mutableStateOf(false) }
        ExposedDropdownMenuBox(
            expanded = specDropdownExpanded,
            onExpandedChange = { specDropdownExpanded = !specDropdownExpanded },
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedTextField(
                value = formState.specialization,
                onValueChange = { value -> viewModel.updateForm { it.copy(specialization = value) } },
                label = { Text(if (isGujarati) "સ્પેશ્યલાઇઝેશન (Specialization) *" else "Specialization *") },
                placeholder = { Text("e.g. Cardiologist, ICU Nurse, Lab Technician") },
                leadingIcon = { Icon(Icons.Default.MedicalServices, contentDescription = null) },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = specDropdownExpanded) },
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor()
                    .testTag("reg_specialization_input"),
                shape = RoundedCornerShape(12.dp)
            )

            ExposedDropdownMenu(
                expanded = specDropdownExpanded,
                onDismissRequest = { specDropdownExpanded = false }
            ) {
                formState.category.specializations.forEach { spec ->
                    DropdownMenuItem(
                        text = { Text(spec) },
                        onClick = {
                            viewModel.updateForm { it.copy(specialization = spec) }
                            specDropdownExpanded = false
                        }
                    )
                }
            }
        }

        // Quick Specialization Chips
        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            formState.category.specializations.take(8).forEach { spec ->
                val isSelected = formState.specialization == spec
                FilterChip(
                    selected = isSelected,
                    onClick = { viewModel.updateForm { it.copy(specialization = spec) } },
                    label = { Text(spec, fontSize = 11.sp) },
                    shape = RoundedCornerShape(8.dp),
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                        selectedLabelColor = Color.White
                    )
                )
            }
        }

        // Experience Selector
        var expDropdownExpanded by remember { mutableStateOf(false) }
        ExposedDropdownMenuBox(
            expanded = expDropdownExpanded,
            onExpandedChange = { expDropdownExpanded = !expDropdownExpanded },
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedTextField(
                value = formState.experience,
                onValueChange = { value -> viewModel.updateForm { it.copy(experience = value) } },
                label = { Text(if (isGujarati) "અનુભવ (Experience) *" else "Experience *") },
                leadingIcon = { Icon(Icons.Default.Work, contentDescription = null) },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expDropdownExpanded) },
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor()
                    .testTag("reg_experience_input"),
                shape = RoundedCornerShape(12.dp)
            )

            ExposedDropdownMenu(
                expanded = expDropdownExpanded,
                onDismissRequest = { expDropdownExpanded = false }
            ) {
                MedicalDataConstants.EXPERIENCES.forEach { exp ->
                    DropdownMenuItem(
                        text = { Text(exp) },
                        onClick = {
                            viewModel.updateForm { it.copy(experience = exp) }
                            expDropdownExpanded = false
                        }
                    )
                }
            }
        }
    }
}

// --------------------------------------------------------------------------
// STEP 3: SALARY AND JOB PREFERENCE
// --------------------------------------------------------------------------
@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun Step3SalaryAndPreference(
    viewModel: JobSeekerViewModel,
    isGujarati: Boolean
) {
    val formState by viewModel.formState.collectAsState()

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text(
            text = if (isGujarati) "3. પગાર અને જોબ પસંદગી (Salary & Preferences)"
            else "3. Salary Expectations & Preferences",
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        // Current Salary
        OutlinedTextField(
            value = formState.currentSalary,
            onValueChange = { value -> viewModel.updateForm { it.copy(currentSalary = value) } },
            label = { Text(if (isGujarati) "હાલનો પગાર (Current Salary)" else "Current Salary (per month/CTC)") },
            placeholder = { Text("e.g. ₹ 50,000 / month") },
            leadingIcon = { Icon(Icons.Default.Payments, contentDescription = null) },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("reg_current_salary_input"),
            singleLine = true,
            shape = RoundedCornerShape(12.dp)
        )

        // Expected Salary
        OutlinedTextField(
            value = formState.expectedSalary,
            onValueChange = { value -> viewModel.updateForm { it.copy(expectedSalary = value) } },
            label = { Text(if (isGujarati) "અપેક્ષિત પગાર (Expected Salary) *" else "Expected Salary *") },
            placeholder = { Text("e.g. ₹ 75,000 / month") },
            leadingIcon = { Icon(Icons.Default.Payments, contentDescription = null) },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("reg_expected_salary_input"),
            singleLine = true,
            shape = RoundedCornerShape(12.dp)
        )

        // Preferred Location
        OutlinedTextField(
            value = formState.preferredLocation,
            onValueChange = { value -> viewModel.updateForm { it.copy(preferredLocation = value) } },
            label = { Text(if (isGujarati) "પસંદગીનું સ્થળ (Preferred Location) *" else "Preferred Work Locations *") },
            placeholder = { Text("e.g. Ahmedabad, Surat, Rajkot, Gujarat") },
            leadingIcon = { Icon(Icons.Default.LocationOn, contentDescription = null) },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("reg_preferred_location_input"),
            singleLine = true,
            shape = RoundedCornerShape(12.dp)
        )

        // Quick Location Suggestion Chips
        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            listOf("Ahmedabad", "Surat", "Vadodara", "Rajkot", "Gandhinagar", "Anywhere in Gujarat").forEach { loc ->
                FilterChip(
                    selected = formState.preferredLocation.contains(loc),
                    onClick = {
                        viewModel.updateForm {
                            val newLoc = if (it.preferredLocation.isBlank()) loc else "${it.preferredLocation}, $loc"
                            it.copy(preferredLocation = newLoc)
                        }
                    },
                    label = { Text(loc, fontSize = 11.sp) },
                    shape = RoundedCornerShape(8.dp)
                )
            }
        }

        // Availability Selector
        Text(
            text = if (isGujarati) "નોકરી માટે ક્યારે ઉપલબ્ધ છો (Availability) *"
            else "Joining Availability *",
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(12.dp))
                .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
                .padding(8.dp)
        ) {
            MedicalDataConstants.AVAILABILITY_OPTIONS.forEach { avail ->
                val isSelected = formState.availability == avail
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { viewModel.updateForm { it.copy(availability = avail) } }
                        .padding(vertical = 4.dp, horizontal = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = isSelected,
                        onClick = { viewModel.updateForm { it.copy(availability = avail) } },
                        colors = RadioButtonDefaults.colors(selectedColor = MaterialTheme.colorScheme.primary)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = avail,
                        fontSize = 13.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                        color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }

        // Professional Summary / About Bio
        OutlinedTextField(
            value = formState.aboutBio,
            onValueChange = { value -> viewModel.updateForm { it.copy(aboutBio = value) } },
            label = { Text(if (isGujarati) "પ્રોફેશનલ પરિચય (Bio / Summary)" else "Professional Bio / Summary") },
            placeholder = { Text("e.g. Dedicated professional with clinical hands-on expertise in patient care...") },
            minLines = 3,
            maxLines = 5,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("reg_bio_input"),
            shape = RoundedCornerShape(12.dp)
        )
    }
}

// --------------------------------------------------------------------------
// STEP 4: DOCUMENTS, RESUME & VERIFICATION
// --------------------------------------------------------------------------
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun Step4DocsAndVerification(
    viewModel: JobSeekerViewModel,
    isGujarati: Boolean
) {
    val formState by viewModel.formState.collectAsState()
    var newCertName by remember { mutableStateOf("") }
    var showAddCertDialog by remember { mutableStateOf(false) }

    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text(
            text = if (isGujarati) "4. દસ્તાવેજો અને પ્રોફાઇલ વેરિફિકેશન"
            else "4. Documents & Profile Verification",
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        // 13. Resume / CV Upload Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primaryContainer),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                Icons.Default.Description,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Column {
                            Text(
                                text = if (isGujarati) "રિઝ્યુમ / સીવી (Resume / CV Upload) *" else "Resume / CV Upload *",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "PDF, DOCX, DOC (Max 5MB)",
                                fontSize = 11.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Surface(
                        color = VerifiedGreen.copy(alpha = 0.15f),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = "Attached",
                            color = VerifiedGreen,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(
                                text = formState.resumeFileName,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                text = formState.resumeFileSize,
                                fontSize = 10.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        Button(
                            onClick = {
                                viewModel.updateForm {
                                    it.copy(
                                        resumeFileName = "${formState.fullName.replace(" ", "_").ifBlank { "Medical" }}_Updated_CV.pdf",
                                        resumeFileSize = "1.8 MB"
                                    )
                                }
                            },
                            shape = RoundedCornerShape(8.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                        ) {
                            Icon(Icons.Default.UploadFile, contentDescription = null, modifier = Modifier.size(14.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(if (isGujarati) "બદલો" else "Change", fontSize = 11.sp)
                        }
                    }
                }
            }
        }

        // 15. Certificates Upload
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primaryContainer),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                Icons.Default.CloudUpload,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Column {
                            Text(
                                text = if (isGujarati) "સર્ટિફિકેટ્સ અપલોડ (Certificates Upload)" else "Certificates Upload",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "${formState.certificates.size} files uploaded",
                                fontSize = 11.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    TextButton(onClick = { showAddCertDialog = true }) {
                        Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(2.dp))
                        Text(if (isGujarati) "+ ઉમેરો" else "+ Add", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Uploaded certificates list
                formState.certificates.forEach { cert ->
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 3.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(
                                    Icons.Default.CheckCircle,
                                    contentDescription = null,
                                    tint = VerifiedGreen,
                                    modifier = Modifier.size(14.dp)
                                )
                                Text(
                                    text = cert,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium
                                )
                            }

                            IconButton(
                                onClick = { viewModel.removeCertificate(cert) },
                                modifier = Modifier.size(24.dp)
                            ) {
                                Icon(
                                    Icons.Default.Delete,
                                    contentDescription = "Remove",
                                    tint = MaterialTheme.colorScheme.error,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                }

                // Quick presets
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = if (isGujarati) "ઝડપી સર્ટિફિકેટ્સ પસંદ કરો:" else "Recommended Certificates:",
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(4.dp))
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    listOf(
                        "Medical Degree Certificate",
                        "State Council Reg. Certificate",
                        "Hospital Experience Letter",
                        "ACLS / BLS Certificate",
                        "Post Graduate Diploma"
                    ).forEach { preset ->
                        if (!formState.certificates.contains(preset)) {
                            FilterChip(
                                selected = false,
                                onClick = { viewModel.addCertificate(preset) },
                                label = { Text("+ $preset", fontSize = 10.sp) },
                                shape = RoundedCornerShape(8.dp)
                            )
                        }
                    }
                }
            }
        }

        // 18. Profile Verification Section
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(VerifiedGreen.copy(alpha = 0.15f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.Default.VerifiedUser,
                            contentDescription = null,
                            tint = VerifiedGreen,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Column {
                        Text(
                            text = if (isGujarati) "18. પ્રોફાઇલ વેરિફિકેશન (Profile Verification)"
                            else "18. Profile Verification",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (isGujarati) "કાઉન્સિલ રજીસ્ટ્રેશન નંબર અને દસ્તાવેજ ચકાસણી"
                            else "State Medical / Nursing / Pharmacy Council check",
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            viewModel.updateForm { it.copy(isVerified = !it.isVerified) }
                        },
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = formState.isVerified,
                        onCheckedChange = { checked ->
                            viewModel.updateForm { it.copy(isVerified = checked) }
                        },
                        colors = CheckboxDefaults.colors(checkedColor = VerifiedGreen)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (isGujarati) "હું પ્રમાણિત કરું છું કે આપેલ રજીસ્ટ્રેશન નંબર અને દસ્તાવેજો સાચા છે."
                        else "I verify that my Council Registration No. and uploaded documents are genuine.",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }

        // Live Medical ID Card Preview
        Text(
            text = if (isGujarati) "લાઈવ ડિજિટલ મેડિકલ આઈડી કાર્ડ પૂર્વાવલોકન"
            else "Live Digital Medical ID Card Preview",
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        DigitalMedicalIdCard(
            fullName = formState.fullName,
            category = formState.category.englishName,
            qualification = formState.qualification,
            specialization = formState.specialization,
            registrationNumber = formState.registrationNumber,
            experience = formState.experience,
            cityDistrict = formState.cityDistrict,
            availability = formState.availability,
            isVerified = formState.isVerified
        )
    }

    // Add Certificate Dialog
    if (showAddCertDialog) {
        AlertDialog(
            onDismissRequest = { showAddCertDialog = false },
            title = { Text(if (isGujarati) "નવું સર્ટિફિકેટ ઉમેરો" else "Add Certificate") },
            text = {
                OutlinedTextField(
                    value = newCertName,
                    onValueChange = { newCertName = it },
                    label = { Text(if (isGujarati) "સર્ટિફિકેટનું નામ" else "Certificate Title") },
                    placeholder = { Text("e.g. Fellowship in Minimal Access Surgery") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (newCertName.isNotBlank()) {
                            viewModel.addCertificate(newCertName.trim())
                            newCertName = ""
                            showAddCertDialog = false
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                ) {
                    Text(if (isGujarati) "ઉમેરો" else "Add")
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddCertDialog = false }) {
                    Text(if (isGujarati) "રદ કરો" else "Cancel")
                }
            }
        )
    }
}
