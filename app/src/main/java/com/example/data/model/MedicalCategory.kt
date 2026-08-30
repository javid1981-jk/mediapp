package com.example.data.model

enum class MedicalCategoryType(
    val englishName: String,
    val gujaratiName: String,
    val defaultIconName: String,
    val qualifications: List<String>,
    val specializations: List<String>,
    val councilName: String
) {
    DOCTORS(
        englishName = "Doctors",
        gujaratiName = "ડોક્ટર્સ",
        defaultIconName = "doctor",
        qualifications = listOf(
            "MBBS", "MD", "MS", "BDS", "MDS", "BHMS", "BAMS", "DNB", "DM", "MCh", "DGO", "CPS"
        ),
        specializations = listOf(
            "General Physician", "Pediatrician", "Gynecologist", "Surgeon",
            "Cardiologist", "Orthopedic", "Dermatologist", "Radiologist",
            "Anesthetist", "Psychiatrist", "Neurologist", "Oncologist",
            "ENT Specialist", "Ophthalmologist", "Pathologist", "Emergency Medicine",
            "Nephrologist", "Pulmonologist", "Gastroenterologist"
        ),
        councilName = "Medical Council (MCI / GDC / State Council)"
    ),
    NURSING(
        englishName = "Nursing",
        gujaratiName = "નર્સિંગ",
        defaultIconName = "nursing",
        qualifications = listOf(
            "ANM", "GNM", "B.Sc Nursing", "M.Sc Nursing", "Post Basic B.Sc", "Nursing Assistant", "Diploma in Critical Care Nursing"
        ),
        specializations = listOf(
            "Staff Nurse", "ICU Nurse", "OT Nurse", "Pediatric Nurse",
            "Emergency Nurse", "Nursing Assistant", "NICU Nurse", "Ward Nurse",
            "Dialysis Nurse", "Infection Control Nurse", "Cardiac Care Nurse", "Community Health Nurse"
        ),
        councilName = "Nursing Council (GNC / INC)"
    ),
    PHARMACY(
        englishName = "Pharmacy",
        gujaratiName = "ફાર્મસી",
        defaultIconName = "pharmacy",
        qualifications = listOf(
            "D.Pharm", "B.Pharm", "M.Pharm", "Pharm.D", "Ph.D in Pharmacy"
        ),
        specializations = listOf(
            "Hospital Pharmacist", "Clinical Pharmacist", "Retail Pharmacist / Chemist",
            "Quality Assurance (QA)", "Quality Control (QC)", "Regulatory Affairs",
            "Medical Representative", "Industrial Production Pharmacist", "Formulation & R&D"
        ),
        councilName = "Pharmacy Council (GSPC / PCI)"
    ),
    PARAMEDICAL(
        englishName = "Paramedical",
        gujaratiName = "પેરામેડિકલ",
        defaultIconName = "paramedical",
        qualifications = listOf(
            "BMLT", "DMLT", "BPT (Physiotherapy)", "MPT", "B.Sc Optometry",
            "Diploma in OT Technology", "Diploma in Dialysis Technology",
            "Diploma in Radiology & Imaging", "Diploma in ECG Technology",
            "Diploma in Medical Assistant", "Diploma in Anesthesia Tech"
        ),
        specializations = listOf(
            "Lab Technician", "X-Ray Technician", "Radiology Technician",
            "Operation Theatre Technician", "Dialysis Technician", "ECG Technician",
            "Physiotherapist", "Optometrist", "Medical Assistant", "CT/MRI Technician",
            "Phlebotomist", "Dental Assistant", "Audiologist & Speech Therapist"
        ),
        councilName = "Paramedical Board / Allied Healthcare Council"
    );

    companion object {
        fun fromString(name: String): MedicalCategoryType {
            return entries.find { 
                it.englishName.equals(name, ignoreCase = true) || 
                it.name.equals(name, ignoreCase = true) 
            } ?: DOCTORS
        }
    }
}

object MedicalDataConstants {
    val CITIES_DISTRICTS = listOf(
        "Ahmedabad", "Surat", "Vadodara", "Rajkot", "Bhavnagar",
        "Jamnagar", "Gandhinagar", "Anand", "Mehsana", "Junagadh",
        "Bharuch", "Navsari", "Valsad", "Kutch / Bhuj", "Morbi",
        "Surendranagar", "Patan", "Banaskantha (Palanpur)", "Sabarkantha (Himmatnagar)",
        "Amreli", "Porbandar", "Panchmahal (Godhra)", "Dahod", "Narmada",
        "Mumbai", "Pune", "Delhi NCR", "Bengaluru", "Hyderabad", "Anywhere in Gujarat", "Anywhere in India"
    )

    val EXPERIENCES = listOf(
        "Fresher (< 1 Year)",
        "1 - 2 Years",
        "2 - 4 Years",
        "4 - 7 Years",
        "7 - 10 Years",
        "10+ Years"
    )

    val AVAILABILITY_OPTIONS = listOf(
        "Immediate Joining",
        "15 Days Notice",
        "1 Month Notice",
        "2 Months Notice",
        "Part-Time / Shift Basis",
        "Locum / On-Call Consultant"
    )

    val GENDERS = listOf("Male", "Female", "Other")

    val VERIFICATION_STATUSES = listOf(
        "Council Verified",
        "Documents Uploaded & Under Review",
        "Verification Pending",
        "Senior Professional Verified"
    )
}
