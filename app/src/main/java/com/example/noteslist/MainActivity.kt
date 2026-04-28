package com.example.noteslist

import android.os.Bundle
import androidx.activity.addCallback
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.NavHostFragment
import com.example.noteslist.databinding.ActivityMainBinding
import com.example.noteslist.di.AppViewModelProvider
import com.example.noteslist.presentation.details.DetailsFragment
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private val viewModel: MainViewModel by viewModels { AppViewModelProvider.Factory }

    lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setEdgeToEdgeInsets()

        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController

        if (savedInstanceState == null) {
            lifecycleScope.launch {

                val navGraph = navController.navInflater.inflate(R.navigation.nav_graph)
                val startDestination = viewModel.getStartDestination()

                navGraph.setStartDestination(startDestination)
                navController.graph = navGraph

                if (binding.detailContainer != null &&
                    navController.currentDestination?.id == R.id.detailsFragment
                ) {
                    val args = navController.currentBackStackEntry?.arguments

                    navController.popBackStack()

                    supportFragmentManager.beginTransaction()
                        .replace(R.id.detail_container, DetailsFragment::class.java, args)
                        .commit()
                }
            }
        }

        onBackPressedDispatcher.addCallback(this) {
            handleBackNavigation()
        }
    }

    fun handleBackNavigation(onAfterClose: (() -> Unit)? = null) {
        val landDetail = supportFragmentManager.findFragmentById(R.id.detail_container) as? DetailsFragment
        val navHost = supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as? NavHostFragment
        val portraitDetail = navHost?.childFragmentManager?.fragments?.find { it is DetailsFragment } as? DetailsFragment

        val activeDetail = landDetail ?: portraitDetail

        if (activeDetail != null) {
            if (activeDetail.isContentChanged()) {
                showConfirmDialog(
                    title = getString(R.string.dialog_title_close_note),
                    message = getString(R.string.dialog_message_data_loss),
                    onConfirm = { closeDetails(onAfterClose) }
                )
            } else {
                closeDetails(onAfterClose)
            }
        } else {
            if (onAfterClose != null) {
                onAfterClose()
            } else {
                showConfirmDialog(
                    title = getString(R.string.dialog_title_exit_app),
                    message = getString(R.string.dialog_message_exit_app),
                    onConfirm = { finish() }
                )
            }
        }
    }

    fun closeDetails(onAfterClose: (() -> Unit)? = null) {
        val landDetail = supportFragmentManager.findFragmentById(R.id.detail_container)

        if (landDetail != null) {
            supportFragmentManager.beginTransaction()
                .remove(landDetail)
                .commitNow()
            onAfterClose?.invoke()
        } else {
            val navHostFragment = supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
            val navController = navHostFragment.navController

            if (onAfterClose != null) {
                if (navController.currentDestination?.id == R.id.detailsFragment) {
                    navController.popBackStack()
                }
                onAfterClose.invoke()
            } else {
                navController.popBackStack()
            }
        }
    }

    fun showConfirmDialog(title: String, message: String, onConfirm: () -> Unit) {
        MaterialAlertDialogBuilder(this)
            .setTitle(title)
            .setMessage(message)
            .setPositiveButton(getString(R.string.dialog_button_yes)) { _, _ -> onConfirm() }
            .setNegativeButton(getString(R.string.dialog_button_no), null)
            .show()
    }

    private fun setEdgeToEdgeInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}