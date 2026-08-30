package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Cake
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Healing
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.Work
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
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.JobSeekerProfile
import com.example.ui.components.CategoryPill
import com.example.ui.components.DigitalMedicalIdCard
import com.example.ui.components.MedicalAvatar
import com.example.ui.components.VerifiedBadgePill
import com.example.ui.theme.VerifiedGreen
import com.example.ui.viewmodel.AppLanguage
import com.example.ui.viewmodel.JobSeekerViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileDetailScreen(
    profile: JobSeekerProfile,
    viewModel: JobSeekerViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val clipboardManager = LocalClipboardManager.current
    val language by viewModel.selectedLanguage.collectAsState()
    val isGujarati = language == AppLanguage.GUJARATI

    var showDeleteConfirm by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (isGujarati) "ઉમેદવાર પ્રોફાઇલ" else "Candidate Profile",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("profile_back_button")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                            val shareText = """
                                👨⚕️ Medical Candidate Profile:
                                Name: ${profile.fullName}
                                Category: ${profile.category} (${profile.qualification} - ${profile.specialization})
                                Council Reg: ${profile.registrationNumber}
                                Experience: ${profile.experience}
                                Location: ${profile.cityDistrict}
                                Expected Salary: ${profile.expectedSalary}
                                Availability: ${profile.availability}
                                Contact: ${profile.mobileNumber} | ${profile.email}
                            """.trimIndent()
                            val sendIntent = Intent().apply {
                                action = Intent.ACTION_SEND
                                putExtra(Intent.EXTRA_TEXT, shareText)
                                type = "text/plain"
                            }
                            context.startActivity(Intent.createChooser(sendIntent, "Share Candidate Profile"))
                        }
                    ) {
                        Icon(Icons.Default.Share, contentDescription = "Share")
                    }

                    IconButton(onClick = { showDeleteConfirm = true }) {
                        Icon(
                            Icons.Default.Delete,
                            contentDescription = "Delete",
                            tint = MaterialTheme.colorScheme.error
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
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Digital Medical ID Card Preview
            DigitalMedicalIdCard(
                fullName = profile.fullName,
                category = profile.category,
                qualification = profile.qualification,
                specialization = profile.specialization,
                registrationNumber = profile.registrationNumber,
                experience = profile.experience,
                cityDistrict = profile.cityDistrict,
                availability = profile.availability,
                isVerified = profile.isVerified
            )

            // Quick Contact Action Bar
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = {
                            val intent = Intent(Intent.ACTION_DIAL).apply {
                                data = Uri.parse("tel:${profile.mobileNumber}")
                            }
                            context.startActivity(intent)
                        },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                    ) {
                        Icon(Icons.Default.Call, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(if (isGujarati) "કૉલ કરો" else "Call", fontSize = 13.sp)
                    }

                    Button(
                        onClick = {
                            val intent = Intent(Intent.ACTION_SENDTO).apply {
                                data = Uri.parse("mailto:${profile.email}")
                                putExtra(Intent.EXTRA_SUBJECT, "Job Opportunity for ${profile.qualification} (${profile.specialization})")
                            }
                            context.startActivity(intent)
                        },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
                    ) {
                        Icon(Icons.Default.Email, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(if (isGujarati) "ઇમેઇલ" else "Email", fontSize = 13.sp)
                    }
                }
            }

            // 18 Core Attributes Checklist
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(
                        text = if (isGujarati) "૧૮ મેડિકલ પ્રોફાઇલ વિગતો" else "18 Medical Profile Attributes",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )

                    ProfileDetailRow(
                        label = if (isGujarati) "1. પૂરું નામ (Full Name)" else "1. Full Name",
                        value = profile.fullName,
                        icon = Icons.Default.Person
                    )

                    ProfileDetailRow(
                        label = if (isGujarati) "2. મોબાઇલ નંબર (Mobile)" else "2. Mobile Number",
                        value = profile.mobileNumber,
                        icon = Icons.Default.Call
                    )

                    ProfileDetailRow(
                        label = if (isGujarati) "3. ઇમેઇલ (Email)" else "3. Email",
                        value = profile.email,
                        icon = Icons.Default.Email
                    )

                    ProfileDetailRow(
                        label = if (isGujarati) "4. જન્મ તારીખ (Date of Birth)" else "4. Date of Birth",
                        value = profile.dateOfBirth,
                        icon = Icons.Default.Cake
                    )

                    ProfileDetailRow(
                        label = if (isGujarati) "5. જાતિ (Gender)" else "5. Gender",
                        value = profile.gender,
                        icon = Icons.Default.Person
                    )

                    ProfileDetailRow(
                        label = if (isGujarati) "6. શહેર / જિલ્લો (City / District)" else "6. City / District",
                        value = profile.cityDistrict,
                        icon = Icons.Default.LocationOn
                    )

                    ProfileDetailRow(
                        label = if (isGujarati) "7. લાયકાત (Qualification)" else "7. Qualification",
                        value = profile.qualification,
                        icon = Icons.Default.Healing
                    )

                    ProfileDetailRow(
                        label = if (isGujarati) "8. સ્પેશ્યલાઇઝેશન (Specialization)" else "8. Specialization",
                        value = profile.specialization,
                        icon = Icons.Default.Healing
                    )

                    ProfileDetailRow(
                        label = if (isGujarati) "9. અનુભવ (Experience)" else "9. Experience",
                        value = profile.experience,
                        icon = Icons.Default.Work
                    )

                    ProfileDetailRow(
                        label = if (isGujarati) "10. હાલનો પગાર (Current Salary)" else "10. Current Salary",
                        value = profile.currentSalary.ifBlank { "Not Disclosed" },
                        icon = Icons.Default.Payments
                    )

                    ProfileDetailRow(
                        label = if (isGujarati) "11. અપેક્ષિત પગાર (Expected Salary)" else "11. Expected Salary",
                        value = profile.expectedSalary,
                        icon = Icons.Default.Payments,
                        highlight = true
                    )

                    ProfileDetailRow(
                        label = if (isGujarati) "12. પસંદગીનું સ્થળ (Preferred Location)" else "12. Preferred Location",
                        value = profile.preferredLocation,
                        icon = Icons.Default.LocationOn
                    )

                    ProfileDetailRow(
                        label = if (isGujarati) "16. કાઉન્સિલ રજીસ્ટ્રેશન નંબર (Reg No)" else "16. Registration Number",
                        value = profile.registrationNumber,
                        icon = Icons.Default.Badge,
                        trailing = {
                            IconButton(
                                onClick = {
                                    clipboardManager.setText(AnnotatedString(profile.registrationNumber))
                                    Toast.makeText(context, "Registration number copied", Toast.LENGTH_SHORT).show()
                                },
                                modifier = Modifier.size(24.dp)
                            ) {
                                Icon(Icons.Default.ContentCopy, contentDescription = "Copy", modifier = Modifier.size(16.dp))
                            }
                        }
                    )

                    ProfileDetailRow(
                        label = if (isGujarati) "17. ઉપલબ્ધતા (Availability)" else "17. Availability",
                        value = profile.availability,
                        icon = Icons.Default.Timer
                    )

                    ProfileDetailRow(
                        label = if (isGujarati) "18. પ્રોફાઇલ વેરિફિકેશન (Verification)" else "18. Profile Verification",
                        value = profile.verificationStatus,
                        icon = Icons.Default.VerifiedUser,
                        trailing = {
                            VerifiedBadgePill(
                                status = if (profile.isVerified) "Verified" else "Review",
                                isVerified = profile.isVerified
                            )
                        }
                    )
                }
            }

            // 13. Resume / CV Attachment Section
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = if (isGujarati) "13. રિઝ્યુમ / સીવી (Resume / CV Upload)" else "13. Resume / CV Attachment",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(
                                    Icons.Default.Description,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(28.dp)
                                )
                                Column {
                                    Text(
                                        text = profile.resumeFileName,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    Text(
                                        text = "${profile.resumeFileSize} • Document Verified",
                                        fontSize = 11.sp,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }

                            Button(
                                onClick = {
                                    Toast.makeText(context, "Opening ${profile.resumeFileName}...", Toast.LENGTH_SHORT).show()
                                },
                                shape = RoundedCornerShape(8.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                            ) {
                                Icon(Icons.Default.Visibility, contentDescription = null, modifier = Modifier.size(14.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(if (isGujarati) "જુઓ" else "View", fontSize = 11.sp)
                            }
                        }
                    }
                }
            }

            // 15. Certificates Upload Section
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = if (isGujarati) "15. સર્ટિફિકેટ્સ (Certificates Upload)" else "15. Uploaded Certificates",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    val certsList = profile.certificates.split(";").filter { it.isNotBlank() }
                    if (certsList.isEmpty()) {
                        Text(
                            text = if (isGujarati) "કોઈ વધારાના સર્ટિફિકેટ્સ અપલોડ થયા નથી" else "No additional certificates uploaded",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    } else {
                        certsList.forEach { cert ->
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
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(
                                        Icons.Default.CheckCircle,
                                        contentDescription = null,
                                        tint = VerifiedGreen,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Text(
                                        text = cert,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Verification Toggle Action
            OutlinedButton(
                onClick = { viewModel.toggleProfileVerification(profile) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.VerifiedUser,
                    contentDescription = null,
                    tint = if (profile.isVerified) VerifiedGreen else MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (profile.isVerified)
                        (if (isGujarati) "વેરિફિકેશન રિવ્યુ મોડમાં મૂકો" else "Set Under Review")
                    else
                        (if (isGujarati) "કાઉન્સિલ વેરિફાઇડ તરીકે મંજૂર કરો" else "Approve as Council Verified"),
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }

    // Delete Confirmation Dialog
    if (showDeleteConfirm) {
        AlertDialog(
            onDismissRequest = { showDeleteConfirm = false },
            title = { Text(if (isGujarati) "પ્રોફાઇલ કાઢી નાખો?" else "Delete Profile?") },
            text = {
                Text(
                    if (isGujarati) "શું તમે ખરેખર ${profile.fullName} ની મેડિકલ પ્રોફાઇલ કાઢી નાખવા માંગો છો?"
                    else "Are you sure you want to delete the profile of ${profile.fullName}?"
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.deleteProfile(profile)
                        showDeleteConfirm = false
                        onBack()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                ) {
                    Text(if (isGujarati) "કાઢી નાખો" else "Delete")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteConfirm = false }) {
                    Text(if (isGujarati) "રદ કરો" else "Cancel")
                }
            }
        )
    }
}

@Composable
fun ProfileDetailRow(
    label: String,
    value: String,
    icon: ImageVector,
    highlight: Boolean = false,
    trailing: @Composable (() -> Unit)? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.weight(1f)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (highlight) VerifiedGreen else MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(16.dp)
            )
            Column {
                Text(
                    text = label,
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = value.ifBlank { "-" },
                    fontSize = 13.sp,
                    fontWeight = if (highlight) FontWeight.Bold else FontWeight.SemiBold,
                    color = if (highlight) VerifiedGreen else MaterialTheme.colorScheme.onSurface
                )
            }
        }

        trailing?.invoke()
    }
}
