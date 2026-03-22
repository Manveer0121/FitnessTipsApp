package com.example.tipsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.RoundedCornerShape

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    TipListScreen()
                }
            }
        }
    }
}


data class Tip(
     val day:  Int,
     val title:  String,
     val description:  String,
     val imageRes:  Int
)
@Composable
fun TipListScreen() {
    val tipsList = listOf(
        Tip(1, "Deadlift", "The bread and butter of countless gym routines, this move, if done properly, will predominantly engage your back and legs, while building overall strength for you entire body. If you want to master the deadlift,", R.drawable.tip1),
        Tip(2, "T-Bar Row", "Targets middle back and improves posture.", R.drawable.tip2),
        Tip(3, "Bird-Dog", "Improves balance and core stability.", R.drawable.tip3),
        Tip(4, "30-Degree Lat Pulldown", "Focuses on upper back muscles.", R.drawable.tip4),
        Tip(5, "Pull-ups", "Great for back and arm strength.", R.drawable.tip5),
        Tip(6, "Farmer’s Walk", "Improves grip strength and endurance.", R.drawable.tip6),
        Tip(7, "Trap Bar Carry", "Builds total-body strength and stability.", R.drawable.tip7),
        Tip(8, "Seated Incline Dumbbell Curl", "Isolates biceps effectively.", R.drawable.tip8),
        Tip(9, "Standing Barbell Curl", "Builds strong and bigger biceps.", R.drawable.tip9),
        Tip(10, "Dips", "Targets chest and triceps.", R.drawable.tip10),
        Tip(11, "Diamond Push-ups", "Focuses on triceps and inner chest.", R.drawable.tip11),
        Tip(12, "Shrugs", "Strengthens upper traps and shoulders.", R.drawable.tip12),
        Tip(13, "Dumbbell Lateral Raise", "Builds shoulder width.", R.drawable.tip13),
        Tip(14, "Shoulder Press", "Improves overall shoulder strength.", R.drawable.tip14),
        Tip(15, "Rear Delt Raise", "Targets rear shoulder muscles.", R.drawable.tip15),
        Tip(16, "Half-Kneeling Landmine Press", "Improves shoulder stability.", R.drawable.tip16),
        Tip(17, "Barbell Bench Press", "Builds chest strength.", R.drawable.tip17),
        Tip(18, "Cable Crossover", "Improves chest definition.", R.drawable.tip18),
        Tip(19, "Dumbbell Bench Press", "Increases chest and arm strength.", R.drawable.tip19),
        Tip(20, "TRX Push-ups", "Engages core and chest together.", R.drawable.tip20),
        Tip(21, "Incline Flye", "Targets upper chest muscles.", R.drawable.tip21),
        Tip(22, "Squat", "Builds powerful legs and glutes.", R.drawable.tip22),
        Tip(23, "Leg Curl", "Strengthens hamstrings.", R.drawable.tip23),
        Tip(24, "Leg Extension", "Targets quadriceps.", R.drawable.tip24),
        Tip(25, "Bulgarian Split Squat", "Improves balance and leg strength.", R.drawable.tip25),
        Tip(26, "Calf Raise", "Builds strong calves.", R.drawable.tip26),
        Tip(27, "Planks", "Strengthens core muscles.", R.drawable.tip27),
        Tip(28, "Barbell Ab Rollout", "Advanced core strength exercise.", R.drawable.tip28),
        Tip(29, "Cable Woodchop", "Improves core rotation strength.", R.drawable.tip29),
        Tip(30, "Weighted Decline Sit-up", "Builds strong abdominal muscles.", R.drawable.tip30)
    )

    Column(modifier = Modifier.fillMaxSize()) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        )
        {
            Text(
               text = "Fitness", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "30 Days of Gym Exercises",
                style = MaterialTheme.typography.titleMedium
            )
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {
            items(tipsList) { tip ->
                TipCard(tip)
            }
        }
    }
}

@Composable
fun TipCard(tip: Tip) {

    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .padding(10.dp)
            .fillMaxWidth()
            .clickable { expanded = !expanded },
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(6.dp)
    )
    { Column(
            modifier = Modifier.padding(16.dp)
        ) {
        Text(
            text = "Day ${tip.day}",
            style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(

                text =  tip.title,
                style =MaterialTheme.typography.titleLarge,
                fontWeight= FontWeight.Bold
            )
        Spacer(modifier = Modifier.height(8.dp))

            Image(
                  painter = painterResource(id = tip.imageRes),
                contentDescription =  tip.title,
                modifier =  Modifier
                     .fillMaxWidth()
                     .height(180.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))
        Text(
                text =  tip.description,
                 maxLines =  if (expanded) Int.MAX_VALUE else 2,
            style = MaterialTheme.typography.bodyMedium
            )
            Text(
                 text = if (expanded)  "Show Less"  else "Read More",
                 color = MaterialTheme.colorScheme.  primary,
                     modifier = Modifier
                         .padding(top = 6.dp)
                       .align(Alignment.End)
            )
        }
    }
}