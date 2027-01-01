package com.mmdpuff.clyro.ui.components.appbar

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mmdpuff.clyro.R
import com.mmdpuff.clyro.ui.theme.ClyroTheme

@Composable
fun ClyroTopAppBar(
    modifier: Modifier = Modifier,
    onSearchClick: () -> Unit = {},
    onSettingClick: () -> Unit = {}
) {
    TopAppBar(
        navigationIcon = {
            Icon(
                painter = painterResource(id = R.drawable.appicons), contentDescription = null,
                Modifier.size(30.dp).background(MaterialTheme.colorScheme.primaryContainer,
                    MaterialTheme.shapes.small).padding(7.dp)
            )
        },
        title = { Text("Clyro") },
        modifier = modifier,
        actions = {
            IconButton(
                onClick = onSearchClick, colors = IconButtonDefaults.iconButtonColors(
                    containerColor = Color.Transparent
                )
            ) {
                Icon(
                    Icons.Default.Search,
                    contentDescription = null
                )
            }
            IconButton(
                onClick = onSettingClick, colors = IconButtonDefaults.iconButtonColors(
                    containerColor = Color.Transparent
                )
            ) {
                Icon(
                    Icons.Default.Settings,
                    contentDescription = null
                )
            }
        }

    )
}


@Composable
@Preview(name = "Light")
fun ClyroTopAppBarLightPreview() {
    ClyroTheme(darkTheme = false) {
        ClyroTopAppBar()
    }
}

@Composable
@Preview(name = "Dark")
fun ClyroTopAppBarDarkPreview() {
    ClyroTheme(darkTheme = true) {
        ClyroTopAppBar()
    }
}
