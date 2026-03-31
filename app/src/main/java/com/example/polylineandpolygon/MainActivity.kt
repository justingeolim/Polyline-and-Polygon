package com.example.polylineandpolygon

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.polylineandpolygon.ui.theme.PolylineAndPolygonTheme

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Polygon
import com.google.maps.android.compose.Polyline
import com.google.maps.android.compose.rememberCameraPositionState

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PolylineAndPolygonTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TrailMapScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun TrailMapScreen(modifier: Modifier = Modifier) {
    // hiking trail points
    val trailPoints = remember {
        listOf(
            LatLng(42.3555, -71.0655),
            LatLng(42.3545, -71.0635),
            LatLng(42.3530, -71.0610),
            LatLng(42.3515, -71.0590),
            LatLng(42.3500, -71.0570)
        )
    }

    // park area polygon
    val parkPoints = remember {
        listOf(
            LatLng(42.3540, -71.0700),
            LatLng(42.3560, -71.0660),
            LatLng(42.3540, -71.0620),
            LatLng(42.3510, -71.0640),
            LatLng(42.3510, -71.0690)
        )
    }

    val colorOptions = listOf(Color.Blue, Color.Red, Color.Green)
    val colorNames = listOf("Blue", "Red", "Green")
    var colorIndex by remember { mutableStateOf(0) }
    var lineWidth by remember { mutableStateOf(5f) }

    // info text when tapping
    var infoText by remember { mutableStateOf("Tap on the trail or park for info") }

    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(trailPoints[2], 15f)
    }

    Column(modifier = modifier.fillMaxSize()) {
        // info display
        Text(
            text = infoText,
            fontSize = 14.sp,
            modifier = Modifier.padding(8.dp)
        )

        // controls for color and width
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = {
                colorIndex = (colorIndex + 1) % colorOptions.size
            }) {
                Text("Color: ${colorNames[colorIndex]}")
            }

            Button(onClick = {
                lineWidth = if (lineWidth >= 15f) 5f else lineWidth + 5f
            }) {
                Text("Width: ${lineWidth.toInt()}")
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        GoogleMap(
            modifier = Modifier.fillMaxSize(),
            cameraPositionState = cameraPositionState
        ) {
            // hiking trail polyline
            Polyline(
                points = trailPoints,
                color = colorOptions[colorIndex],
                width = lineWidth,
                clickable = true,
                onClick = {
                    infoText = "Esplanade Trail – 1.2 mi along the Charles River"
                }
            )

            // park polygon
            Polygon(
                points = parkPoints,
                fillColor = colorOptions[colorIndex].copy(alpha = 0.3f),
                strokeColor = colorOptions[colorIndex],
                strokeWidth = lineWidth,
                clickable = true,
                onClick = {
                    infoText = "Boston Common – 50 acre public park, est. 1634"
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TrailMapScreenPreview() {
    PolylineAndPolygonTheme {
        Text("Trail Map Preview")
    }
}