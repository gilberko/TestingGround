package com.example.howithinkitworksapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

private val AnxietiesBg = Color(0xFF2D2D2D)
private val AnxietiesHeading = Color(0xFFDDDDDD)
private val AnxietiesPartColor = Color(0xFF90CAF9)

private val anxietiesIdeaSections = listOf(
    "A Thought Arrives" to
        "The situation is familiar. A thought or an emotion is triggered by something, or just pops into our head, and it bothers us. We try to push it away, to make it go away, but it doesn't go. It disturbs us.",

    "What We Try" to
        "We try logic: we explain to ourselves why it's ok, or why it doesn't matter. But then other related ideas pop up, and they can make it even bigger.\n\n" +
        "We try to imagine the worst case. That's no good either: now we have a worst case to worry about.\n\n" +
        "It just doesn't work. Each attempt keeps our attention on the very thing we want to be rid of.",

    "Let's Breathe and Go Back to the Start" to
        "Ok. Let's breathe, and go back to how it started. Something happened and we felt and thought something, or maybe the thought just popped into our mind. That part is not in our control.\n\n" +
        "But then, expecting things to be ok, we try to make it go away. What is the expectation, exactly? That we feel a certain way? That we won't have that worrying thought? Why?\n\n" +
        "The thought arrived by itself. The demand that it shouldn't be there is something we added.",

    "The Commercial Break" to
        "It's like watching a movie or a reality show, and then suddenly: commercial break. It's not in our control. We really want to see the show, and still the break doesn't shake us. We may not like it, but we accept it. We don't argue with the television, and we don't conclude that the evening is ruined. The break is there, and then the show goes on.",

    "Respecting the Thought, and the Stray Cat" to
        "Let's go back to the emotion or the thought, and suppose we accept it. Our mind felt it, or created it. We respect it being there: it's there because our mind brought it up, and out of respect for that, we can let it be there.\n\n" +
        "We don't have to make it go away. Like a stray cat, it will leave at some point, in its own time. Until then we might feel uneasy or anxious, but that is life. Sometimes things are not in our control, and that is ok.",

    "The World Is Still Here" to
        "With acceptance, we can also remember that this thought is not the only thing there. The heart is still beating. We are still breathing. The weather is cold or warm. There are airplanes in the sky, birds are flying, stray cats are still roaming, cars are going by. The world still exists, and it is functioning.\n\n" +
        "The thought is one thing in a very large picture. We don't need to remove it from the picture to see the rest.",

    "Even During Illness" to
        "This works the other way around too. Someone can have cancer and be going through chemotherapy, and even then, other things are going on. They can try to make a new dish, one that suits what they can eat during chemo. It might taste horrible. It could also taste amazing. That experimentation can still be there, even throughout cancer.\n\n" +
        "The illness is real, and so is the new dish. One does not cancel the other.",

    "In Short" to
        "1. Notice: a thought or a feeling is here.\n\n" +
        "2. Breathe.\n\n" +
        "3. Let it be there. It doesn't have to leave.\n\n" +
        "4. Widen the view: what else is here right now?\n\n" +
        "5. Do one small thing that matters to you, with the thought still around."
)

