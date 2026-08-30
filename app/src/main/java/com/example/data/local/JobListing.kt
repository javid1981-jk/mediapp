package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "job_listings")
data class JobListing(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val jobTitle: String,
    val hospitalName: String,
    val hospitalType: String = "Multi-Speciality Hospital",
    val category: String, // "Doctors", "Nursing", "Pharmacy", "Paramedical"
    val specialization: String,
    val qualification: String,
    val experienceRequired: String,
    val salaryRange: String,
    val cityDistrict: String,
    val jobType: String = "Full-Time", // "Full-Time", "Part-Time", "Locum / Shift", "On-Call"
    val shiftTiming: String = "Morning / Rotational",
    val openingsCount: Int = 1,
    val description: String,
    val keyResponsibilities: String = "", // Semicolon separated
    val requirements: String = "", // Semicolon separated
    val perksAndBenefits: String = "", // Semicolon separated
    val contactEmail: String,
    val contactPhone: String,
    val isUrgent: Boolean = false,
    val isVerifiedHospital: Boolean = true,
    val isSaved: Boolean = false,
    val savedAt: Long? = null,
    val postedDate: String = "Recent",
    val deadlineDate: String = "30 Sep 2026",
    val createdAt: Long = System.currentTimeMillis()
)
