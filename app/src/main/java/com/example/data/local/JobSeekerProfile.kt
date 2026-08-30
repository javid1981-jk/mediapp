package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "job_seekers")
data class JobSeekerProfile(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val fullName: String,
    val mobileNumber: String,
    val email: String,
    val dateOfBirth: String,
    val gender: String,
    val cityDistrict: String,
    val category: String, // "Doctors", "Nursing", "Pharmacy", "Paramedical"
    val qualification: String, // e.g. "MD", "B.Sc Nursing", "M.Pharm"
    val specialization: String, // e.g. "Cardiologist", "ICU Nurse"
    val experience: String, // e.g. "4 - 7 Years"
    val currentSalary: String, // e.g. "₹ 80,000 / month"
    val expectedSalary: String, // e.g. "₹ 1,20,000 / month"
    val preferredLocation: String, // e.g. "Ahmedabad, Gandhinagar"
    val resumeFileName: String, // e.g. "Dr_Aarav_CV.pdf"
    val resumeFileSize: String, // e.g. "1.4 MB"
    val photoUri: String = "", // URI or avatar identifier like "avatar_doctor_male"
    val certificates: String = "", // Semicolon separated names of certificates uploaded
    val registrationNumber: String, // e.g. "G-48921 / MCI-2018-9921"
    val availability: String, // "Immediate Joining", etc.
    val isVerified: Boolean = true,
    val verificationStatus: String = "Council Verified", // "Council Verified", "Under Review", etc.
    val verificationBadge: String = "Verified Pro",
    val aboutBio: String = "",
    val registeredAt: Long = System.currentTimeMillis()
)
