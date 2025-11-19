package com.example.application4b

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.application4b.ui.theme.Application4BTheme // Keeping the original theme name

// --- Sample Data (taken from your second code and adapted) ---
object SampleData {
    val conversationSample = listOf(
        Message("Lexi", "Hey, take a look at Jetpack Compose, it's great!"),
        Message("Lexi", "Less code, powerful tools, and intuitive Kotlin APIs :)"),
        Message("Lexi", "It's available from API 21+ :)"),
        Message("Lexi", "Writing Kotlin for UI seems so natural, Compose where have you been all my life?"),
        Message("Lexi", "Android Studio next version’s name is Arctic Fox"),
        Message("Lexi", "This is a long message to demonstrate the expansion feature. When you click on me, you'll see all this text instead of just the first line! Jetpack Compose handles all the sizing and color changes smoothly, thanks to the animation modifiers and state management.")
    )
}

// --- MainActivity ---
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // enableEdgeToEdge() is already in your first code
        setContent {
            Application4BTheme {
                Conversation(SampleData.conversationSample)
            }
        }
    }
}

// --- Data Model ---
data class Message(val author: String, val body: String)

// --- Conversation / MessageList Composable (using LazyColumn for efficiency) ---
@Composable
fun Conversation(messages: List<Message>) {
    LazyColumn {
        items(messages) { message ->
            MessageCard(msg = message)
        }
    }
}

// --- Corrected and Animated MessageCard Composable ---
@Composable
fun MessageCard(msg: Message) {
    // 1. State for expansion
    var isExpanded by remember { mutableStateOf(false) }

    // 2. Animated color change for the Surface
    val surfaceColor by animateColorAsState(
        if (isExpanded) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface,
        label = "SurfaceColor"
    )

    // The whole row gets padding
    Row(modifier = Modifier
        .padding(all = 8.dp)
        // 3. Click listener to toggle the state
        .clickable { isExpanded = !isExpanded }
    ) {
        // Image setup (using R.drawable.profile_picture1 from your first code for consistency)
        Image(
            painter = painterResource(id = R.drawable.profile_picture1), // **NOTE: Ensure this resource exists**
            contentDescription = "Contact profile picture",
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .border(1.5.dp, MaterialTheme.colorScheme.primary, CircleShape) // Border from second code
        )

        Spacer(modifier = Modifier.width(8.dp))

        Column {
            Text(
                text = msg.author,
                color = MaterialTheme.colorScheme.primary, // Using primary color from second code
                style = MaterialTheme.typography.titleMedium // Using titleMedium from second code
            )

            Spacer(modifier = Modifier.height(4.dp))

            // 4. Correct Surface with animated size and color
            Surface(
                shape = MaterialTheme.shapes.medium,
                shadowElevation = 1.dp,
                tonalElevation = 1.dp, // Added tonalElevation from second code
                color = surfaceColor, // Applying the animated color
                // 5. Modifier for smooth size transition and padding
                modifier = Modifier.animateContentSize().padding(1.dp)
            ) {
                Text(
                    text = msg.body,
                    modifier = Modifier.padding(8.dp), // Padding inside the Surface
                    // 6. Max lines control for expansion
                    maxLines = if (isExpanded) Int.MAX_VALUE else 1,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}

// --- Previews ---
@Preview(name = "Light Mode")
@Preview(
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true,
    name = "Dark Mode"
)
@Composable
fun PreviewMessageCard() {
    Application4BTheme {
        Conversation(SampleData.conversationSample)
    }
}

