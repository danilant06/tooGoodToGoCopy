package com.strider.toogoodtogocopy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.indication
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteDefaults
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import com.strider.toogoodtogocopy.ui.theme.TooGoodToGoCopyTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            TooGoodToGoApp()
        }
    }


    @PreviewScreenSizes
    @Composable
    fun TooGoodToGoApp() {

        var currentDestination by rememberSaveable { mutableStateOf(AppDestinations.HOME) }

// Inside your TooGoodToGoApp composable

        val customItemColors = NavigationSuiteDefaults.itemColors(

            navigationBarItemColors = NavigationBarItemDefaults.colors(
                selectedIconColor = Color(0xFF006A4E), // TGTG Green
                selectedTextColor = Color(0xFF006A4E),
                indicatorColor = Color.Transparent, // This removes the "pill" entirely
                unselectedIconColor = Color.Gray,
                unselectedTextColor = Color.Gray
            )
        )

        val r = ripple( // Use the new ripple() function here
            bounded = true,
            color = Color(0xFF006A4E) // TGTG Green
        )

        val r2 = remember { MutableInteractionSource() };

        NavigationSuiteScaffold(
            navigationSuiteItems = {
                AppDestinations.entries.forEach { destination ->

                    val isSelected = destination == currentDestination
                    item(
                        selected = isSelected,
                        onClick = { currentDestination = destination },
                        icon = {
                            Icon(destination.icon, contentDescription = destination.label)
                        },

                        label = { Text(destination.label) },
                        colors = customItemColors,

                        modifier = Modifier.indication(
                            interactionSource = r2,
                            indication = ripple(
                                bounded = true,
                                color = Color(0xFF006A4E) // TGTG Green

                            )
                        )
                    )
                }
            }
        ) {
        }
    }


    enum class AppDestinations(
        val label: String,
        val icon: ImageVector,
    ) {
        HOME("Home", Icons.Outlined.Home),
        BROWSE("Browse", Icons.Default.Search),
        DELIVERY("Delivery", Icons.Default.DateRange),
        FAVORITES("Favorites", Icons.Default.Favorite),
        PROFILE("Profile", Icons.Default.AccountBox),

    }
}