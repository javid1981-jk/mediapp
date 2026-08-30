package com.example.data.model

data class HospitalAd(
    val id: String,
    val hospitalName: String,
    val hospitalNameGu: String,
    val headline: String,
    val headlineGu: String,
    val badge: String,
    val badgeGu: String,
    val location: String,
    val walkInDate: String,
    val salaryOrPerks: String,
    val contactPhone: String,
    val contactEmail: String,
    val bannerGradientStart: Long = 0xFF6366F1,
    val bannerGradientEnd: Long = 0xFF4338CA,
    val openPositions: List<String> = emptyList(),
    val highlights: List<String> = emptyList(),
    val description: String = "",
    val isWalkIn: Boolean = false,
    val isVerifiedHospital: Boolean = true
)

object SampleHospitalAds {
    val list = listOf(
        HospitalAd(
            id = "ad_zydus_01",
            hospitalName = "Zydus Hospitals & Research Centre",
            hospitalNameGu = "ઝાયડસ હોસ્પિટલ્સ અને રિસર્ચ સેન્ટર",
            headline = "Mega Walk-In Drive for ICU Doctors & OT Staff",
            headlineGu = "ICU ડૉક્ટર્સ અને OT સ્ટાફ માટે મેગા વૉક-ઇન ડ્રાઇવ",
            badge = "WALK-IN DRIVE",
            badgeGu = "વૉક-ઇન ડ્રાઇવ",
            location = "S.G. Highway, Ahmedabad",
            walkInDate = "Mon - Sat (10:00 AM - 5:00 PM)",
            salaryOrPerks = "₹80,000 - ₹2,20,000 + Accommodation",
            contactPhone = "+91 99090 11223",
            contactEmail = "careers.ahmedabad@zydushospitals.com",
            bannerGradientStart = 0xFF6366F1, // Sleek Indigo
            bannerGradientEnd = 0xFF3730A3,
            openPositions = listOf(
                "Critical Care Intensivists (MD/DNB)",
                "OT & ICU Staff Nurses (B.Sc/GNM)",
                "Clinical Pharmacists (Pharm.D/M.Pharm)",
                "CT/MRI Technicians"
            ),
            highlights = listOf(
                "NABH & NABL Accredited",
                "Instant Spot Offer Letters",
                "Subsidized Hostel & Transport",
                "PF + Medical Insurance"
            ),
            description = "Zydus Hospitals Ahmedabad is inviting qualified healthcare professionals for our expanded 550-bed super-specialty wing. Freshers & experienced staff are welcome with spot screening.",
            isWalkIn = true
        ),
        HospitalAd(
            id = "ad_sterling_02",
            hospitalName = "Sterling Multi-Specialty Hospital",
            hospitalNameGu = "સ્ટર્લિંગ મલ્ટી-સ્પેશિયાલિટી હોસ્પિટલ",
            headline = "Urgent Requirement for Staff Nurses & Ward Doctors",
            headlineGu = "સ્ટાફ નર્સ અને વોર્ડ ડૉક્ટર્સ માટે તાત્કાલિક ભરતી",
            badge = "URGENT HIRING",
            badgeGu = "તાત્કાલિક ભરતી",
            location = "Race Course Road, Rajkot & Vadodara",
            walkInDate = "Immediate Joining / Daily Screening",
            salaryOrPerks = "₹45,000 - ₹1,40,000 + Performance Incentive",
            contactPhone = "+91 98251 44556",
            contactEmail = "hr.recruitment@sterlinghospitals.com",
            bannerGradientStart = 0xFF0D9488, // Teal Emerald
            bannerGradientEnd = 0xFF042F2E,
            openPositions = listOf(
                "RMO / Ward Doctors (MBBS/BAMS/BHMS)",
                "Emergency Care Nurses (GNM/B.Sc)",
                "Infection Control Nurses",
                "Dialysis Technicians"
            ),
            highlights = listOf(
                "Attractive Shift Allowance",
                "CME Training Included",
                "Friendly Work Culture",
                "Immediate Joining Bonus"
            ),
            description = "Sterling Hospitals is hiring dynamic medical professionals across Saurashtra & Central Gujarat branches. Apply online or visit HR department directly.",
            isWalkIn = false
        ),
        HospitalAd(
            id = "ad_kiran_03",
            hospitalName = "Kiran Super Multi-Specialty Hospital",
            hospitalNameGu = "કિરણ સુપર મલ્ટી-સ્પેશિયાલિટી હોસ્પિટલ",
            headline = "Super-Specialist Consultants & Pharmacy In-Charge",
            headlineGu = "સુપર-સ્પેશિયાલિસ્ટ કન્સલ્ટન્ટ્સ અને ફાર્મસી ઇન-ચાર્જ",
            badge = "FEATURED HOSPITAL",
            badgeGu = "સ્પેશિયલ જાહેરાત",
            location = "Katargam, Surat",
            walkInDate = "Open for All Days (9 AM - 6 PM)",
            salaryOrPerks = "₹1,20,000 - ₹3,50,000 Negotiable",
            contactPhone = "+91 94280 88990",
            contactEmail = "hr@kiranhospital.com",
            bannerGradientStart = 0xFF7C3AED, // Sleek Purple
            bannerGradientEnd = 0xFF4C1D95,
            openPositions = listOf(
                "Cardiologists & Neurologists (DM/MCh)",
                "Senior Hospital Pharmacists (B.Pharm/M.Pharm)",
                "Lab Quality Managers (DMLT/M.Sc)",
                "Cath Lab Technicians"
            ),
            highlights = listOf(
                "Gujarat's Largest Charitable Multi-Specialty",
                "Ultra-Modern Medical Equipment",
                "Quarters Available in Campus",
                "Free Family Healthcare Coverage"
            ),
            description = "Kiran Hospital Surat invites senior doctors, pharmacists, and allied paramedical staff to join our 1000+ bed premier hospital community.",
            isWalkIn = true
        ),
        HospitalAd(
            id = "ad_apollo_04",
            hospitalName = "Apollo Hospitals International",
            hospitalNameGu = "એપોલો હોસ્પિટલ્સ ઇન્ટરનેશનલ",
            headline = "Special Hiring Drive for Operation Theatre & Cath Lab",
            headlineGu = "ઓપરેશન થિયેટર અને કેથ લેબ માટે વિશેષ ભરતી ડ્રાઇવ",
            badge = "TOP RECRUITER",
            badgeGu = "ટોપ હોસ્પિટલ",
            location = "Gandhinagar / Ahmedabad Airport Road",
            walkInDate = "Direct Walk-in 1st - 10th This Month",
            salaryOrPerks = "Industry Best Standard + Perks",
            contactPhone = "+91 79667 01800",
            contactEmail = "hr_ahmedabad@apollohospitals.com",
            bannerGradientStart = 0xFFE11D48, // Crimson Rose
            bannerGradientEnd = 0xFF881337,
            openPositions = listOf(
                "Anesthetists (MD/DA/DNB)",
                "OT Scrub & Circulation Nurses",
                "Perfusionists & Cathlab Techs",
                "Physiotherapists (BPT/MPT)"
            ),
            highlights = listOf(
                "Global Apollo Network Recognition",
                "Fast-track Career Growth",
                "Gratuity & Mediclaim",
                "Continuous Professional Development"
            ),
            description = "Join India's trusted healthcare brand. Apollo Hospitals Gandhinagar is actively recruiting dedicated doctors, nursing leaders, and skilled technicians.",
            isWalkIn = true
        )
    )
}