private val anxietiesResearchSections = listOf(
    "The Short Answer" to
        "Mostly, yes: research supports the main idea. It is close to Acceptance and Commitment Therapy (ACT), developed by Steven Hayes and colleagues: make room for difficult thoughts and feelings instead of fighting them, stay in contact with the present, and keep doing what matters to you. Some parts have stronger evidence than others.",

    "Thoughts Do Just Pop Up" to
        "Radomsky et al. (2014) asked 777 university students in 13 countries about unwanted, intrusive thoughts. About 94% reported at least one in the previous three months. Having such a thought is normal; it is not a sign that something is wrong with you.\n\n" +
        "The limit: these were students, reporting on themselves.",

    "Pushing Thoughts Away" to
        "Daniel Wegner asked people not to think about a white bear, and studied how the thought came back. Meta-analyses (Abramowitz et al., 2001; Wang et al., 2020) found a rebound: the thought returns more after we stop suppressing it.\n\n" +
        "The limit: this is debated. While people are actively suppressing, it often does work, unless the mind is busy with something else. Some reviewers doubt how strong the effect is in healthy people.",

    "The Expectation to Feel Good" to
        "Mauss et al. (2011) found that valuing happiness very highly can backfire: people become disappointed with their own feelings. This fits the idea that the demand to feel a certain way adds a second layer of discomfort.\n\n" +
        "The limit: the study was about happiness, not worry, so the support is indirect.",

    "Accepting Instead of Fighting" to
        "This is the best supported part.\n\n" +
        "Ford et al. (2018) found that people who tend to accept their thoughts and emotions felt less negative emotion under daily stress, and this helped explain their better psychological health six months later. This was about accepting feelings, not about accepting bad situations.\n\n" +
        "Campbell-Sills et al. (2006) showed an upsetting film to 60 people with anxiety or mood disorders. Those told to accept their emotions had less negative feeling afterwards than those told to suppress them, and their heart rate went down instead of up. During the film itself, both groups were equally distressed.\n\n" +
        "Levitt et al. (2004) had people with panic disorder breathe air rich in carbon dioxide, which can bring on panic sensations. The acceptance group was less anxious and more willing to do it again, although their panic symptoms were no milder.\n\n" +
        "The pattern: acceptance doesn't switch the feeling off. It changes how much we suffer from it and how fast we recover.",

    "The Commercial Break, Tested" to
        "There is actual research on this one. Nelson, Meyvis and Galak (2009) found that people prefer to avoid commercials, and yet the breaks often made a show more enjoyable, because they interrupt our getting used to it.\n\n" +
        "The limit: people do dislike ads. The point of the comparison is that we don't fight them. It is a helpful picture, not proof about anxiety.",

    "Good Moments Alongside Hard Ones" to
        "Folkman and Moskowitz (2000) reviewed research on long-term stress, including studies of people caring for partners with AIDS. Positive and negative emotions occurred side by side, even in those circumstances, and the positive ones appeared to help people cope. Good moments don't mean the hardship isn't serious.",

    "Acceptance and Cancer" to
        "Secinti et al. (2019) combined 78 reports with over 15,000 people with cancer. Those who accepted their illness more tended to be less distressed. The link was moderate, and it cannot tell us which causes which.\n\n" +
        "Trials give stronger evidence. A 2024 meta-analysis of 16 randomized trials with 711 cancer patients found that ACT reduced anxiety and depression. It did not significantly improve physical symptoms: this is help for living with illness, not a treatment for the illness.\n\n" +
        "Hopko et al. (2011) studied 80 women with breast cancer and depression. One therapy, behavioral activation, is built on bringing rewarding activities back into life. The researchers concluded that it, and the problem-solving therapy it was compared with, may improve mood and quality of life. There was no untreated group to compare with.",

    "The New Dish" to
        "Even this has a close relative in research. In a study published in 2023, 112 chemotherapy patients whose sense of taste had changed were split into two groups, and one group baked bread personalized to their taste. Over 80% of the bakers found it as tasty as their usual bread, or tastier.\n\n" +
        "The limit: this is one small study about bread. But it shows that experimenting in the kitchen during chemo can be realistic."
)

