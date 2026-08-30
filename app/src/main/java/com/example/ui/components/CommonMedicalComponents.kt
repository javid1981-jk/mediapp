package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Healing
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.LocalPharmacy
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.MedicalCategoryType
import com.example.ui.theme.DoctorBadgeColor
import com.example.ui.theme.DoctorBadgeLight
import com.example.ui.theme.NurseBadgeColor
import com.example.ui.theme.NurseBadgeLight
import com.example.ui.theme.ParamedicalBadgeColor
import com.example.ui.theme.ParamedicalBadgeLight
import com.example.ui.theme.PharmacyBadgeColor
import com.example.ui.theme.PharmacyBadgeLight
import com.example.ui.theme.SleekPurpleDark
import com.example.ui.theme.SleekPurplePrimary
import com.example.ui.theme.VerifiedGreen
import com.example.ui.theme.VerifiedGreenDark
import com.example.ui.theme.VerifiedGreenLight

@Composable
fun MedicalAvatar(
    category: String,
    gender: String,
    photoUri: String = "",
    size: Int = 56,
    modifier: Modifier = Modifier
) {
    val (bgColor, iconColor, icon) = getCategoryVisuals(category)

    Box(
        modifier = modifier
            .size(size.dp)
            .clip(CircleShape)
            .background(bgColor)
            .border(2.dp, iconColor.copy(alpha = 0.3f), CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = "Medical Professional Photo",
            tint = iconColor,
            modifier = Modifier.size((size * 0.58).dp)
        )
    }
}

fun getCategoryVisuals(category: String): Triple<Color, Color, ImageVector> {
    return when (category.lowercase()) {
        "doctors", "doctor", "ડોક્ટર્સ" -> Triple(DoctorBadgeLight, DoctorBadgeColor, Icons.Default.MedicalServices)
        "nursing", "nurse", "નર્સિંગ" -> Triple(NurseBadgeLight, NurseBadgeColor, Icons.Default.LocalHospital)
        "pharmacy", "pharmacist", "ફાર્મસી" -> Triple(PharmacyBadgeLight, PharmacyBadgeColor, Icons.Default.LocalPharmacy)
        "paramedical", "પેરામેડિકલ" -> Triple(ParamedicalBadgeLight, ParamedicalBadgeColor, Icons.Default.Science)
        else -> Triple(DoctorBadgeLight, DoctorBadgeColor, Icons.Default.Healing)
    }
}

@Composable
fun VerifiedBadgePill(
    status: String = "Council Verified",
    isVerified: Boolean = true,
    modifier: Modifier = Modifier
) {
    Surface(
        color = if (isVerified) VerifiedGreenLight else MaterialTheme.colorScheme.surfaceVariant,
        shape = RoundedCornerShape(12.dp),
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            if (isVerified) VerifiedGreen.copy(alpha = 0.5f) else MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
        ),
        modifier = modifier.testTag("verified_badge_pill")
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = if (isVerified) Icons.Filled.CheckCircle else Icons.Filled.VerifiedUser,
                contentDescription = "Verification status",
                tint = if (isVerified) VerifiedGreenDark else MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(14.dp)
            )
            Text(
                text = status,
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                color = if (isVerified) VerifiedGreenDark else MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun CategoryHorizontalSelector(
    selectedCategory: String?,
    isGujarati: Boolean,
    onSelect: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val categories = listOf(
        Pair("All", if (isGujarati) "બધા" else "All"),
        Pair("Doctors", if (isGujarati) "ડોક્ટર્સ" else "Doctors"),
        Pair("Nursing", if (isGujarati) "નર્સિંગ" else "Nursing"),
        Pair("Pharmacy", if (isGujarati) "ફાર્મસી" else "Pharmacy"),
        Pair("Paramedical", if (isGujarati) "પેરામેડિકલ" else "Paramedical")
    )

    Row(
        modifier = modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        categories.forEach { (key, title) ->
            val isSelected = (selectedCategory == null && key == "All") || selectedCategory == key

            FilterChip(
                selected = isSelected,
                onClick = { onSelect(key) },
                label = {
                    Text(
                        text = title,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                    )
                },
                leadingIcon = {
                    val icon = when (key) {
                        "Doctors" -> Icons.Default.MedicalServices
                        "Nursing" -> Icons.Default.LocalHospital
                        "Pharmacy" -> Icons.Default.LocalPharmacy
                        "Paramedical" -> Icons.Default.Science
                        else -> Icons.Default.FilterList
                    }
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                    selectedLabelColor = Color.White,
                    selectedLeadingIconColor = Color.White,
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                shape = RoundedCornerShape(20.dp)
            )
        }
    }
}

@Composable
fun CategoryPill(
    category: String,
    modifier: Modifier = Modifier
) {
    val (bgColor, textColor, icon) = getCategoryVisuals(category)

    Surface(
        color = bgColor,
        shape = RoundedCornerShape(8.dp),
        modifier = modifier
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = textColor,
                modifier = Modifier.size(12.dp)
            )
            Text(
                text = category,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = textColor
            )
        }
    }
}

