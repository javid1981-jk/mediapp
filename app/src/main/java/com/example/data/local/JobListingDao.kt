package com.example.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface JobListingDao {
    @Query("SELECT * FROM job_listings ORDER BY isUrgent DESC, id DESC")
    fun getAllJobs(): Flow<List<JobListing>>

    @Query("SELECT * FROM job_listings WHERE isSaved = 1 ORDER BY savedAt DESC, id DESC")
    fun getSavedJobs(): Flow<List<JobListing>>

    @Query("SELECT * FROM job_listings WHERE category = :category ORDER BY isUrgent DESC, id DESC")
    fun getJobsByCategory(category: String): Flow<List<JobListing>>

    @Query("SELECT * FROM job_listings WHERE id = :id")
    fun getJobById(id: Int): Flow<JobListing?>

    @Query("SELECT * FROM job_listings WHERE jobTitle LIKE '%' || :query || '%' OR hospitalName LIKE '%' || :query || '%' OR specialization LIKE '%' || :query || '%' OR cityDistrict LIKE '%' || :query || '%' OR qualification LIKE '%' || :query || '%' ORDER BY id DESC")
    fun searchJobs(query: String): Flow<List<JobListing>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertJob(job: JobListing): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(jobs: List<JobListing>)

    @Update
    suspend fun updateJob(job: JobListing)

    @Delete
    suspend fun deleteJob(job: JobListing)

    @Query("UPDATE job_listings SET isSaved = :isSaved, savedAt = :savedAt WHERE id = :id")
    suspend fun updateSavedStatus(id: Int, isSaved: Boolean, savedAt: Long?)

    @Query("SELECT COUNT(*) FROM job_listings")
    suspend fun getCount(): Int

    @Query("SELECT COUNT(*) FROM job_listings WHERE isSaved = 1")
    fun getSavedJobsCount(): Flow<Int>
}
