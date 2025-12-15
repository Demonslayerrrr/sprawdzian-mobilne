package com.example.sprawdzian.ui.screen

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sprawdzian.R
import com.example.sprawdzian.ui.components.*

@Composable
fun RecipeScreen() {
    val context = LocalContext.current
    var servings by remember { mutableStateOf(4) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = "Classic Vanilla Cake",
            color = MaterialTheme.colorScheme.onBackground,
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp
        )

        Spacer(Modifier.height(16.dp))

        Image(
            painter = painterResource(R.drawable.vanilla_cake),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .clip(RoundedCornerShape(12.dp)),
            contentScale = ContentScale.Crop
        )

        Spacer(Modifier.height(16.dp))

        InfoRow()

        Spacer(Modifier.height(8.dp))

        SectionCard(
            title = "Description",
            icon = null  // No icon for description in the PDF
        ) {
            Text(
                "A moist and fluffy vanilla cake perfect for any celebration. This classic recipe never fails to impress!",
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.9f),
                fontSize = 14.sp,
                lineHeight = 20.sp
            )
        }

        SectionCard(
            title = "Ingredients",
            icon = R.drawable.ic_cook  // Use appropriate icon - you might need to create/use a different one
        ) {
            IngredientItem("All-purpose flour", "2 cups")
            IngredientItem("Sugar", "1 cup")
            IngredientItem("Butter", "1/2 cup")
            IngredientItem("Eggs", "3 large")
            IngredientItem("Vanilla extract", "2 tsp")
            IngredientItem("Baking powder", "1 tsp")
        }

        SectionCard(
            title = "Adjust Servings",
            icon = R.drawable.ic_people
        ) {
            ServingAdjuster(
                servings = servings,
                onIncrease = { servings++ },
                onDecrease = { if (servings > 1) servings-- }
            )

            Spacer(Modifier.height(16.dp))

            ActionButtons(
                onStartTimer = {
                    Toast.makeText(context, "Timer started!", Toast.LENGTH_SHORT).show()
                },
                onSave = {
                    Toast.makeText(context, "Saved to favourites", Toast.LENGTH_SHORT).show()
                }
            )
        }
    }
}