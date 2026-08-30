package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(entities = [JobSeekerProfile::class, JobListing::class], version = 2, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun jobSeekerDao(): JobSeekerDao
    abstract fun jobListingDao(): JobListingDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context, scope: CoroutineScope): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "medireg_database"
                )
                .fallbackToDestructiveMigration()
                .addCallback(DatabaseCallback(scope))
                .build()
                INSTANCE = instance
                instance
            }
        }

        private class DatabaseCallback(
            private val scope: CoroutineScope
        ) : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                INSTANCE?.let { database ->
                    scope.launch(Dispatchers.IO) {
                        populateInitialProfiles(database.jobSeekerDao())
                        populateInitialJobListings(database.jobListingDao())
                    }
                }
            }
        }

        suspend fun populateInitialProfiles(dao: JobSeekerDao) {
            val sampleProfiles = listOf(
                JobSeekerProfile(
                    id = 1,
                    fullName = "Dr. Aarav K. Patel",
                    mobileNumber = "+91 98250 12345",
                    email = "dr.aaravpatel@medimail.com",
                    dateOfBirth = "14/05/1988",
                    gender = "Male",
                    cityDistrict = "Ahmedabad",
                    category = "Doctors",
                    qualification = "MD, MBBS",
                    specialization = "Cardiologist",
                    experience = "7 - 10 Years",
                    currentSalary = "₹ 1,80,000 / month",
                    expectedSalary = "₹ 2,40,000 / month",
                    preferredLocation = "Ahmedabad, Gandhinagar",
                    resumeFileName = "Dr_Aarav_Patel_Curriculum_Vitae.pdf",
                    resumeFileSize = "2.1 MB",
                    photoUri = "avatar_doctor_male",
                    certificates = "Gujarat Medical Council (GMC-49201);MD Cardiology Gold Medalist Certificate;BLS / ACLS Emergency Certification",
                    registrationNumber = "GMC-G-49201",
                    availability = "15 Days Notice",
                    isVerified = true,
                    verificationStatus = "Council Verified",
                    verificationBadge = "Senior Specialist",
                    aboutBio = "Interventional Cardiologist with 8+ years experience in CCU management, 2D ECHO, coronary angiography, and inpatient cardiac care."
                ),
                JobSeekerProfile(
                    id = 2,
                    fullName = "Priya N. Shah",
                    mobileNumber = "+91 97240 67890",
                    email = "priyashah.icu@nursemail.in",
                    dateOfBirth = "22/11/1995",
                    gender = "Female",
                    cityDistrict = "Surat",
                    category = "Nursing",
                    qualification = "B.Sc Nursing",
                    specialization = "ICU Nurse",
                    experience = "4 - 7 Years",
                    currentSalary = "₹ 42,000 / month",
                    expectedSalary = "₹ 55,000 / month",
                    preferredLocation = "Surat, Vadodara, Navsari",
                    resumeFileName = "Priya_Shah_Nursing_Resume.pdf",
                    resumeFileSize = "1.2 MB",
                    photoUri = "avatar_nurse_female",
                    certificates = "Gujarat Nursing Council Registration (GNC-88214);Critical Care Nursing Certificate (CCRN);Infusion & Infection Control Protocol Certified",
                    registrationNumber = "GNC-RN-88214",
                    availability = "Immediate Joining",
                    isVerified = true,
                    verificationStatus = "Council Verified",
                    verificationBadge = "Verified Pro",
                    aboutBio = "Dedicated Critical Care / ICU Nurse with extensive expertise in ventilator patient monitoring, post-op cardiac care, and medication administration."
                ),
                JobSeekerProfile(
                    id = 3,
                    fullName = "Nilesh R. Mehta",
                    mobileNumber = "+91 94280 54321",
                    email = "nilesh.pharm@apothecary.org",
                    dateOfBirth = "08/03/1992",
                    gender = "Male",
                    cityDistrict = "Vadodara",
                    category = "Pharmacy",
                    qualification = "M.Pharm, B.Pharm",
                    specialization = "Hospital Pharmacist",
                    experience = "4 - 7 Years",
                    currentSalary = "₹ 48,000 / month",
                    expectedSalary = "₹ 62,000 / month",
                    preferredLocation = "Vadodara, Anand, Ahmedabad",
                    resumeFileName = "Nilesh_Mehta_Hospital_Pharmacy_CV.pdf",
                    resumeFileSize = "1.6 MB",
                    photoUri = "avatar_pharmacist_male",
                    certificates = "Gujarat State Pharmacy Council Registered (GSPC-71049);Hospital Formulary & NABH Compliance Certificate;Clinical Drug Interaction Certified",
                    registrationNumber = "GSPC-Reg-71049",
                    availability = "1 Month Notice",
                    isVerified = true,
                    verificationStatus = "Council Verified",
                    verificationBadge = "Verified Pro",
                    aboutBio = "Experienced Hospital Pharmacist skilled in IPD/OPD dispensing, automated inventory control, narcotic drug handling, and clinical audit."
                ),
                JobSeekerProfile(
                    id = 4,
                    fullName = "Sneha M. Dave",
                    mobileNumber = "+91 98980 11223",
                    email = "sneha.physio@paramedcare.in",
                    dateOfBirth = "19/07/1996",
                    gender = "Female",
                    cityDistrict = "Rajkot",
                    category = "Paramedical",
                    qualification = "BPT (Physiotherapy)",
                    specialization = "Physiotherapist",
                    experience = "2 - 4 Years",
                    currentSalary = "₹ 35,000 / month",
                    expectedSalary = "₹ 45,000 / month",
                    preferredLocation = "Rajkot, Jamnagar, Bhavnagar",
                    resumeFileName = "Sneha_Dave_Physiotherapy_Profile.pdf",
                    resumeFileSize = "980 KB",
                    photoUri = "avatar_paramedic_female",
                    certificates = "Gujarat State Council for Physiotherapy (GSCP-3490);Orthopedic Post-Op Rehabilitation Certified;Ergonomics & Sports Injury Specialist",
                    registrationNumber = "GSCP-PT-3490",
                    availability = "Immediate Joining",
                    isVerified = true,
                    verificationStatus = "Council Verified",
                    verificationBadge = "Verified Pro",
                    aboutBio = "Certified Physiotherapist specializing in neuro-rehabilitation, geriatric mobility restoration, and orthopedic post-surgical recovery."
                ),
                JobSeekerProfile(
                    id = 5,
                    fullName = "Dr. Hitesh V. Joshi",
                    mobileNumber = "+91 94260 88990",
                    email = "dr.hiteshjoshi@medicare.com",
                    dateOfBirth = "30/01/1985",
                    gender = "Male",
                    cityDistrict = "Bhavnagar",
                    category = "Doctors",
                    qualification = "MS, MBBS",
                    specialization = "Surgeon",
                    experience = "10+ Years",
                    currentSalary = "₹ 2,20,000 / month",
                    expectedSalary = "₹ 3,00,000 / month",
                    preferredLocation = "Bhavnagar, Ahmedabad, Surat",
                    resumeFileName = "Dr_Hitesh_Surgical_Resume.pdf",
                    resumeFileSize = "2.4 MB",
                    photoUri = "avatar_doctor_male",
                    certificates = "Medical Council of India Registration (MCI-18490);Fellowship in Minimal Access Surgery (FMAS);Laparoscopy Specialist Board",
                    registrationNumber = "MCI-18490-GUJ",
                    availability = "1 Month Notice",
                    isVerified = true,
                    verificationStatus = "Council Verified",
                    verificationBadge = "Senior Specialist",
                    aboutBio = "Senior General & Laparoscopic Surgeon with 12+ years of surgical practice in trauma, gastrointestinal, and endoscopic interventions."
                ),
                JobSeekerProfile(
                    id = 6,
                    fullName = "Rakesh K. Parmar",
                    mobileNumber = "+91 99090 44556",
                    email = "rakesh.labtech@pathocare.com",
                    dateOfBirth = "05/09/1994",
                    gender = "Male",
                    cityDistrict = "Gandhinagar",
                    category = "Paramedical",
                    qualification = "DMLT, BMLT",
                    specialization = "Lab Technician",
                    experience = "4 - 7 Years",
                    currentSalary = "₹ 28,000 / month",
                    expectedSalary = "₹ 38,000 / month",
                    preferredLocation = "Gandhinagar, Ahmedabad, Mehsana",
                    resumeFileName = "Rakesh_Parmar_DMLT_Resume.pdf",
                    resumeFileSize = "1.1 MB",
                    photoUri = "avatar_paramedic_male",
                    certificates = "Paramedical Board Certificate (PB-6721);Automated Biochemistry & Hematology Analyzer Specialist;NABL Quality Control Protocol",
                    registrationNumber = "PB-GUJ-6721",
                    availability = "15 Days Notice",
                    isVerified = true,
                    verificationStatus = "Council Verified",
                    verificationBadge = "Verified Pro",
                    aboutBio = "Skilled Medical Laboratory Technologist experienced with automated blood analyzers, ELISA, RT-PCR, and clinical histology."
                )
            )
            dao.insertAll(sampleProfiles)
        }

        suspend fun populateInitialJobListings(dao: JobListingDao) {
            val sampleJobs = listOf(
                JobListing(
                    id = 1,
                    jobTitle = "Consultant Interventional Cardiologist",
                    hospitalName = "Zydus Hospitals & Heart Institute",
                    hospitalType = "Super Speciality Tertiary Care Hospital",
                    category = "Doctors",
                    specialization = "Cardiology",
                    qualification = "DM / DNB / MD (Cardiology)",
                    experienceRequired = "3 - 7 Years",
                    salaryRange = "₹ 2,20,000 - ₹ 3,20,000 / mo",
                    cityDistrict = "Ahmedabad",
                    jobType = "Full-Time",
                    shiftTiming = "Morning OPD & Cath Lab On-Call",
                    openingsCount = 2,
                    description = "Looking for an experienced Interventional Cardiologist to manage active Cath Lab interventions, angiography, angioplasty, and oversee Coronary Care Unit (CCU) patients.",
                    keyResponsibilities = "Perform coronary angioplasties and angiographies;Lead CCU rounds and critical patient evaluations;Conduct outpatient cardiology clinic;Participate in emergency acute coronary care protocols",
                    requirements = "Registered with Gujarat Medical Council (GMC);Post-doctoral DM/DNB in Cardiology;Demonstrated clinical proficiency in interventional cardiac procedures",
                    perksAndBenefits = "Hospital accommodation provided;Comprehensive family health insurance;Annual academic conference grants;Incentive share on procedural volume",
                    contactEmail = "careers@zydushospitals.com",
                    contactPhone = "+91 79 6619 0200",
                    isUrgent = true,
                    isVerifiedHospital = true,
                    isSaved = true,
                    savedAt = System.currentTimeMillis() - 3600000,
                    postedDate = "1 day ago",
                    deadlineDate = "15 Oct 2026"
                ),
                JobListing(
                    id = 2,
                    jobTitle = "Critical Care & ICU Staff Nurse",
                    hospitalName = "Apollo Hospitals International",
                    hospitalType = "JCI & NABH Accredited Multi-Speciality",
                    category = "Nursing",
                    specialization = "ICU Nurse",
                    qualification = "B.Sc Nursing / GNM / M.Sc Nursing",
                    experienceRequired = "2 - 5 Years",
                    salaryRange = "₹ 45,000 - ₹ 62,000 / mo",
                    cityDistrict = "Gandhinagar",
                    jobType = "Full-Time",
                    shiftTiming = "Rotational 8-Hour Shifts",
                    openingsCount = 6,
                    description = "Urgent opening for registered ICU nurses with dedicated experience in monitoring ventilated patients, hemodynamic lines, arterial blood gas sampling, and continuous patient care in medical/surgical ICUs.",
                    keyResponsibilities = "Ventilator patient management & tracheostomy care;Central line, arterial line dressing and drug infusions;Continuous vital tracking and emergency code blue response;Coordination with intensivists and medical officers",
                    requirements = "Valid GNC (Gujarat Nursing Council) registration;BLS / ACLS certification preferred;Minimum 2 years ICU/CCU experience",
                    perksAndBenefits = "Free transportation from Ahmedabad/Gandhinagar;Subsidized hospital cafeteria meals;Night shift allowances;PF, Gratuity, and Medical coverage",
                    contactEmail = "nursing.hr@apolloahd.com",
                    contactPhone = "+91 79 6670 1800",
                    isUrgent = true,
                    isVerifiedHospital = true,
                    isSaved = true,
                    savedAt = System.currentTimeMillis() - 7200000,
                    postedDate = "Today",
                    deadlineDate = "30 Oct 2026"
                ),
                JobListing(
                    id = 3,
                    jobTitle = "Chief Hospital & Clinical Pharmacist",
                    hospitalName = "Marengo CIMS Hospital",
                    hospitalType = "Multi-Super Speciality Hospital",
                    category = "Pharmacy",
                    specialization = "Hospital Pharmacist",
                    qualification = "Pharm.D / M.Pharm / B.Pharm",
                    experienceRequired = "3 - 6 Years",
                    salaryRange = "₹ 52,000 - ₹ 70,000 / mo",
                    cityDistrict = "Ahmedabad",
                    jobType = "Full-Time",
                    shiftTiming = "Day / Evening Rotational",
                    openingsCount = 3,
                    description = "Responsible for in-patient pharmacy dispensations, chemotherapy drug preparations, medication error audit, narcotic register maintenance, and NABH compliance.",
                    keyResponsibilities = "Audit inpatient prescription orders for drug interactions;Oversee automated medication dispensing and sterile drug preparation;Manage high-alert medicine protocols and cold-chain integrity;Coordinate clinical pharmacy ward rounds with doctors",
                    requirements = "Registered with Gujarat State Pharmacy Council (GSPC);Good knowledge of Hospital Information Systems (HIS);Experience in NABH pharmacy audits",
                    perksAndBenefits = "Medical coverage for self and dependents;Performance linked bonuses;Continuous professional development workshops",
                    contactEmail = "recruitment@cims.org",
                    contactPhone = "+91 98250 82666",
                    isUrgent = false,
                    isVerifiedHospital = true,
                    isSaved = false,
                    savedAt = null,
                    postedDate = "3 days ago",
                    deadlineDate = "25 Oct 2026"
                ),
                JobListing(
                    id = 4,
                    jobTitle = "Consultant Neuro & Ortho Physiotherapist",
                    hospitalName = "Sterling Hospitals",
                    hospitalType = "Super Speciality Hospital Chain",
                    category = "Paramedical",
                    specialization = "Physiotherapist",
                    qualification = "BPT / MPT (Neurology / Orthopedics)",
                    experienceRequired = "2 - 5 Years",
                    salaryRange = "₹ 40,000 - ₹ 58,000 / mo",
                    cityDistrict = "Vadodara",
                    jobType = "Full-Time",
                    shiftTiming = "Morning & Evening OPD",
                    openingsCount = 2,
                    description = "Seeking a compassionate Physiotherapist skilled in post-stroke neuro rehabilitation, joint replacement post-operative physiotherapy, and geriatric physical rehabilitation.",
                    keyResponsibilities = "Formulate patient-tailored physical therapy recovery plans;Perform manual therapy, electrotherapy, and hydrotherapy sessions;Document daily mobility progress scores for in-patients;Educate patients and caretakers on home exercise regimens",
                    requirements = "Gujarat State Council for Physiotherapy (GSCP) registration;Experience in hospital ICU / inpatient mobility restoration;Strong communication and empathy skills",
                    perksAndBenefits = "OPD revenue bonus incentives;Annual paid leave and health checkups;Subsidized OPD treatments for family members",
                    contactEmail = "careers.vadodara@sterlinghospitals.com",
                    contactPhone = "+91 265 233 7777",
                    isUrgent = false,
                    isVerifiedHospital = true,
                    isSaved = false,
                    savedAt = null,
                    postedDate = "4 days ago",
                    deadlineDate = "20 Oct 2026"
                ),
                JobListing(
                    id = 5,
                    jobTitle = "Consultant General & Laparoscopic Surgeon",
                    hospitalName = "Kiran Multi Super Speciality Hospital",
                    hospitalType = "Tertiary Care Charitable Super Speciality",
                    category = "Doctors",
                    specialization = "Surgeon",
                    qualification = "MS (General Surgery) / DNB / FMAS",
                    experienceRequired = "4 - 8 Years",
                    salaryRange = "₹ 1,90,000 - ₹ 2,75,000 / mo",
                    cityDistrict = "Surat",
                    jobType = "Full-Time",
                    shiftTiming = "OPD & Surgical OT Schedule",
                    openingsCount = 2,
                    description = "Opportunity for a skilled General Surgeon proficient in laparoscopic cholecystectomy, appendectomy, hernia repairs, trauma laparotomy, and gastrointestinal surgical interventions.",
                    keyResponsibilities = "Conduct elective and emergency surgical procedures;Lead preoperative evaluation and post-op surgical rounds;Supervise junior residents and surgical fellows;Maintain compliance with international patient safety standards",
                    requirements = "MCI / GMC recognized MS in General Surgery;Fellowship in Minimal Access Surgery (FMAS/FIAGES);At least 4 years independent operative experience",
                    perksAndBenefits = "Furnished campus housing;Academic research support and publishing budget;Comprehensive malpractice insurance coverage",
                    contactEmail = "hr@kiranhospital.com",
                    contactPhone = "+91 261 716 1111",
                    isUrgent = true,
                    isVerifiedHospital = true,
                    isSaved = false,
                    savedAt = null,
                    postedDate = "2 days ago",
                    deadlineDate = "18 Oct 2026"
                ),
                JobListing(
                    id = 6,
                    jobTitle = "Senior MRI & CT Scan Radiographer",
                    hospitalName = "KD Hospital (Kusum Dhirajlal)",
                    hospitalType = "Modern Super Speciality Hospital",
                    category = "Paramedical",
                    specialization = "Radiology Technician",
                    qualification = "B.Sc Medical Imaging / Diploma Radiology Tech",
                    experienceRequired = "3 - 6 Years",
                    salaryRange = "₹ 38,000 - ₹ 52,000 / mo",
                    cityDistrict = "Ahmedabad",
                    jobType = "Full-Time",
                    shiftTiming = "Rotational Shift",
                    openingsCount = 3,
                    description = "Urgent opening for qualified radiographers experienced in 3.0 Tesla MRI, 128-slice CT scan acquisition, contrast injector management, and PACS image transfer protocols.",
                    keyResponsibilities = "Position patients for optimal MRI/CT diagnostic accuracy;Operate high-field MRI scanners and multi-slice CT units safely;Adhere strictly to radiation safety, ALARA, and AERB norms;Coordinate closely with on-duty consultant radiologists",
                    requirements = "Diploma or Degree in Radiography / Medical Imaging Technology;Demonstrated expertise in high-end CT angiography and Neuro MRI;Radiation Safety Officer (RSO) exposure is a plus",
                    perksAndBenefits = "Radiation hazard allowance;Annual radiation health monitoring checkups;PF, Mediclaim, and overtime pay",
                    contactEmail = "jobs@kdhospital.co.in",
                    contactPhone = "+91 79 6677 0000",
                    isUrgent = false,
                    isVerifiedHospital = true,
                    isSaved = false,
                    savedAt = null,
                    postedDate = "5 days ago",
                    deadlineDate = "12 Oct 2026"
                ),
                JobListing(
                    id = 7,
                    jobTitle = "Pediatric & Neonatal Ward Nurse (NICU)",
                    hospitalName = "Apple Children Hospital & Neonatal Centre",
                    hospitalType = "Pediatric Super Speciality Hospital",
                    category = "Nursing",
                    specialization = "NICU Nurse",
                    qualification = "B.Sc Nursing / GNM",
                    experienceRequired = "1 - 4 Years",
                    salaryRange = "₹ 36,000 - ₹ 48,000 / mo",
                    cityDistrict = "Surat",
                    jobType = "Full-Time",
                    shiftTiming = "Morning / Night Rotational",
                    openingsCount = 4,
                    description = "Caring and skilled nurses needed for Level III Neonatal Intensive Care Unit (NICU). Experience in incubator care, phototherapy, CPAP/surfactant administration, and kangaroo mother care.",
                    keyResponsibilities = "Administer micro-dose medications and IV fluid titrations;Care for premature infants and neonates on CPAP/Ventilators;Guide new mothers on lactation and kangaroo mother care;Monitor pediatric vital parameters with extreme care",
                    requirements = "Registered with Gujarat Nursing Council (GNC);Pediatric or neonatal nursing experience;NRP (Neonatal Resuscitation Program) certification preferred",
                    perksAndBenefits = "Overtime incentives;Hostel accommodation available for female staff;Annual performance appraisal increments",
                    contactEmail = "careers@applechildrenhospital.com",
                    contactPhone = "+91 261 247 8888",
                    isUrgent = true,
                    isVerifiedHospital = true,
                    isSaved = false,
                    savedAt = null,
                    postedDate = "3 days ago",
                    deadlineDate = "28 Oct 2026"
                ),
                JobListing(
                    id = 8,
                    jobTitle = "Senior Medical Laboratory Technologist (Pathology & Bio-Chem)",
                    hospitalName = "Dr. Jariwala Pathcare / Metropolis Diagnostic Centre",
                    hospitalType = "NABL Accredited Reference Laboratory",
                    category = "Paramedical",
                    specialization = "Lab Technician",
                    qualification = "BMLT / DMLT / M.Sc Medical Technology",
                    experienceRequired = "3 - 7 Years",
                    salaryRange = "₹ 34,000 - ₹ 46,000 / mo",
                    cityDistrict = "Rajkot",
                    jobType = "Full-Time",
                    shiftTiming = "Morning Shift (8 AM - 4 PM)",
                    openingsCount = 2,
                    description = "Seeking an experienced lab technologist for handling automated clinical biochemistry analyzers (Cobas / Beckman), haematology 5-part differentials, and ELISA immunology runs.",
                    keyResponsibilities = "Perform calibration, internal quality controls (IQC) and daily batch runs;Process blood, urine, and body fluid specimens with standard sterile protocols;Identify abnormal smears and escalate urgent panic values to pathologists;Maintain NABL quality documents and equipment log books",
                    requirements = "Valid Paramedical Board Certificate (PB-GUJ);Expertise in computerized laboratory information management (LIMS);Precision in microscopic peripheral blood examinations",
                    perksAndBenefits = "NABL quality training certifications;Quarterly team productivity bonuses;Full health check package for family",
                    contactEmail = "recruitment.rajkot@pathcare.in",
                    contactPhone = "+91 281 245 6700",
                    isUrgent = false,
                    isVerifiedHospital = true,
                    isSaved = false,
                    savedAt = null,
                    postedDate = "1 week ago",
                    deadlineDate = "10 Oct 2026"
                )
            )
            dao.insertAll(sampleJobs)
        }
    }
}
