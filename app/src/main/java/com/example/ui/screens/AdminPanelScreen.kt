package com.example.ui.screens

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.DirectionsWalk
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.LocationCity
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Preview
import androidx.compose.material.icons.filled.Publish
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScrollableTabRow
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
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.HospitalAd
import com.example.ui.components.HospitalAdCard
import com.example.ui.components.HospitalAdDetailDialog
import com.example.ui.theme.SleekPurpleDark
import com.example.ui.theme.SleekPurplePrimary
import com.example.ui.theme.VerifiedGreen
import com.example.ui.viewmodel.AppLanguage
import com.example.ui.viewmodel.JobSeekerViewModel

enum class AdminTab {
    MANAGE_ADS,
    CREATE_AD
}

data class ColorThemeOption(
    val name: String,
    val nameGu: String,
    val startColor: Long,
    val endColor: Long
)

val ColorThemeOptions = listOf(
    ColorThemeOption("Royal Indigo", "શાહી બ્લુ", 0xFF6366F1, 0xFF3730A3),
    ColorThemeOption("Teal Emerald", "ટીલ ગ્રીન", 0xFF0D9488, 0xFF042F2E),
    ColorThemeOption("Purple Majestic", "જાંબલી પર્પલ", 0xFF7C3AED, 0xFF4C1D95),
    ColorThemeOption("Crimson Rose", "રોઝ રેડ", 0xFFE11D48, 0xFF881337),
    ColorThemeOption("Warm Amber", "એમ્બર ગોલ્ડ", 0xFFD97706, 0xFF78350F)
)

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun AdminPanelScreen(
    viewModel: JobSeekerViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val hospitalAds by viewModel.hospitalAds.collectAsState()
    val language by viewModel.selectedLanguage.collectAsState()
    val isGujarati = language == AppLanguage.GUJARATI

    var currentTab by remember { mutableStateOf(AdminTab.MANAGE_ADS) }
    var selectedFilterBadge by remember { mutableStateOf<String?>(null) }
    var adToEdit by remember { mutableStateOf<HospitalAd?>(null) }
    var adToDelete by remember { mutableStateOf<HospitalAd?>(null) }
    var adToPreview by remember { mutableStateOf<HospitalAd?>(null) }

    // Stats calculations
    val totalAds = hospitalAds.size
    val walkInCount = hospitalAds.count { it.isWalkIn }
    val urgentCount = hospitalAds.count { it.badge.contains("URGENT", ignoreCase = true) }
    val totalPositions = hospitalAds.sumOf { it.openPositions.size }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(Color(0xFFFEF3C7)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.AdminPanelSettings,
                                contentDescription = null,
                                tint = Color(0xFFD97706),
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Column {
                            Text(
                                text = if (isGujarati) "એડમિન પેનલ" else "Admin Control Panel",
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = if (isGujarati) "હોસ્પિટલ જાહેરાત સંચાલન" else "Hospital Ad Management",
                                fontSize = 11.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("admin_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                actions = {
                    // Language Switcher
                    Surface(
                        onClick = { viewModel.toggleLanguage() },
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier.padding(end = 12.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Language,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.size(14.dp)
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
        modifier = modifier
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // Tab Selector: Manage Ads vs Create Ad
            TabRow(
                selectedTabIndex = if (currentTab == AdminTab.MANAGE_ADS) 0 else 1,
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.primary,
                indicator = { tabPositions ->
                    TabRowDefaults.SecondaryIndicator(
                        modifier = Modifier.tabIndicatorOffset(
                            tabPositions[if (currentTab == AdminTab.MANAGE_ADS) 0 else 1]
                        ),
                        color = MaterialTheme.colorScheme.primary,
                        height = 3.dp
                    )
                }
            ) {
                Tab(
                    selected = currentTab == AdminTab.MANAGE_ADS,
                    onClick = {
                        currentTab = AdminTab.MANAGE_ADS
                        adToEdit = null
                    },
                    modifier = Modifier.testTag("admin_tab_manage_ads"),
                    text = {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Campaign,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = if (isGujarati) "જાહેરાતો મેનેજ કરો ($totalAds)" else "Manage Ads ($totalAds)",
                                fontWeight = if (currentTab == AdminTab.MANAGE_ADS) FontWeight.Bold else FontWeight.Normal,
                                fontSize = 13.sp
                            )
                        }
                    }
                )

                Tab(
                    selected = currentTab == AdminTab.CREATE_AD,
                    onClick = { currentTab = AdminTab.CREATE_AD },
                    modifier = Modifier.testTag("admin_tab_create_ad"),
                    text = {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = if (adToEdit != null) Icons.Default.Edit else Icons.Default.Add,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = if (adToEdit != null)
                                    (if (isGujarati) "જાહેરાત સુધારો" else "Edit Ad")
                                else
                                    (if (isGujarati) "નવી જાહેરાત પોસ્ટ કરો" else "+ Post New Ad"),
                                fontWeight = if (currentTab == AdminTab.CREATE_AD) FontWeight.Bold else FontWeight.Normal,
                                fontSize = 13.sp
                            )
                        }
                    }
                )
            }

            // Tab Content
            when (currentTab) {
                AdminTab.MANAGE_ADS -> {
                    ManageAdsSection(
                        hospitalAds = hospitalAds,
                        selectedFilterBadge = selectedFilterBadge,
                        onSelectFilter = { selectedFilterBadge = it },
                        totalAds = totalAds,
                        walkInCount = walkInCount,
                        urgentCount = urgentCount,
                        totalPositions = totalPositions,
                        isGujarati = isGujarati,
                        onEditAd = { ad ->
                            adToEdit = ad
                            currentTab = AdminTab.CREATE_AD
                        },
                        onDeleteAd = { ad ->
                            adToDelete = ad
                        },
                        onPreviewAd = { ad ->
                            adToPreview = ad
                        },
                        onCallTest = { phone ->
                            val intent = Intent(Intent.ACTION_DIAL).apply {
                                data = Uri.parse("tel:${phone.replace(" ", "")}")
                            }
                            context.startActivity(intent)
                        },
                        onCreateNewClick = {
                            adToEdit = null
                            currentTab = AdminTab.CREATE_AD
                        }
                    )
                }

                AdminTab.CREATE_AD -> {
                    CreateOrEditAdSection(
                        adToEdit = adToEdit,
                        isGujarati = isGujarati,
                        onCancelEdit = {
                            adToEdit = null
                            currentTab = AdminTab.MANAGE_ADS
                        },
                        onPublish = { newOrUpdatedAd ->
                            if (adToEdit != null) {
                                viewModel.updateHospitalAd(newOrUpdatedAd)
                                Toast.makeText(
                                    context,
                                    if (isGujarati) "જાહેરાત સફળતાપૂર્વક અપડેટ થઈ ગઈ!" else "Ad updated successfully!",
                                    Toast.LENGTH_SHORT
                                ).show()
                            } else {
                                viewModel.postHospitalAd(newOrUpdatedAd)
                                Toast.makeText(
                                    context,
                                    if (isGujarati) "નવી હોસ્પિટલ જાહેરાત હોમપેજ પર લાઈવ થઈ ગઈ!" else "Hospital Ad is now live on homepage!",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                            adToEdit = null
                            currentTab = AdminTab.MANAGE_ADS
                        }
                    )
                }
            }
        }
    }

    // Delete Confirmation Dialog
    adToDelete?.let { ad ->
        AlertDialog(
            onDismissRequest = { adToDelete = null },
            title = {
                Text(
                    text = if (isGujarati) "જાહેરાત કાઢી નાખો?" else "Delete Advertisement?",
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Text(
                    text = if (isGujarati)
                        "શું તમે ખરેખર '${ad.hospitalNameGu}' ની જાહેરાત હોમપેજ પરથી હટાવવા માંગો છો?"
                    else
                        "Are you sure you want to remove '${ad.hospitalName}' advertisement from the app?"
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.deleteHospitalAd(ad.id)
                        adToDelete = null
                        Toast.makeText(
                            context,
                            if (isGujarati) "જાહેરાત હટાવી દેવામાં આવી" else "Advertisement deleted",
                            Toast.LENGTH_SHORT
                        ).show()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                ) {
                    Text(text = if (isGujarati) "હા, કાઢી નાખો" else "Delete")
                }
            },
            dismissButton = {
                TextButton(onClick = { adToDelete = null }) {
                    Text(text = if (isGujarati) "રદ કરો" else "Cancel")
                }
            }
        )
    }

    // Live Flyer Preview Dialog
    adToPreview?.let { ad ->
        HospitalAdDetailDialog(
            ad = ad,
            isGujarati = isGujarati,
            onDismiss = { adToPreview = null },
            context = context
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ManageAdsSection(
    hospitalAds: List<HospitalAd>,
    selectedFilterBadge: String?,
    onSelectFilter: (String?) -> Unit,
    totalAds: Int,
    walkInCount: Int,
    urgentCount: Int,
    totalPositions: Int,
    isGujarati: Boolean,
    onEditAd: (HospitalAd) -> Unit,
    onDeleteAd: (HospitalAd) -> Unit,
    onPreviewAd: (HospitalAd) -> Unit,
    onCallTest: (String) -> Unit,
    onCreateNewClick: () -> Unit
) {
    val filteredAds = if (selectedFilterBadge == null) {
        hospitalAds
    } else {
        hospitalAds.filter { it.badge == selectedFilterBadge }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Admin Summary KPI Dashboard Cards
        item {
            Spacer(modifier = Modifier.height(10.dp))
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f)
                ),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = if (isGujarati) "એડવર્ટાઇઝિંગ ડેશબોર્ડ સ્પીડોમીટર" else "Advertising Performance Overview",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        AdminStatPill(
                            label = if (isGujarati) "કુલ જાહેરાત" else "Total Ads",
                            value = "$totalAds",
                            icon = Icons.Default.Campaign,
                            iconColor = SleekPurplePrimary,
                            modifier = Modifier.weight(1f)
                        )

                        AdminStatPill(
                            label = if (isGujarati) "વૉક-ઇન ડ્રાઇવ" else "Walk-Ins",
                            value = "$walkInCount",
                            icon = Icons.Default.DirectionsWalk,
                            iconColor = Color(0xFFD97706),
                            modifier = Modifier.weight(1f)
                        )

                        AdminStatPill(
                            label = if (isGujarati) "તાત્કાલિક ભરતી" else "Urgent",
                            value = "$urgentCount",
                            icon = Icons.Default.Star,
                            iconColor = Color(0xFFE11D48),
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }

        // Action & Filter Row
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = if (isGujarati) "સક્રિય જાહેરાતોની યાદી" else "Live Hospital Campaigns",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )

                Button(
                    onClick = onCreateNewClick,
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.testTag("admin_post_ad_button")
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                        Text(
                            text = if (isGujarati) "નવી જાહેરાત" else "+ Post Ad",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Filter Badges
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = selectedFilterBadge == null,
                    onClick = { onSelectFilter(null) },
                    label = { Text(if (isGujarati) "બધી ($totalAds)" else "All ($totalAds)", fontSize = 11.sp) }
                )

                FilterChip(
                    selected = selectedFilterBadge == "WALK-IN DRIVE",
                    onClick = { onSelectFilter(if (selectedFilterBadge == "WALK-IN DRIVE") null else "WALK-IN DRIVE") },
                    label = { Text(if (isGujarati) "વૉક-ઇન ડ્રાઇવ" else "Walk-In Drive", fontSize = 11.sp) }
                )

                FilterChip(
                    selected = selectedFilterBadge == "URGENT HIRING",
                    onClick = { onSelectFilter(if (selectedFilterBadge == "URGENT HIRING") null else "URGENT HIRING") },
                    label = { Text(if (isGujarati) "તાત્કાલિક ભરતી" else "Urgent Hiring", fontSize = 11.sp) }
                )

                FilterChip(
                    selected = selectedFilterBadge == "FEATURED HOSPITAL",
                    onClick = { onSelectFilter(if (selectedFilterBadge == "FEATURED HOSPITAL") null else "FEATURED HOSPITAL") },
                    label = { Text(if (isGujarati) "સ્પેશિયલ હોસ્પિટલ" else "Featured", fontSize = 11.sp) }
                )
            }
        }

        // List of Active Hospital Ads with Admin Actions
        if (filteredAds.isEmpty()) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Default.Campaign,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.outline,
                            modifier = Modifier.size(48.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = if (isGujarati) "કોઈ જાહેરાત મળી નથી" else "No Advertisements Found",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        } else {
            items(filteredAds, key = { it.id }) { ad ->
                AdminHospitalAdCard(
                    ad = ad,
                    isGujarati = isGujarati,
                    onEdit = { onEditAd(ad) },
                    onDelete = { onDeleteAd(ad) },
                    onPreview = { onPreviewAd(ad) },
                    onCallTest = { onCallTest(ad.contactPhone) }
                )
            }
        }

        item {
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
fun AdminStatPill(
    label: String,
    value: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    iconColor: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        color = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(12.dp),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconColor,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = value,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = label,
                fontSize = 10.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1
            )
        }
    }
}

@Composable
fun AdminHospitalAdCard(
    ad: HospitalAd,
    isGujarati: Boolean,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
    onPreview: () -> Unit,
    onCallTest: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("admin_ad_card_${ad.id}"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Header Bar with gradient preview line
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .background(
                        Brush.horizontalGradient(
                            listOf(Color(ad.bannerGradientStart), Color(ad.bannerGradientEnd))
                        )
                    )
            )

            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    // Badge
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = Color(ad.bannerGradientStart).copy(alpha = 0.15f)
                    ) {
                        Text(
                            text = if (isGujarati) ad.badgeGu else ad.badge,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(ad.bannerGradientStart),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }

                    // Verified status
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Verified,
                            contentDescription = null,
                            tint = VerifiedGreen,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = "Live On App",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = VerifiedGreen
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Hospital Name & Headline
                Text(
                    text = if (isGujarati) ad.hospitalNameGu else ad.hospitalName,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Text(
                    text = if (isGujarati) ad.headlineGu else ad.headline,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Quick details row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Default.LocationOn, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(14.dp))
                        Text(text = ad.location, fontSize = 11.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Default.Phone, contentDescription = null, tint = SleekPurplePrimary, modifier = Modifier.size(14.dp))
                        Text(text = ad.contactPhone, fontSize = 11.sp, maxLines = 1, fontWeight = FontWeight.SemiBold)
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Admin Action Bar (Preview, Edit, Call Test, Delete)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Preview Button
                    OutlinedButton(
                        onClick = onPreview,
                        modifier = Modifier
                            .weight(1f)
                            .height(34.dp),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            Icon(Icons.Default.Visibility, contentDescription = null, modifier = Modifier.size(12.dp))
                            Text(text = if (isGujarati) "જુઓ" else "Preview", fontSize = 11.sp)
                        }
                    }

                    // Edit Button
                    Button(
                        onClick = onEdit,
                        modifier = Modifier
                            .weight(1f)
                            .height(34.dp),
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            Icon(Icons.Default.Edit, contentDescription = null, modifier = Modifier.size(12.dp))
                            Text(text = if (isGujarati) "સુધારો" else "Edit", fontSize = 11.sp)
                        }
                    }

                    // Delete Button
                    IconButton(
                        onClick = onDelete,
                        modifier = Modifier.size(34.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "Delete Ad",
                            tint = MaterialTheme.colorScheme.error,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun CreateOrEditAdSection(
    adToEdit: HospitalAd?,
    isGujarati: Boolean,
    onCancelEdit: () -> Unit,
    onPublish: (HospitalAd) -> Unit
) {
    val scrollState = rememberScrollState()

    var hospitalName by remember(adToEdit) { mutableStateOf(adToEdit?.hospitalName ?: "") }
    var hospitalNameGu by remember(adToEdit) { mutableStateOf(adToEdit?.hospitalNameGu ?: "") }
    var headline by remember(adToEdit) { mutableStateOf(adToEdit?.headline ?: "") }
    var headlineGu by remember(adToEdit) { mutableStateOf(adToEdit?.headlineGu ?: "") }
    var badge by remember(adToEdit) { mutableStateOf(adToEdit?.badge ?: "WALK-IN DRIVE") }
    var location by remember(adToEdit) { mutableStateOf(adToEdit?.location ?: "Ahmedabad, Gujarat") }
    var walkInDate by remember(adToEdit) { mutableStateOf(adToEdit?.walkInDate ?: "Mon - Sat (10:00 AM - 5:00 PM)") }
    var salaryOrPerks by remember(adToEdit) { mutableStateOf(adToEdit?.salaryOrPerks ?: "₹60,000 - ₹2,00,000 + Hostel") }
    var contactPhone by remember(adToEdit) { mutableStateOf(adToEdit?.contactPhone ?: "") }
    var contactEmail by remember(adToEdit) { mutableStateOf(adToEdit?.contactEmail ?: "") }
    var description by remember(adToEdit) { mutableStateOf(adToEdit?.description ?: "") }

    var selectedThemeIndex by remember(adToEdit) {
        mutableStateOf(
            ColorThemeOptions.indexOfFirst { it.startColor == adToEdit?.bannerGradientStart }.takeIf { it >= 0 } ?: 0
        )
    }

    // Open positions
    val commonRoles = listOf(
        "ICU Intensivist (MD)",
        "RMO / Ward Doctor",
        "OT & ICU Staff Nurse",
        "Clinical Pharmacist",
        "Lab Technician (DMLT)",
        "CT/MRI Technician",
        "Gynecologist (MS)",
        "Physiotherapist (BPT)"
    )
    val openPositionsList = remember(adToEdit) {
        mutableStateListOf<String>().apply {
            if (adToEdit != null && adToEdit.openPositions.isNotEmpty()) {
                addAll(adToEdit.openPositions)
            } else {
                addAll(listOf("ICU Intensivist (MD)", "OT & ICU Staff Nurse", "Clinical Pharmacist"))
            }
        }
    }
    var newRoleInput by remember { mutableStateOf("") }

    // Highlights
    val commonHighlights = listOf(
        "NABH & NABL Accredited",
        "Spot Offer Letters",
        "Free Accommodation & Hostel",
        "PF + Gratuity + Mediclaim",
        "Performance Bonus Included",
        "Shift Allowance & Canteen"
    )
    val highlightsList = remember(adToEdit) {
        mutableStateListOf<String>().apply {
            if (adToEdit != null && adToEdit.highlights.isNotEmpty()) {
                addAll(adToEdit.highlights)
            } else {
                addAll(listOf("NABH & NABL Accredited", "Spot Offer Letters", "Subsidized Hostel"))
            }
        }
    }
    var newHighlightInput by remember { mutableStateOf("") }

    val currentTheme = ColorThemeOptions.getOrElse(selectedThemeIndex) { ColorThemeOptions[0] }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Edit Mode Warning / Info
        if (adToEdit != null) {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(Icons.Default.Edit, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Text(
                            text = if (isGujarati) "જાહેરાત સુધારણા મોડ" else "Editing Ad: ${adToEdit.hospitalName}",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp
                        )
                    }

                    TextButton(onClick = onCancelEdit) {
                        Text(text = if (isGujarati) "રદ કરો" else "Cancel")
                    }
                }
            }
        }

        // Live Reactive Card Preview Box
        Text(
            text = if (isGujarati) "📱 હોમપેજ લાઈવ પ્રિવ્યૂ:" else "📱 Live Homepage Card Preview:",
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        val previewAd = HospitalAd(
            id = adToEdit?.id ?: "preview_ad",
            hospitalName = if (hospitalName.isNotBlank()) hospitalName else "Sample Multi-Specialty Hospital",
            hospitalNameGu = if (hospitalNameGu.isNotBlank()) hospitalNameGu else (if (hospitalName.isNotBlank()) hospitalName else "સેમ્પલ મલ્ટી-સ્પેશિયાલિટી હોસ્પિટલ"),
            headline = if (headline.isNotBlank()) headline else "Mega Walk-In Drive for ICU Staff & Doctors",
            headlineGu = if (headlineGu.isNotBlank()) headlineGu else (if (headline.isNotBlank()) headline else "ICU સ્ટાફ અને ડૉક્ટર્સ માટે મેગા વૉક-ઇન ડ્રાઇવ"),
            badge = badge,
            badgeGu = when (badge) {
                "WALK-IN DRIVE" -> "વૉક-ઇન ડ્રાઇવ"
                "URGENT HIRING" -> "તાત્કાલિક ભરતી"
                "TOP RECRUITER" -> "ટોપ હોસ્પિટલ"
                else -> "વિશેષ જાહેરાત"
            },
            location = if (location.isNotBlank()) location else "Ahmedabad, Gujarat",
            walkInDate = if (walkInDate.isNotBlank()) walkInDate else "Mon - Sat (10 AM - 5 PM)",
            salaryOrPerks = if (salaryOrPerks.isNotBlank()) salaryOrPerks else "₹60,000 - ₹1,80,000",
            contactPhone = if (contactPhone.isNotBlank()) contactPhone else "+91 98765 43210",
            contactEmail = contactEmail,
            bannerGradientStart = currentTheme.startColor,
            bannerGradientEnd = currentTheme.endColor,
            openPositions = openPositionsList.toList(),
            highlights = highlightsList.toList(),
            description = description,
            isWalkIn = badge == "WALK-IN DRIVE"
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f))
                .padding(12.dp),
            contentAlignment = Alignment.Center
        ) {
            HospitalAdCard(
                ad = previewAd,
                isGujarati = isGujarati,
                onViewDetails = {},
                onCallHospital = {},
                onShareAd = {}
            )
        }

        // Section 1: Basic Hospital Profile
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Default.LocalHospital, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Text(
                        text = if (isGujarati) "૧. હોસ્પિટલ વિગતો" else "1. Hospital Profile",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                // Hospital Name English
                OutlinedTextField(
                    value = hospitalName,
                    onValueChange = { hospitalName = it },
                    label = { Text(if (isGujarati) "હોસ્પિટલનું નામ (English) *" else "Hospital Name (English) *") },
                    placeholder = { Text("e.g. Sterling Multi-Specialty Hospital") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("admin_input_hospital_name"),
                    shape = RoundedCornerShape(10.dp),
                    singleLine = true
                )

                // Hospital Name Gujarati
                OutlinedTextField(
                    value = hospitalNameGu,
                    onValueChange = { hospitalNameGu = it },
                    label = { Text(if (isGujarati) "હોસ્પિટલનું નામ (ગુજરાતી)" else "Hospital Name (Gujarati)") },
                    placeholder = { Text("દા.ત. સ્ટર્લિંગ મલ્ટી-સ્પેશિયાલિટી હોસ્પિટલ") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    singleLine = true
                )

                // Location / City
                OutlinedTextField(
                    value = location,
                    onValueChange = { location = it },
                    label = { Text(if (isGujarati) "સ્થળ / શહેર *" else "Location / City / Address *") },
                    placeholder = { Text("e.g. S.G. Highway, Ahmedabad") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("admin_input_location"),
                    shape = RoundedCornerShape(10.dp),
                    singleLine = true,
                    leadingIcon = { Icon(Icons.Default.LocationOn, contentDescription = null) }
                )

                // Quick City Chips
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    listOf("Ahmedabad", "Surat", "Vadodara", "Rajkot", "Bhavnagar", "Gandhinagar", "Jamnagar").forEach { city ->
                        Surface(
                            onClick = { location = "$city, Gujarat" },
                            shape = RoundedCornerShape(8.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant
                        ) {
                            Text(
                                text = city,
                                fontSize = 11.sp,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            }
        }

        // Section 2: Ad Headline, Badge & Theme
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Default.Campaign, contentDescription = null, tint = SleekPurplePrimary)
                    Text(
                        text = if (isGujarati) "૨. જાહેરાત હેડલાઇન & બેનર થીમ" else "2. Ad Title & Color Theme",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                // Headline English
                OutlinedTextField(
                    value = headline,
                    onValueChange = { headline = it },
                    label = { Text(if (isGujarati) "જાહેરાત મુખ્ય હેડલાઇન (English) *" else "Catchy Ad Headline (English) *") },
                    placeholder = { Text("e.g. Urgent Walk-In Drive for ICU Staff & Doctors") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("admin_input_headline"),
                    shape = RoundedCornerShape(10.dp)
                )

                // Headline Gujarati
                OutlinedTextField(
                    value = headlineGu,
                    onValueChange = { headlineGu = it },
                    label = { Text(if (isGujarati) "હેડલાઇન (ગુજરાતી)" else "Headline (Gujarati)") },
                    placeholder = { Text("દા.ત. ICU સ્ટાફ અને ડૉક્ટર્સ માટે તાત્કાલિક વૉક-ઇન ડ્રાઇવ") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp)
                )

                // Badge Picker
                Text(
                    text = if (isGujarati) "જાહેરાત બેજ (Ad Category Badge):" else "Select Ad Badge Category:",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    listOf("WALK-IN DRIVE", "URGENT HIRING", "TOP RECRUITER", "FEATURED HOSPITAL", "SPOT OFFER").forEach { b ->
                        FilterChip(
                            selected = badge == b,
                            onClick = { badge = b },
                            label = { Text(b, fontSize = 11.sp, fontWeight = FontWeight.Bold) }
                        )
                    }
                }

                // Theme Gradient Picker
                Text(
                    text = if (isGujarati) "બેનર કલર ગ્રેડિયન્ટ પસંદ કરો:" else "Select Banner Visual Gradient Theme:",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    ColorThemeOptions.forEachIndexed { index, theme ->
                        val isSelected = selectedThemeIndex == index
                        Surface(
                            onClick = { selectedThemeIndex = index },
                            shape = RoundedCornerShape(12.dp),
                            color = Color(theme.startColor),
                            border = if (isSelected) androidx.compose.foundation.BorderStroke(3.dp, MaterialTheme.colorScheme.onSurface) else null,
                            modifier = Modifier.size(width = 90.dp, height = 44.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.horizontalGradient(listOf(Color(theme.startColor), Color(theme.endColor)))
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                if (isSelected) {
                                    Icon(Icons.Default.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                                } else {
                                    Text(
                                        text = if (isGujarati) theme.nameGu else theme.name,
                                        color = Color.White,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Section 3: Walk-in Timing, Salary & HR Contact
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Default.Phone, contentDescription = null, tint = VerifiedGreen)
                    Text(
                        text = if (isGujarati) "૩. તારીખ, પેકેજ & HR સંપર્ક" else "3. Dates, Compensation & HR Contact",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                // Walk-in Date / Time
                OutlinedTextField(
                    value = walkInDate,
                    onValueChange = { walkInDate = it },
                    label = { Text(if (isGujarati) "વૉક-ઇન તારીખ & સમય *" else "Walk-in Date & Timing *") },
                    placeholder = { Text("e.g. Mon - Sat (10:00 AM - 5:00 PM)") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    singleLine = true,
                    leadingIcon = { Icon(Icons.Default.CalendarMonth, contentDescription = null) }
                )

                // Salary / Perks
                OutlinedTextField(
                    value = salaryOrPerks,
                    onValueChange = { salaryOrPerks = it },
                    label = { Text(if (isGujarati) "સેલરી પેકેજ & ભથ્થાઓ *" else "Salary Package & Benefits *") },
                    placeholder = { Text("e.g. ₹60,000 - ₹1,80,000 + Hostel") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    singleLine = true,
                    leadingIcon = { Icon(Icons.Default.MonetizationOn, contentDescription = null) }
                )

                // Contact Phone
                OutlinedTextField(
                    value = contactPhone,
                    onValueChange = { contactPhone = it },
                    label = { Text(if (isGujarati) "HR કૉન્ટેક્ટ મોબાઇલ નંબર *" else "HR Contact Phone *") },
                    placeholder = { Text("98765 43210") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("admin_input_phone"),
                    shape = RoundedCornerShape(10.dp),
                    singleLine = true,
                    leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null) }
                )

                // Contact Email
                OutlinedTextField(
                    value = contactEmail,
                    onValueChange = { contactEmail = it },
                    label = { Text(if (isGujarati) "HR ઇમેલ (વૈકલ્પિક)" else "HR Recruitment Email (Optional)") },
                    placeholder = { Text("careers@hospital.com") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    singleLine = true,
                    leadingIcon = { Icon(Icons.Default.Email, contentDescription = null) }
                )
            }
        }

        // Section 4: Open Positions & Highlights Tag Builder
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Default.CheckCircle, contentDescription = null, tint = SleekPurplePrimary)
                    Text(
                        text = if (isGujarati) "૪. જરૂરી હોદ્દાઓ (Open Vacancies)" else "4. Open Positions & Vacancies",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                // Quick add suggestion chips
                Text(
                    text = if (isGujarati) "ઝડપી ઉમેરો (ટેપ કરો):" else "Quick Add Roles (Tap to Add):",
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    commonRoles.forEach { role ->
                        val isAdded = openPositionsList.contains(role)
                        Surface(
                            onClick = {
                                if (isAdded) openPositionsList.remove(role)
                                else openPositionsList.add(role)
                            },
                            shape = RoundedCornerShape(8.dp),
                            color = if (isAdded) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                if (isAdded) {
                                    Icon(Icons.Default.Check, contentDescription = null, modifier = Modifier.size(12.dp))
                                }
                                Text(
                                    text = role,
                                    fontSize = 11.sp,
                                    fontWeight = if (isAdded) FontWeight.Bold else FontWeight.Normal
                                )
                            }
                        }
                    }
                }

                // Custom Role input
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = newRoleInput,
                        onValueChange = { newRoleInput = it },
                        placeholder = { Text("Add custom role...") },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(8.dp),
                        singleLine = true
                    )

                    Button(
                        onClick = {
                            if (newRoleInput.isNotBlank()) {
                                openPositionsList.add(newRoleInput.trim())
                                newRoleInput = ""
                            }
                        },
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text("Add")
                    }
                }

                // Active List of selected positions
                if (openPositionsList.isNotEmpty()) {
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        openPositionsList.forEach { p ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f))
                                    .padding(horizontal = 8.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(Icons.Default.CheckCircle, contentDescription = null, tint = VerifiedGreen, modifier = Modifier.size(14.dp))
                                    Text(text = p, fontSize = 12.sp)
                                }
                                IconButton(
                                    onClick = { openPositionsList.remove(p) },
                                    modifier = Modifier.size(20.dp)
                                ) {
                                    Icon(Icons.Default.Close, contentDescription = "Remove", modifier = Modifier.size(14.dp))
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))

                // Additional Description
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text(if (isGujarati) "હોસ્પિટલ વિગત / નોંધ (Description)" else "About Walk-in Drive / Instructions") },
                    placeholder = { Text("e.g. Candidates must bring 2 copies of resume, degree certificates and ID proof.") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    minLines = 2
                )
            }
        }

        // Section 5: Publish Button
        Button(
            onClick = {
                if (hospitalName.isBlank() || contactPhone.isBlank() || headline.isBlank()) {
                    return@Button
                }
                val newAd = HospitalAd(
                    id = adToEdit?.id ?: "ad_${System.currentTimeMillis()}",
                    hospitalName = hospitalName.trim(),
                    hospitalNameGu = if (hospitalNameGu.isNotBlank()) hospitalNameGu.trim() else hospitalName.trim(),
                    headline = headline.trim(),
                    headlineGu = if (headlineGu.isNotBlank()) headlineGu.trim() else headline.trim(),
                    badge = badge,
                    badgeGu = when (badge) {
                        "WALK-IN DRIVE" -> "વૉક-ઇન ડ્રાઇવ"
                        "URGENT HIRING" -> "તાત્કાલિક ભરતી"
                        "TOP RECRUITER" -> "ટોપ હોસ્પિટલ"
                        "SPOT OFFER" -> "સ્પોટ ઓફર"
                        else -> "વિશેષ જાહેરાત"
                    },
                    location = location.trim(),
                    walkInDate = walkInDate.trim(),
                    salaryOrPerks = salaryOrPerks.trim(),
                    contactPhone = contactPhone.trim(),
                    contactEmail = contactEmail.trim(),
                    bannerGradientStart = currentTheme.startColor,
                    bannerGradientEnd = currentTheme.endColor,
                    openPositions = if (openPositionsList.isNotEmpty()) openPositionsList.toList() else listOf("Doctors", "Nurses", "Paramedical"),
                    highlights = if (highlightsList.isNotEmpty()) highlightsList.toList() else listOf("Verified Hospital", "Spot Evaluation"),
                    description = description.trim(),
                    isWalkIn = badge == "WALK-IN DRIVE",
                    isVerifiedHospital = true
                )
                onPublish(newAd)
            },
            enabled = hospitalName.isNotBlank() && contactPhone.isNotBlank() && headline.isNotBlank(),
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .testTag("admin_publish_ad_button"),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = if (adToEdit != null) Icons.Default.CheckCircle else Icons.Default.Publish,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
                Text(
                    text = if (adToEdit != null)
                        (if (isGujarati) "જાહેરાત અપડેટ કરો (Update Ad)" else "Update Advertisement")
                    else
                        (if (isGujarati) "જાહેરાત હોમપેજ પર લાઈવ કરો (Publish Ad)" else "Publish Ad to Homepage"),
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}
