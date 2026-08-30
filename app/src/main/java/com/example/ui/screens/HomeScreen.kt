package com.example.ui.screens

import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.BusinessCenter
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Domain
import androidx.compose.material.icons.filled.Emergency
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Healing
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.LocalPharmacy
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.Work
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.InputChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.JobListing
import com.example.data.local.JobSeekerProfile
import com.example.data.model.MedicalCategoryType
import com.example.ui.components.CategoryHorizontalSelector
import com.example.ui.components.CategoryPill
import com.example.ui.components.HospitalAdSection
import com.example.ui.components.JobListingCard
import com.example.ui.components.MedicalAvatar
import com.example.ui.components.SavedJobsEmptyState
import com.example.ui.components.VerifiedBadgePill
import com.example.ui.theme.SleekPurpleDark
import com.example.ui.theme.SleekPurplePrimary
import com.example.ui.theme.VerifiedGreen
import com.example.ui.viewmodel.AppLanguage
import com.example.ui.viewmodel.HomeTab
import com.example.ui.viewmodel.JobSeekerViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: JobSeekerViewModel,
    onNavigateToRegister: (MedicalCategoryType) -> Unit,
    onNavigateToDetail: (JobSeekerProfile) -> Unit,
    onNavigateToJobDetail: (JobListing) -> Unit,
    onNavigateToSavedJobs: () -> Unit,
    onNavigateToCategories: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val profiles by viewModel.allProfiles.collectAsState()
    val jobs by viewModel.allJobs.collectAsState()
    val savedJobs by viewModel.savedJobs.collectAsState()
    val savedJobsCount by viewModel.savedJobsCount.collectAsState()
    val activeTab by viewModel.activeHomeTab.collectAsState()
    val selectedCategory by viewModel.selectedCategory.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val language by viewModel.selectedLanguage.collectAsState()
    val authState by viewModel.authState.collectAsState()
    val hospitalAds by viewModel.hospitalAds.collectAsState()

    val isGujarati = language == AppLanguage.GUJARATI
    var showAccountDialog by remember { mutableStateOf(false) }

    // Account Details & Logout Dialog
    if (showAccountDialog) {
        AlertDialog(
            onDismissRequest = { showAccountDialog = false },
            title = {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.AccountCircle,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(28.dp)
                    )
                    Text(
                        text = if (isGujarati) "તમારું એકાઉન્ટ" else "Your Account",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )
                }
            },
            text = {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Phone,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = if (authState.mobileNumber.isNotBlank())
                                        "+91 ${authState.mobileNumber}"
                                    else
                                        "+91 98765 43210 (ડેમો)",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp
                                )
                            }

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = if (isGujarati) "ભૂમિકા:" else "Role:",
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    text = if (authState.selectedRole == "Hospital HR")
                                        (if (isGujarati) "હોસ્પિટલ રિક્રુટર" else "Hospital HR")
                                    else
                                        (if (isGujarati) "મેડિકલ ઉમેદવાર" else "Medical Candidate"),
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Verified,
                                    contentDescription = null,
                                    tint = VerifiedGreen,
                                    modifier = Modifier.size(14.dp)
                                )
                                Text(
                                    text = if (isGujarati) "મોબાઇલ OTP વેરિફાઇડ સત્ર" else "Mobile OTP Verified Session",
                                    fontSize = 11.sp,
                                    color = VerifiedGreen,
                                    fontWeight = FontWeight.Medium
                                )
                            }

                            Spacer(modifier = Modifier.height(4.dp))

                            // Admin Panel Navigation button inside Account Dialog
                            Button(
                                onClick = {
                                    showAccountDialog = false
                                    viewModel.navigateTo("admin")
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFFD97706)
                                ),
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier.fillMaxWidth().testTag("dialog_admin_panel_button")
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.AdminPanelSettings,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Text(
                                        text = if (isGujarati) "એડમિન પેનલ (જાહેરાત મેનેજમેન્ટ)" else "Open Admin Panel (Ads Manager)",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        showAccountDialog = false
                        viewModel.logout()
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error
                    ),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.testTag("dialog_logout_button")
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.ExitToApp,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = if (isGujarati) "લૉગ આઉટ કરો" else "Logout",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            },
            dismissButton = {
                TextButton(onClick = { showAccountDialog = false }) {
                    Text(text = if (isGujarati) "બંધ કરો" else "Close")
                }
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(MaterialTheme.colorScheme.primary),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.MedicalServices,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                        Column {
                            Text(
                                text = if (isGujarati) "મેડિરેગ જોબ્સ" else "MediReg Jobs",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = if (isGujarati) "હોસ્પિટલ અને મેડિકલ સ્ટાફિંગ" else "Healthcare Vacancies & Profiles",
                                fontSize = 11.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                },
                actions = {
                    // User Account Button
                    IconButton(
                        onClick = { showAccountDialog = true },
                        modifier = Modifier.testTag("top_bar_account_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.AccountCircle,
                            contentDescription = "User Account",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }

                    // Admin Panel Action Button
                    IconButton(
                        onClick = { viewModel.navigateTo("admin") },
                        modifier = Modifier.testTag("top_bar_admin_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.AdminPanelSettings,
                            contentDescription = "Admin Panel",
                            tint = Color(0xFFD97706)
                        )
                    }

                    // Saved Jobs Action with Notification Badge
                    BadgedBox(
                        badge = {
                            if (savedJobsCount > 0) {
                                Badge(
                                    containerColor = MaterialTheme.colorScheme.primary,
                                    contentColor = Color.White
                                ) {
                                    Text(
                                        text = "$savedJobsCount",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 11.sp
                                    )
                                }
                            }
                        },
                        modifier = Modifier.padding(end = 4.dp)
                    ) {
                        IconButton(
                            onClick = onNavigateToSavedJobs,
                            modifier = Modifier.testTag("top_bar_saved_jobs_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Bookmark,
                                contentDescription = "Saved Jobs",
                                tint = if (savedJobsCount > 0) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    // Language Toggle
                    Surface(
                        onClick = { viewModel.toggleLanguage() },
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier
                            .padding(end = 8.dp)
                            .testTag("language_toggle_button")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Language,
                                contentDescription = "Language",
                                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = if (isGujarati) "ગુજરાતી" else "English",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { onNavigateToRegister(MedicalCategoryType.DOCTORS) },
                icon = { Icon(Icons.Default.PersonAdd, contentDescription = null) },
                text = {
                    Text(
                        text = if (isGujarati) "+ નવું રજીસ્ટ્રેશન" else "+ Register Seeker",
                        fontWeight = FontWeight.Bold
                    )
                },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = Color.White,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.testTag("register_fab_button")
            )
        },
        modifier = modifier
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(bottom = 80.dp)
        ) {
            // Hero Medical Banner & Fast Stats
            item {
                HomeHeaderBanner(
                    isGujarati = isGujarati,
                    totalCandidates = profiles.size,
                    totalJobs = jobs.size,
                    savedJobsCount = savedJobsCount,
                    onExploreCategories = onNavigateToCategories,
                    onQuickRegister = { onNavigateToRegister(MedicalCategoryType.DOCTORS) },
                    onGoToSaved = onNavigateToSavedJobs
                )
            }

            // Featured Hospital Advertisements & Walk-in Drives Section
            item {
                HospitalAdSection(
                    ads = hospitalAds,
                    isGujarati = isGujarati,
                    viewModel = viewModel
                )
            }

            // Home Sub-Navigation Tab Segment (Vacancies vs Saved Jobs vs Candidates)
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 6.dp),
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                ) {
                    TabRow(
                        selectedTabIndex = activeTab.ordinal,
                        containerColor = Color.Transparent,
                        contentColor = MaterialTheme.colorScheme.primary,
                        indicator = { tabPositions ->
                            TabRowDefaults.SecondaryIndicator(
                                Modifier.tabIndicatorOffset(tabPositions[activeTab.ordinal]),
                                height = 3.dp,
                                color = MaterialTheme.colorScheme.primary
                            )
                        },
                        divider = {}
                    ) {
                        Tab(
                            selected = activeTab == HomeTab.VACANCIES,
                            onClick = { viewModel.setActiveTab(HomeTab.VACANCIES) },
                            modifier = Modifier.testTag("tab_job_vacancies")
                        ) {
                            Row(
                                modifier = Modifier.padding(vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    Icons.Default.BusinessCenter,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = if (isGujarati) "જોબ્સ (${jobs.size})" else "Jobs (${jobs.size})",
                                    fontWeight = if (activeTab == HomeTab.VACANCIES) FontWeight.Bold else FontWeight.Medium,
                                    fontSize = 13.sp
                                )
                            }
                        }

                        Tab(
                            selected = activeTab == HomeTab.SAVED_JOBS,
                            onClick = { viewModel.setActiveTab(HomeTab.SAVED_JOBS) },
                            modifier = Modifier.testTag("tab_saved_jobs")
                        ) {
                            Row(
                                modifier = Modifier.padding(vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                BadgedBox(
                                    badge = {
                                        if (savedJobsCount > 0) {
                                            Badge(containerColor = MaterialTheme.colorScheme.primary) {
                                                Text("$savedJobsCount", fontSize = 10.sp)
                                            }
                                        }
                                    }
                                ) {
                                    Icon(
                                        Icons.Filled.Bookmark,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                                Text(
                                    text = if (isGujarati) "સેવ કરેલ" else "Saved Jobs",
                                    fontWeight = if (activeTab == HomeTab.SAVED_JOBS) FontWeight.Bold else FontWeight.Medium,
                                    fontSize = 13.sp
                                )
                            }
                        }

                        Tab(
                            selected = activeTab == HomeTab.SEEKERS,
                            onClick = { viewModel.setActiveTab(HomeTab.SEEKERS) },
                            modifier = Modifier.testTag("tab_candidates")
                        ) {
                            Row(
                                modifier = Modifier.padding(vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    Icons.Default.Person,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = if (isGujarati) "ઉમેદવારો (${profiles.size})" else "Seekers (${profiles.size})",
                                    fontWeight = if (activeTab == HomeTab.SEEKERS) FontWeight.Bold else FontWeight.Medium,
                                    fontSize = 13.sp
                                )
                            }
                        }
                    }
                }
            }

            // Search Bar
            item {
                Box(modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)) {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { viewModel.setSearchQuery(it) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("search_candidates_input"),
                        placeholder = {
                            Text(
                                when (activeTab) {
                                    HomeTab.VACANCIES -> if (isGujarati) "હોસ્પિટલ, પદ, લાયકાત, જિલ્લો શોધો..." else "Search hospital, role, city..."
                                    HomeTab.SAVED_JOBS -> if (isGujarati) "સેવ કરેલી જોબ્સમાં શોધો..." else "Search saved bookmark jobs..."
                                    HomeTab.SEEKERS -> if (isGujarati) "ડોક્ટર, નર્સ, સ્પેશ્યલાઇઝેશન શોધો..." else "Search candidate, qualification..."
                                }
                            )
                        },
                        leadingIcon = {
                            Icon(
                                Icons.Default.Search,
                                contentDescription = "Search",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        },
                        trailingIcon = {
                            if (searchQuery.isNotEmpty()) {
                                IconButton(onClick = { viewModel.setSearchQuery("") }) {
                                    Icon(Icons.Default.Clear, contentDescription = "Clear")
                                }
                            }
                        },
                        shape = RoundedCornerShape(14.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = MaterialTheme.colorScheme.surface,
                            unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                            focusedBorderColor = MaterialTheme.colorScheme.primary,
                            unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)
                        ),
                        singleLine = true
                    )
                }
            }

            // Category Filter Chips Row
            item {
                CategoryHorizontalSelector(
                    selectedCategory = selectedCategory,
                    isGujarati = isGujarati,
                    onSelect = { viewModel.setCategoryFilter(it) }
                )
            }

            // Section Header
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = when (activeTab) {
                            HomeTab.VACANCIES -> if (isGujarati) "હોસ્પિટલ જોબ ઓપનિંગ્સ (${jobs.size})" else "Hospital Vacancies (${jobs.size})"
                            HomeTab.SAVED_JOBS -> if (isGujarati) "તમારી સેવ કરેલી જોબ્સ (${savedJobs.size})" else "Saved & Bookmarked Jobs (${savedJobs.size})"
                            HomeTab.SEEKERS -> if (isGujarati) "નોંધાયેલ મેડિકલ ઉમેદવારો (${profiles.size})" else "Registered Healthcare Seekers (${profiles.size})"
                        },
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    if (activeTab == HomeTab.VACANCIES || activeTab == HomeTab.SEEKERS) {
                        Text(
                            text = if (isGujarati) "કેટેગરીઝ જુઓ" else "View Categories",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier
                                .clickable { onNavigateToCategories() }
                                .padding(4.dp)
                        )
                    }
                }
            }

            // TAB 1: VACANCIES
            if (activeTab == HomeTab.VACANCIES) {
                if (jobs.isEmpty()) {
                    item {
                        EmptyJobsState(
                            isGujarati = isGujarati,
                            onClearFilter = {
                                viewModel.setCategoryFilter("All")
                                viewModel.setSearchQuery("")
                            }
                        )
                    }
                } else {
                    items(jobs, key = { it.id }) { job ->
                        JobListingCard(
                            job = job,
                            isGujarati = isGujarati,
                            onSaveToggle = {
                                viewModel.toggleSaveJob(job) { isSaved ->
                                    val msg = if (isSaved) {
                                        if (isGujarati) "જોબ બુકમાર્ક્સમાં સેવ થઈ!" else "Job saved to Bookmarks!"
                                    } else {
                                        if (isGujarati) "બુકમાર્કમાંથી જોબ દૂર થઈ." else "Removed from Saved Jobs."
                                    }
                                    Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
                                }
                            },
                            onClick = {
                                viewModel.selectJob(job)
                                onNavigateToJobDetail(job)
                            }
                        )
                    }
                }
            }
            // TAB 2: SAVED JOBS
            else if (activeTab == HomeTab.SAVED_JOBS) {
                if (savedJobs.isEmpty()) {
                    item {
                        SavedJobsEmptyState(
                            isGujarati = isGujarati,
                            onExploreJobs = {
                                viewModel.setActiveTab(HomeTab.VACANCIES)
                            }
                        )
                    }
                } else {
                    items(savedJobs, key = { it.id }) { job ->
                        JobListingCard(
                            job = job,
                            isGujarati = isGujarati,
                            onSaveToggle = {
                                viewModel.toggleSaveJob(job) { isSaved ->
                                    val msg = if (isSaved) {
                                        if (isGujarati) "જોબ બુકમાર્ક થઈ!" else "Job saved!"
                                    } else {
                                        if (isGujarati) "બુકમાર્કમાંથી દૂર કરવામાં આવી." else "Removed from saved jobs."
                                    }
                                    Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
                                }
                            },
                            onClick = {
                                viewModel.selectJob(job)
                                onNavigateToJobDetail(job)
                            }
                        )
                    }
                }
            }
            // TAB 3: SEEKERS / PROFILES
            else {
                if (profiles.isEmpty()) {
                    item {
                        EmptySeekerState(
                            isGujarati = isGujarati,
                            onRegisterClick = { onNavigateToRegister(MedicalCategoryType.DOCTORS) }
                        )
                    }
                } else {
                    items(profiles, key = { it.id }) { profile ->
                        JobSeekerCard(
                            profile = profile,
                            isGujarati = isGujarati,
                            onClick = { onNavigateToDetail(profile) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun EmptyJobsState(
    isGujarati: Boolean,
    onClearFilter: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(32.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Default.BusinessCenter,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f),
                modifier = Modifier.size(56.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = if (isGujarati) "કોઈ જોબ ઓપનિંગ મળી નથી" else "No Job Openings Found",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = if (isGujarati) "ફિલ્ટર બદલો અથવા નવી શોધ કરો" else "Try clearing your filters or search query",
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = onClearFilter,
                shape = RoundedCornerShape(10.dp)
            ) {
                Text(if (isGujarati) "બધા ફિલ્ટર હટાવો" else "Reset Filters")
            }
        }
    }
}

@Composable
fun HomeHeaderBanner(
    isGujarati: Boolean,
    totalCandidates: Int,
    totalJobs: Int,
    savedJobsCount: Int,
    onExploreCategories: () -> Unit,
    onQuickRegister: () -> Unit,
    onGoToSaved: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            SleekPurpleDark,
                            SleekPurplePrimary,
                            Color(0xFF4F378B)
                        )
                    )
                )
                .padding(20.dp)
        ) {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Surface(
                            color = Color.White.copy(alpha = 0.15f),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = if (isGujarati) "👨‍⚕️ ગુજરાત મેડિકલ રિક્રુટમેન્ટ" else "👨‍⚕️ Healthcare Job Network",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFE8DEF8),
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = if (isGujarati) "ડોક્ટર, નર્સ, ફાર્માસિસ્ટ\nઅને હોસ્પિટલ જોબ્સ"
                            else "Doctors, Nursing, Pharmacy\n& Hospital Vacancies",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            lineHeight = 24.sp
                        )
                    }

                    Box(
                        modifier = Modifier
                            .size(52.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.15f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Healing,
                            contentDescription = null,
                            tint = Color(0xFFE8DEF8),
                            modifier = Modifier.size(30.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Stats Row: Jobs, Candidates, Saved
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    StatMetricChip(
                        count = "$totalJobs+",
                        label = if (isGujarati) "હોસ્પિટલ જોબ્સ" else "Open Jobs",
                        icon = Icons.Default.BusinessCenter,
                        modifier = Modifier.weight(1f)
                    )
                    StatMetricChip(
                        count = "$totalCandidates+",
                        label = if (isGujarati) "ઉમેદવારો" else "Seekers",
                        icon = Icons.Default.Work,
                        modifier = Modifier.weight(1f)
                    )
                    StatMetricChip(
                        count = "$savedJobsCount",
                        label = if (isGujarati) "બુકમાર્ક જોબ્સ" else "Saved Jobs",
                        icon = Icons.Default.Bookmark,
                        modifier = Modifier.weight(1f)
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = onQuickRegister,
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFE8DEF8),
                            contentColor = Color(0xFF21005D)
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = if (isGujarati) "પ્રોફાઇલ બનાવો" else "Register CV",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp
                        )
                    }

                    Button(
                        onClick = onExploreCategories,
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.White.copy(alpha = 0.2f),
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = if (isGujarati) "કેટેગરી જુઓ" else "All Categories",
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 13.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun StatMetricChip(
    count: String,
    label: String,
    icon: ImageVector,
    modifier: Modifier = Modifier
) {
    Surface(
        color = Color.White.copy(alpha = 0.12f),
        shape = RoundedCornerShape(10.dp),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = count,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Text(
                text = label,
                fontSize = 10.sp,
                color = Color(0xFFE8DEF8),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun JobSeekerCard(
    profile: JobSeekerProfile,
    isGujarati: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .clickable { onClick() }
            .testTag("job_seeker_card_${profile.id}"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                MedicalAvatar(
                    category = profile.category,
                    gender = profile.gender,
                    photoUri = profile.photoUri,
                    size = 52
                )

                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = profile.fullName,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        CategoryPill(category = profile.category)
                    }

                    Spacer(modifier = Modifier.height(2.dp))

                    Text(
                        text = "${profile.qualification} • ${profile.specialization}",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "Reg: ${profile.registrationNumber}",
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Details Grid
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                        RoundedCornerShape(10.dp)
                    )
                    .padding(horizontal = 10.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    Icon(Icons.Default.Work, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(13.dp))
                    Text(text = profile.experience, fontSize = 11.sp, fontWeight = FontWeight.Medium)
                }

                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    Icon(Icons.Default.LocationOn, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(13.dp))
                    Text(text = profile.cityDistrict, fontSize = 11.sp, fontWeight = FontWeight.Medium)
                }

                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    Icon(Icons.Default.Payments, contentDescription = null, tint = VerifiedGreen, modifier = Modifier.size(13.dp))
                    Text(text = profile.expectedSalary.take(15), fontSize = 11.sp, fontWeight = FontWeight.Bold, color = VerifiedGreen)
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                VerifiedBadgePill(
                    status = profile.verificationStatus,
                    isVerified = profile.isVerified
                )

                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            Icons.Default.Timer,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(12.dp)
                        )
                        Text(
                            text = profile.availability,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun EmptySeekerState(
    isGujarati: Boolean,
    onRegisterClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(32.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surfaceVariant),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Default.MedicalServices,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(36.dp)
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = if (isGujarati) "કોઈ ઉમેદવાર મળ્યા નથી" else "No Job Seekers Found",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = if (isGujarati) "નવો ડોક્ટર, નર્સ કે ફાર્માસિસ્ટ ઉમેરો"
                else "Register a Doctor, Nurse, Pharmacist, or Paramedic profile.",
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = onRegisterClick,
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
            ) {
                Icon(Icons.Default.Add, contentDescription = null)
                Spacer(modifier = Modifier.width(6.dp))
                Text(if (isGujarati) "નવું રજીસ્ટ્રેશન" else "Register Seeker")
            }
        }
    }
}
