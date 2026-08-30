package com.example.ui.components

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
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.Apartment
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DirectionsWalk
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
import com.example.ui.theme.VerifiedGreen
import com.example.ui.viewmodel.JobSeekerViewModel

@Composable
fun HospitalAdSection(
    ads: List<HospitalAd>,
    isGujarati: Boolean,
    viewModel: JobSeekerViewModel,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var selectedAdForDetail by remember { mutableStateOf<HospitalAd?>(null) }
    var showPostAdDialog by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp)
    ) {
        // Section Header Row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFFEF3C7)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Campaign,
                        contentDescription = null,
                        tint = Color(0xFFD97706),
                        modifier = Modifier.size(18.dp)
                    )
                }
                Column {
                    Text(
                        text = if (isGujarati) "હોસ્પિટલ એડવર્ટાઇઝમેન્ટ્સ" else "Hospital Advertisements",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = if (isGujarati) "વૉક-ઇન ઇન્ટરવ્યુ & વિશેષ જાહેરાતો" else "Walk-in Drives & Sponsored Ads",
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                // Admin Panel Button
                Surface(
                    onClick = { viewModel.navigateTo("admin") },
                    shape = RoundedCornerShape(20.dp),
                    color = Color(0xFFFEF3C7),
                    modifier = Modifier.testTag("open_admin_panel_section_button")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.AdminPanelSettings,
                            contentDescription = "Admin Panel",
                            tint = Color(0xFFD97706),
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = if (isGujarati) "એડમિન" else "Admin",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFD97706)
                        )
                    }
                }

                // Post Your Ad Button
                Surface(
                    onClick = { viewModel.navigateTo("admin") },
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f),
                    modifier = Modifier.testTag("post_hospital_ad_button")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "Post Ad",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = if (isGujarati) "જાહેરાત આપો" else "+ Post Ad",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Horizontal Carousel of Hospital Ads
        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("hospital_ads_carousel"),
            contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            items(ads, key = { it.id }) { ad ->
                HospitalAdCard(
                    ad = ad,
                    isGujarati = isGujarati,
                    onViewDetails = { selectedAdForDetail = ad },
                    onCallHospital = {
                        val intent = Intent(Intent.ACTION_DIAL).apply {
                            data = Uri.parse("tel:${ad.contactPhone.replace(" ", "")}")
                        }
                        context.startActivity(intent)
                    },
                    onShareAd = {
                        val shareText = if (isGujarati)
                            "🏥 હોસ્પિટલ જાહેરાત: ${ad.hospitalNameGu}\n📌 ${ad.headlineGu}\n📍 સ્થળ: ${ad.location}\n💰 પેકેજ: ${ad.salaryOrPerks}\n📞 સંપર્ક: ${ad.contactPhone}\n\nમેડિરેગ જોબ્સ એપ પર જુઓ."
                        else
                            "🏥 Hospital Opening: ${ad.hospitalName}\n📌 ${ad.headline}\n📍 Location: ${ad.location}\n💰 Package: ${ad.salaryOrPerks}\n📞 Contact: ${ad.contactPhone}\n\nShared via MediReg Jobs."
                        val intent = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(Intent.EXTRA_SUBJECT, ad.headline)
                            putExtra(Intent.EXTRA_TEXT, shareText)
                        }
                        context.startActivity(Intent.createChooser(intent, "Share Hospital Ad"))
                    }
                )
            }
        }
    }

    // Detail Modal Flyer Dialog
    selectedAdForDetail?.let { ad ->
        HospitalAdDetailDialog(
            ad = ad,
            isGujarati = isGujarati,
            onDismiss = { selectedAdForDetail = null },
            context = context
        )
    }

    // Post Hospital Ad Dialog
    if (showPostAdDialog) {
        PostHospitalAdDialog(
            isGujarati = isGujarati,
            onDismiss = { showPostAdDialog = false },
            onSubmit = { newAd ->
                viewModel.postHospitalAd(newAd)
                showPostAdDialog = false
                Toast.makeText(
                    context,
                    if (isGujarati) "હોસ્પિટલ જાહેરાત સફળતાપૂર્વક પોસ્ટ થઈ!" else "Hospital Ad posted successfully!",
                    Toast.LENGTH_SHORT
                ).show()
            }
        )
    }
}

