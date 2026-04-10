package com.example.noteslist

import android.os.Bundle
import androidx.activity.addCallback
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.fragment.NavHostFragment
import com.example.noteslist.databinding.ActivityMainBinding
import com.example.noteslist.presentation.details.DetailsFragment
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        if (binding.detailContainer != null) {
            val navHostFragment =
                supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
            val navController = navHostFragment.navController

            if (navController.currentDestination?.id == R.id.detailsFragment) {
                val args = navController.currentBackStackEntry?.arguments

                navController.popBackStack()

                supportFragmentManager.beginTransaction()
                    .replace(R.id.detail_container, DetailsFragment::class.java, args)
                    .commit()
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
            if (activeDetail.viewModel.isChanged) {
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
}