package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.lifecycleScope
import com.example.data.local.AppDatabase
import com.example.data.repository.JobSeekerRepository
import com.example.ui.screens.AdminPanelScreen
import com.example.ui.screens.CategoryExplorerScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.JobDetailScreen
import com.example.ui.screens.LoginScreen
import com.example.ui.screens.ProfileDetailScreen
import com.example.ui.screens.RegistrationScreen
import com.example.ui.screens.SavedJobsScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.viewmodel.HomeTab
import com.example.ui.viewmodel.JobSeekerViewModel
import com.example.ui.viewmodel.JobSeekerViewModelFactory

class MainActivity : ComponentActivity() {

    private val viewModel: JobSeekerViewModel by viewModels {
        val database = AppDatabase.getDatabase(applicationContext, lifecycleScope)
        val repository = JobSeekerRepository(database.jobSeekerDao(), database.jobListingDao())
        JobSeekerViewModelFactory(repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MediRegApp(viewModel = viewModel)
                }
            }
        }
    }
}

@Composable
fun MediRegApp(viewModel: JobSeekerViewModel) {
    val currentScreen by viewModel.currentScreen.collectAsState()
    val selectedProfile by viewModel.selectedProfile.collectAsState()
    val selectedJob by viewModel.selectedJob.collectAsState()

    // Handle Android system back button
    BackHandler(enabled = currentScreen != "home" && currentScreen != "login") {
        when (currentScreen) {
            "register", "categories", "saved_jobs", "job_detail", "detail", "admin" -> viewModel.navigateTo("home")
            else -> viewModel.navigateTo("home")
        }
    }

    Crossfade(targetState = currentScreen, label = "screen_transition") { screen ->
        when (screen) {
            "login" -> LoginScreen(
                viewModel = viewModel,
                onLoginSuccess = {
                    viewModel.navigateTo("home")
                }
            )

            "home" -> HomeScreen(
                viewModel = viewModel,
                onNavigateToRegister = { category ->
                    viewModel.startNewRegistration(category)
                },
                onNavigateToDetail = { profile ->
                    viewModel.selectProfile(profile)
                },
                onNavigateToJobDetail = { job ->
                    viewModel.selectJob(job)
                },
                onNavigateToSavedJobs = {
                    viewModel.navigateTo("saved_jobs")
                },
                onNavigateToCategories = {
                    viewModel.navigateTo("categories")
                }
            )

            "saved_jobs" -> SavedJobsScreen(
                viewModel = viewModel,
                onBack = { viewModel.navigateTo("home") },
                onNavigateToJobDetail = { job ->
                    viewModel.selectJob(job)
                },
                onExploreJobs = {
                    viewModel.setActiveTab(HomeTab.VACANCIES)
                    viewModel.navigateTo("home")
                }
            )

            "job_detail" -> {
                selectedJob?.let { job ->
                    JobDetailScreen(
                        job = job,
                        viewModel = viewModel,
                        onBack = { viewModel.navigateTo("home") }
                    )
                } ?: run {
                    viewModel.navigateTo("home")
                }
            }

            "register" -> RegistrationScreen(
                viewModel = viewModel,
                onBack = { viewModel.navigateTo("home") },
                onSuccess = { profile ->
                    viewModel.selectProfile(profile)
                }
            )

            "categories" -> CategoryExplorerScreen(
                viewModel = viewModel,
                onBack = { viewModel.navigateTo("home") },
                onSelectCategoryFilter = { categoryName ->
                    viewModel.setCategoryFilter(categoryName)
                    viewModel.navigateTo("home")
                },
                onRegisterCategory = { cat ->
                    viewModel.startNewRegistration(cat)
                }
            )

            "detail" -> {
                selectedProfile?.let { profile ->
                    ProfileDetailScreen(
                        profile = profile,
                        viewModel = viewModel,
                        onBack = { viewModel.navigateTo("home") }
                    )
                } ?: run {
                    viewModel.navigateTo("home")
                }
            }

            "admin" -> AdminPanelScreen(
                viewModel = viewModel,
                onBack = { viewModel.navigateTo("home") }
            )
        }
    }
}