@Composable
fun HospitalAdCard(
    ad: HospitalAd,
    isGujarati: Boolean,
    onViewDetails: () -> Unit,
    onCallHospital: () -> Unit,
    onShareAd: () -> Unit,
    modifier: Modifier = Modifier
) {
    val gradientBrush = Brush.linearGradient(
        colors = listOf(
            Color(ad.bannerGradientStart),
            Color(ad.bannerGradientEnd)
        )
    )

    Card(
        modifier = modifier
            .width(300.dp)
            .clickable { onViewDetails() }
            .testTag("hospital_ad_card_${ad.id}"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            // Gradient Header Banner
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(gradientBrush)
                    .padding(14.dp)
            ) {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        // Badge (WALK-IN / URGENT)
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = Color.White.copy(alpha = 0.25f)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                if (ad.isWalkIn) {
                                    Icon(
                                        imageVector = Icons.Default.DirectionsWalk,
                                        contentDescription = null,
                                        tint = Color.White,
                                        modifier = Modifier.size(12.dp)
                                    )
                                } else {
                                    Icon(
                                        imageVector = Icons.Default.Star,
                                        contentDescription = null,
                                        tint = Color.White,
                                        modifier = Modifier.size(12.dp)
                                    )
                                }
                                Text(
                                    text = if (isGujarati) ad.badgeGu else ad.badge,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }
                        }

                        // Verified Hospital Icon
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Verified,
                                contentDescription = "Verified Hospital",
                                tint = Color(0xFF6EE7B7),
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "VERIFIED",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF6EE7B7)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = if (isGujarati) ad.hospitalNameGu else ad.hospitalName,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )

                    Spacer(modifier = Modifier.height(2.dp))

                    Text(
                        text = if (isGujarati) ad.headlineGu else ad.headline,
                        fontSize = 12.sp,
                        color = Color.White.copy(alpha = 0.9f),
                        maxLines = 2,
                        lineHeight = 16.sp,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            // Body Details
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp)
            ) {
                // Location & Walk-in Timing
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.LocationOn,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = ad.location,
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.CalendarMonth,
                        contentDescription = null,
                        tint = Color(0xFFD97706),
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = ad.walkInDate,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFFD97706),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Salary / Perks Highlight Chip
                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.MonetizationOn,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = ad.salaryOrPerks,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Action Buttons (Call HR & View Details)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Button(
                        onClick = onCallHospital,
                        modifier = Modifier
                            .weight(1f)
                            .height(36.dp),
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary
                        )
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Phone,
                                contentDescription = null,
                                modifier = Modifier.size(12.dp)
                            )
                            Text(
                                text = if (isGujarati) "કૉલ કરો" else "Call HR",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    IconButton(
                        onClick = onShareAd,
                        modifier = Modifier.size(36.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Share,
                            contentDescription = "Share",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun HospitalAdDetailDialog(
    ad: HospitalAd,
    isGujarati: Boolean,
    onDismiss: () -> Unit,
    context: Context
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = null,
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Header Banner
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(
                            Brush.linearGradient(
                                colors = listOf(Color(ad.bannerGradientStart), Color(ad.bannerGradientEnd))
                            )
                        )
                        .padding(16.dp)
                ) {
                    Column {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = Color.White.copy(alpha = 0.25f)
                        ) {
                            Text(
                                text = if (isGujarati) ad.badgeGu else ad.badge,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = if (isGujarati) ad.hospitalNameGu else ad.hospitalName,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = if (isGujarati) ad.headlineGu else ad.headline,
                            fontSize = 13.sp,
                            color = Color.White.copy(alpha = 0.9f)
                        )
                    }
                }

                // Info Cards
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(Icons.Default.LocationOn, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(16.dp))
                            Text(text = ad.location, fontSize = 13.sp, fontWeight = FontWeight.Medium)
                        }

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(Icons.Default.CalendarMonth, contentDescription = null, tint = Color(0xFFD97706), modifier = Modifier.size(16.dp))
                            Text(text = ad.walkInDate, fontSize = 13.sp, fontWeight = FontWeight.Medium)
                        }

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(Icons.Default.MonetizationOn, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(16.dp))
                            Text(text = ad.salaryOrPerks, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                        }
                    }
                }

                // Description
                if (ad.description.isNotBlank()) {
                    Text(
                        text = if (isGujarati) "વિગતવાર માહિતી:" else "About This Opening:",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = ad.description,
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        lineHeight = 18.sp
                    )
                }

                // Open Positions
                if (ad.openPositions.isNotEmpty()) {
                    Text(
                        text = if (isGujarati) "જરૂરી હોદ્દાઓ (Open Vacancies):" else "Open Positions:",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                    ad.openPositions.forEach { pos ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = VerifiedGreen, modifier = Modifier.size(14.dp))
                            Text(text = pos, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface)
                        }
                    }
                }

                // Hospital Highlights
                if (ad.highlights.isNotEmpty()) {
                    Text(
                        text = if (isGujarati) "હોસ્પિટલ સુવિધાઓ & ફાયદા:" else "Key Highlights & Benefits:",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                    ad.highlights.forEach { hl ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFD97706), modifier = Modifier.size(14.dp))
                            Text(text = hl, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface)
                        }
                    }
                }

                // Contact Section
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f)),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = if (isGujarati) "HR સંપર્ક વિગતો:" else "HR Contact Details:",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(text = "📞 ${ad.contactPhone}", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        if (ad.contactEmail.isNotBlank()) {
                            Text(text = "✉️ ${ad.contactEmail}", fontSize = 12.sp)
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val intent = Intent(Intent.ACTION_DIAL).apply {
                        data = Uri.parse("tel:${ad.contactPhone.replace(" ", "")}")
                    }
                    context.startActivity(intent)
                },
                shape = RoundedCornerShape(10.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(Icons.Default.Phone, contentDescription = null, modifier = Modifier.size(16.dp))
                    Text(text = if (isGujarati) "કૉલ કરો" else "Call Hospital")
                }
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(text = if (isGujarati) "બંધ કરો" else "Close")
            }
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PostHospitalAdDialog(
    isGujarati: Boolean,
    onDismiss: () -> Unit,
    onSubmit: (HospitalAd) -> Unit
) {
    var hospitalName by remember { mutableStateOf("") }
    var headline by remember { mutableStateOf("") }
    var badge by remember { mutableStateOf("WALK-IN DRIVE") }
    var location by remember { mutableStateOf("Ahmedabad, Gujarat") }
    var walkInDate by remember { mutableStateOf("Mon - Sat (10 AM - 4 PM)") }
    var salaryOrPerks by remember { mutableStateOf("₹50,000 - ₹1,50,000 / Month") }
    var contactPhone by remember { mutableStateOf("") }
    var contactEmail by remember { mutableStateOf("") }
    var openPositionsText by remember { mutableStateOf("RMO Doctors, ICU Staff Nurse, Pharmacist") }
    var description by remember { mutableStateOf("") }

    val badgesList = listOf("WALK-IN DRIVE", "URGENT HIRING", "TOP RECRUITER", "SPECIAL ANNOUNCEMENT")

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.LocalHospital,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(24.dp)
                )
                Text(
                    text = if (isGujarati) "હોસ્પિટલ જાહેરાત મૂકો" else "Post Hospital Advertisement",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = if (isGujarati)
                        "તમારી હોસ્પિટલની ભરતી અથવા વૉક-ઇન ડ્રાઇવની જાહેરાત અહીં આપો."
                    else
                        "Publish your hospital recruitment drive or vacancy flyer here.",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                // Hospital Name
                OutlinedTextField(
                    value = hospitalName,
                    onValueChange = { hospitalName = it },
                    label = { Text(if (isGujarati) "હોસ્પિટલનું નામ *" else "Hospital Name *") },
                    placeholder = { Text("e.g. Shalby Multispecialty Hospital") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    singleLine = true
                )

                // Headline
                OutlinedTextField(
                    value = headline,
                    onValueChange = { headline = it },
                    label = { Text(if (isGujarati) "જાહેરાત હેડલાઇન *" else "Ad Headline / Title *") },
                    placeholder = { Text("e.g. Urgent Walk-In for ICU Staff & RMO") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp)
                )

                // Badge Picker
                Text(
                    text = if (isGujarati) "જાહેરાત પ્રકાર (Badge):" else "Ad Badge Category:",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    badgesList.forEach { b ->
                        Surface(
                            onClick = { badge = b },
                            shape = RoundedCornerShape(12.dp),
                            color = if (badge == b) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant
                        ) {
                            Text(
                                text = b,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (badge == b) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }
                }

                // Location
                OutlinedTextField(
                    value = location,
                    onValueChange = { location = it },
                    label = { Text(if (isGujarati) "સ્થળ / શહેર *" else "Location / City *") },
                    placeholder = { Text("e.g. Ring Road, Surat") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    singleLine = true
                )

                // Walk-in Date / Time
                OutlinedTextField(
                    value = walkInDate,
                    onValueChange = { walkInDate = it },
                    label = { Text(if (isGujarati) "વૉક-ઇન તારીખ / સમય" else "Walk-in Date & Timing") },
                    placeholder = { Text("e.g. 1st - 5th Sept, 10 AM to 5 PM") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    singleLine = true
                )

                // Salary / Perks
                OutlinedTextField(
                    value = salaryOrPerks,
                    onValueChange = { salaryOrPerks = it },
                    label = { Text(if (isGujarati) "સેલરી / પેકેજ" else "Salary / Package & Benefits") },
                    placeholder = { Text("e.g. ₹60,000 - ₹1,80,000 + Hostel") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    singleLine = true
                )

                // Contact Phone
                OutlinedTextField(
                    value = contactPhone,
                    onValueChange = { contactPhone = it },
                    label = { Text(if (isGujarati) "HR કૉન્ટેક્ટ નંબર *" else "HR Contact Phone *") },
                    placeholder = { Text("9876543210") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    singleLine = true
                )

                // Open Positions
                OutlinedTextField(
                    value = openPositionsText,
                    onValueChange = { openPositionsText = it },
                    label = { Text(if (isGujarati) "જરૂરી હોદ્દાઓ (અલ્પવિરામથી અલગ કરો)" else "Open Positions (comma separated)") },
                    placeholder = { Text("MBBS Doctor, OT Nurse, X-Ray Tech") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp)
                )

                // Description
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text(if (isGujarati) "વધારાની વિગતો" else "Additional Description") },
                    placeholder = { Text("e.g. Bring updated CV, certificates, and ID proof.") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    minLines = 2
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (hospitalName.isBlank() || contactPhone.isBlank()) {
                        return@Button
                    }
                    val positions = openPositionsText.split(",").map { it.trim() }.filter { it.isNotBlank() }
                    val newAd = HospitalAd(
                        id = "custom_ad_${System.currentTimeMillis()}",
                        hospitalName = hospitalName,
                        hospitalNameGu = hospitalName,
                        headline = if (headline.isNotBlank()) headline else "Medical Staffing Walk-In Drive",
                        headlineGu = if (headline.isNotBlank()) headline else "મેડિકલ સ્ટાફિંગ વૉક-ઇન ડ્રાઇવ",
                        badge = badge,
                        badgeGu = when (badge) {
                            "WALK-IN DRIVE" -> "વૉક-ઇન ડ્રાઇવ"
                            "URGENT HIRING" -> "તાત્કાલિક ભરતી"
                            "TOP RECRUITER" -> "ટોપ હોસ્પિટલ"
                            else -> "વિશેષ જાહેરાત"
                        },
                        location = location,
                        walkInDate = walkInDate,
                        salaryOrPerks = salaryOrPerks,
                        contactPhone = contactPhone,
                        contactEmail = contactEmail,
                        openPositions = if (positions.isNotEmpty()) positions else listOf("Doctors", "Nurses", "Paramedical"),
                        highlights = listOf("Verified Hospital Listing", "Spot Evaluation", "Immediate Joining"),
                        description = description,
                        isWalkIn = badge == "WALK-IN DRIVE",
                        bannerGradientStart = 0xFF6366F1,
                        bannerGradientEnd = 0xFF312E81
                    )
                    onSubmit(newAd)
                },
                enabled = hospitalName.isNotBlank() && contactPhone.isNotBlank(),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text(text = if (isGujarati) "જાહેરાત પબ્લિશ કરો" else "Publish Ad")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(text = if (isGujarati) "રદ કરો" else "Cancel")
            }
        }
    )
}