@Composable
fun MedicalStepProgress(
    currentStep: Int,
    totalSteps: Int = 4,
    stepsTitles: List<String>,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            for (i in 1..totalSteps) {
                val isCompleted = i < currentStep
                val isCurrent = i == currentStep

                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(
                            when {
                                isCompleted -> VerifiedGreen
                                isCurrent -> SleekPurplePrimary
                                else -> MaterialTheme.colorScheme.surfaceVariant
                            }
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    if (isCompleted) {
                        Icon(
                            imageVector = Icons.Outlined.Check,
                            contentDescription = "Step $i completed",
                            tint = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                    } else {
                        Text(
                            text = "$i",
                            color = if (isCurrent) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp
                        )
                    }
                }

                if (i < totalSteps) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(3.dp)
                            .padding(horizontal = 4.dp)
                            .background(
                                if (i < currentStep) VerifiedGreen else MaterialTheme.colorScheme.outline.copy(alpha = 0.3f),
                                RoundedCornerShape(2.dp)
                            )
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Step $currentStep of $totalSteps: ${stepsTitles.getOrElse(currentStep - 1) { "" }}",
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.primary
        )
    }
}

@Composable
fun DigitalMedicalIdCard(
    fullName: String,
    category: String,
    qualification: String,
    specialization: String,
    registrationNumber: String,
    experience: String,
    cityDistrict: String,
    availability: String,
    isVerified: Boolean,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("digital_medical_id_card"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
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
                .padding(18.dp)
        ) {
            Column {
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
                                .size(28.dp)
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.2f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.MedicalServices,
                                contentDescription = null,
                                tint = Color(0xFFE8DEF8),
                                modifier = Modifier.size(16.dp)
                            )
                        }
                        Column {
                            Text(
                                text = "MED-VERIFIED PASS",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFE8DEF8),
                                letterSpacing = 1.sp
                            )
                            Text(
                                text = "Healthcare Professional Registry",
                                fontSize = 9.sp,
                                color = Color.White.copy(alpha = 0.7f)
                            )
                        }
                    }

                    if (isVerified) {
                        Surface(
                            color = VerifiedGreen,
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.CheckCircle,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(12.dp)
                                )
                                Text(
                                    text = "VERIFIED",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    MedicalAvatar(
                        category = category,
                        gender = "Male",
                        size = 58
                    )

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = fullName.ifBlank { "Full Name" },
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            text = "$qualification • $specialization",
                            fontSize = 13.sp,
                            color = Color(0xFFE8DEF8),
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            text = "Reg No: ${registrationNumber.ifBlank { "Pending Verification" }}",
                            fontSize = 11.sp,
                            color = Color.White.copy(alpha = 0.8f)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(Color.White.copy(alpha = 0.15f))
                )

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text("Category", fontSize = 10.sp, color = Color.White.copy(alpha = 0.6f))
                        Text(category, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = Color.White)
                    }
                    Column {
                        Text("Experience", fontSize = 10.sp, color = Color.White.copy(alpha = 0.6f))
                        Text(experience, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = Color.White)
                    }
                    Column {
                        Text("Location", fontSize = 10.sp, color = Color.White.copy(alpha = 0.6f))
                        Text(cityDistrict, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = Color.White)
                    }
                    Column {
                        Text("Availability", fontSize = 10.sp, color = Color.White.copy(alpha = 0.6f))
                        Text(availability.take(12), fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFFD0BCFF))
                    }
                }
            }
        }
    }
}
