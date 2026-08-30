package com.example.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface JobSeekerDao {
    @Query("SELECT * FROM job_seekers ORDER BY id DESC")
    fun getAllProfiles(): Flow<List<JobSeekerProfile>>

    @Query("SELECT * FROM job_seekers WHERE category = :category ORDER BY id DESC")
    fun getProfilesByCategory(category: String): Flow<List<JobSeekerProfile>>

    @Query("SELECT * FROM job_seekers WHERE id = :id")
    fun getProfileById(id: Int): Flow<JobSeekerProfile?>

    @Query("SELECT * FROM job_seekers WHERE fullName LIKE '%' || :query || '%' OR specialization LIKE '%' || :query || '%' OR qualification LIKE '%' || :query || '%' OR cityDistrict LIKE '%' || :query || '%' ORDER BY id DESC")
    fun searchProfiles(query: String): Flow<List<JobSeekerProfile>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProfile(profile: JobSeekerProfile): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(profiles: List<JobSeekerProfile>)

    @Update
    suspend fun updateProfile(profile: JobSeekerProfile)

    @Delete
    suspend fun deleteProfile(profile: JobSeekerProfile)

    @Query("SELECT COUNT(*) FROM job_seekers")
    suspend fun getCount(): Int
}