private val anxietiesAdjustSections = listOf(
    "Logic and the Worst Case Are Not Useless" to
        "Looking at a situation differently (\"reappraisal\") is a well-supported tool. In lab research by Troy et al. (2018) it lowered negative emotion more than acceptance did, though people found acceptance easier to do.\n\n" +
        "The worst case also has a use. In therapy for chronic worry, people may write about the same worst case again and again, on purpose, until it loses some of its power (Fracalanza et al., 2014). That is different from jumping from one \"what if\" to the next. Logic tends to fail when it becomes an endless argument with the thought.",

    "Respecting a Thought Is Not Believing It" to
        "Our mind produced the thought, but that doesn't make it true, important, or a wish. Minds produce noise too. We can let a thought be there without agreeing with it or obeying it.",

    "Acceptance Is Not a Trick" to
        "If we accept a thought so that it will leave, we are pushing it away again, only more politely. The stray cat may stay a while, or come back tomorrow. The aim is to live well even while it is here.",

    "Acceptance Is Not Giving Up" to
        "We accept the feeling, and we still act. Fix what can be fixed, leave what is harmful, and continue the medical treatment.\n\n" +
        "Nobody who is ill owes anyone a good mood. Feeling awful is not a failure to accept, and some days there will be no new dish. When there is one, check with the care team which foods are safe during chemotherapy.",

    "When to Get Help" to
        "If anxiety lasts for weeks, brings panic, or gets in the way of sleep, work or relationships, talk to a doctor or a therapist. Effective treatments exist, and this page does not replace them. During a serious illness, you can ask the care team for emotional support as well.\n\n" +
        "New or worrying physical symptoms should be checked by a doctor, not only accepted.\n\n" +
        "If you have thoughts of harming yourself, contact your local emergency number or a crisis line now.",

    "Sources" to
        "Abramowitz et al. (2001), Clinical Psychology Review\n\n" +
        "Campbell-Sills et al. (2006), Behaviour Research and Therapy\n\n" +
        "Chef-led taste centers and chemotherapy-induced dysgeusia (2023), International Journal of Integrated Care\n\n" +
        "Folkman & Moskowitz (2000), American Psychologist\n\n" +
        "Ford et al. (2018), Journal of Personality and Social Psychology\n\n" +
        "Fracalanza et al. (2014), Journal of Anxiety Disorders\n\n" +
        "Hopko et al. (2011), Journal of Consulting and Clinical Psychology\n\n" +
        "Jiang et al. (2024), Frontiers in Psychology (ACT and cancer)\n\n" +
        "Levitt et al. (2004), Behavior Therapy\n\n" +
        "Mauss et al. (2011), Emotion\n\n" +
        "Nelson, Meyvis & Galak (2009), Journal of Consumer Research\n\n" +
        "Radomsky et al. (2014), Journal of Obsessive-Compulsive and Related Disorders\n\n" +
        "Secinti et al. (2019), Clinical Psychology Review\n\n" +
        "Troy et al. (2018), Emotion\n\n" +
        "Wang, Hagger & Chatzisarantis (2020), Perspectives on Psychological Science"
)

private val anxietiesParts = listOf(
    "The Idea" to anxietiesIdeaSections,
    "What the Research Says" to anxietiesResearchSections,
    "Where to Be Careful" to anxietiesAdjustSections
)

@Composable
fun DealingWithAnxietiesScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AnxietiesBg)
            .padding(24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.Start
    ) {
        Spacer(modifier = Modifier.height(40.dp))
        Text(
            text = "Dealing With Anxieties, Fears, Hardships and Even Illness",
            fontSize = 26.sp,
            lineHeight = 34.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            modifier = Modifier.padding(bottom = 28.dp)
        )
        anxietiesParts.forEach { (partTitle, sections) ->
            Text(
                text = partTitle,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = AnxietiesPartColor,
                modifier = Modifier.padding(bottom = 20.dp)
            )
            sections.forEach { (heading, body) ->
                Text(
                    text = heading,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = AnxietiesHeading,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                Text(
                    text = body,
                    fontSize = 16.sp,
                    color = Color.White,
                    lineHeight = 24.sp,
                    modifier = Modifier.padding(bottom = 28.dp)
                )
            }
        }
        Button(
            onClick = { navController.popBackStack() },
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = ButtonBlue),
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) {
            Text(text = "Back", color = Color.White, fontSize = 16.sp)
        }
        Spacer(modifier = Modifier.height(24.dp))
    }
}
