package com.example.data.repository

import com.example.data.local.JobListing
import com.example.data.local.JobListingDao
import com.example.data.local.JobSeekerDao
import com.example.data.local.JobSeekerProfile
import kotlinx.coroutines.flow.Flow

class JobSeekerRepository(
    private val profileDao: JobSeekerDao,
    private val jobListingDao: JobListingDao
) {
    // Seeker Profiles
    val allProfiles: Flow<List<JobSeekerProfile>> = profileDao.getAllProfiles()

    fun getProfilesByCategory(category: String): Flow<List<JobSeekerProfile>> =
        profileDao.getProfilesByCategory(category)

    fun getProfileById(id: Int): Flow<JobSeekerProfile?> =
        profileDao.getProfileById(id)

    fun searchProfiles(query: String): Flow<List<JobSeekerProfile>> =
        profileDao.searchProfiles(query)

    suspend fun insertProfile(profile: JobSeekerProfile): Long =
        profileDao.insertProfile(profile)

    suspend fun updateProfile(profile: JobSeekerProfile) =
        profileDao.updateProfile(profile)

    suspend fun deleteProfile(profile: JobSeekerProfile) =
        profileDao.deleteProfile(profile)

    // Job Listings & Saved Jobs
    val allJobs: Flow<List<JobListing>> = jobListingDao.getAllJobs()
    val savedJobs: Flow<List<JobListing>> = jobListingDao.getSavedJobs()
    val savedJobsCount: Flow<Int> = jobListingDao.getSavedJobsCount()

    fun getJobsByCategory(category: String): Flow<List<JobListing>> =
        jobListingDao.getJobsByCategory(category)

    fun getJobById(id: Int): Flow<JobListing?> =
        jobListingDao.getJobById(id)

    fun searchJobs(query: String): Flow<List<JobListing>> =
        jobListingDao.searchJobs(query)

    suspend fun toggleBookmarkJob(id: Int, isCurrentlySaved: Boolean) {
        val newSavedState = !isCurrentlySaved
        val savedTime = if (newSavedState) System.currentTimeMillis() else null
        jobListingDao.updateSavedStatus(id, newSavedState, savedTime)
    }

    suspend fun insertJob(job: JobListing): Long =
        jobListingDao.insertJob(job)

    suspend fun updateJob(job: JobListing) =
        jobListingDao.updateJob(job)

    suspend fun populateSamplesIfNeeded() {
        if (profileDao.getCount() == 0) {
            com.example.data.local.AppDatabase.populateInitialProfiles(profileDao)
        }
        if (jobListingDao.getCount() == 0) {
            com.example.data.local.AppDatabase.populateInitialJobListings(jobListingDao)
        }
    }
}
