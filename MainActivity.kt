package com.example.imageapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.imageapp.ui.theme.ImageAppTheme
import androidx.compose.material3.Card
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.imageapp.R.drawable.baseline_accessibility_24
import androidx.compose.foundation.layout.height
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.imageapp.R.drawable.dou
import com.example.imageapp.R.drawable.shuijingjiao

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        //val people = listOf(
        //Person("DJ","Malong",20) ,
        //Person("DJ","Smith",26) ,
        //Person("DJ","Android",25),
        //Person("DJ","Malong",19)
        //)

        //    val peopleFiltered = people.filter {it.age >= 25 && it.age <= 25}
        val rssItems = listOf(
         //   RSSItem("Welcome to Austin, Texas, We have music", "asdf", RSSType.IMAGE),
         //   RSSItem("Welcome to my photo Gallery", "click here for gallery", RSSType.IMAGE),
           RSSItem("Welcome to my photo Gallery", "click here for gallery", RSSType.IMAGE, dou)

        )
        setContent {
            ImageAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                    LazyColumn{
                        items(rssItems){
                            if (it.type == RSSType.TEXT){
                                RSSItemText(it)
                            } else if (it.type == RSSType.VIDEO) {
                                RSSItemVideo(it)
                            }
                            else if (it.type == RSSType.IMAGE) {
                                RSSItemVideo(it)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "My name is  $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ImageAppTheme {
        Greeting("Dou Pi ZI")
    }
}
@Composable
fun CardView(person: Person) {
    Card(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp)
    ) {
        Row {
            Image(
                painter = painterResource(id = baseline_accessibility_24),
                contentDescription = "DOU PI ZI",
                modifier = Modifier
                    .width(500.dp)
                    .height(500.dp)


            )
            Column {
                Text(
                    text = "Age:"+ person.age+" "+person.firstName ,
                    modifier = Modifier.padding (top = 16.dp)
                )
            }
        }
    }

}
@Composable
fun RSSItemText(rssItem: RSSItem) {
    Card(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp)
    ){
      Text(
          text = rssItem.title,
          fontSize = 32.sp,
          lineHeight = 32.sp,
          fontWeight = FontWeight.Black,
          modifier = Modifier.padding(100.dp)
      )
    }
}

@Composable
fun RSSItemVideo(rssItem: RSSItem) {
    Card(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ){

        rssItem.media?.let { photo ->

            Image(

                painter = painterResource(id = R.drawable.data1),

                contentDescription = "Photo of DouPi",

                modifier = Modifier
                    .width(310.dp)
                    .height(290.dp)
            )

            Image(

                painter = painterResource(id = R.drawable.data2),
                contentDescription = "Photo of DouPi",
                modifier = Modifier
                    .width(310.dp)
                    .height(280.dp)
            )

            Image(

                painter = painterResource(id = R.drawable.data3),
                contentDescription = "Photo of DouPi",
                modifier = Modifier
                    .width(310.dp)
                    .height(280.dp)
            )

            Image(

                painter = painterResource(id = R.drawable.data4),
                contentDescription = "Photo of DouPi",
                modifier = Modifier
                    .width(310.dp)
                    .height(290.dp)
            )

            Image(

                painter = painterResource(id = R.drawable.data5),
                contentDescription = "Photo of DouPi",
                modifier = Modifier
                    .width(310.dp)
                    .height(290.dp)
            )

            Image(

                painter = painterResource(id = R.drawable.data6),
                contentDescription = "Photo of DouPi",
                modifier = Modifier
                    .width(310.dp)
                    .height(290.dp)
            )


            Image(

                painter = painterResource(id = R.drawable.data7),
                contentDescription = "Photo of DouPi",
                modifier = Modifier
                    .width(310.dp)
                    .height(290.dp)
            )

            Image(

                painter = painterResource(id = R.drawable.sfp_transceiver_details),
                contentDescription = "Photo of DouPi",
                modifier = Modifier
                    .width(310.dp)
                    .height(290.dp)
            )

            Image(

                painter = painterResource(id = R.drawable.merak_ap),
                contentDescription = "Photo of DouPi",
                modifier = Modifier
                    .width(310.dp)
                    .height(290.dp)
            )

            Image(

                painter = painterResource(id = R.drawable.cisco_three_series),
                contentDescription = "Photo of DouPi",
                modifier = Modifier
                    .width(310.dp)
                    .height(290.dp)
            )

            Image(

                painter = painterResource(id = R.drawable.bgp_unicast_notification),
                contentDescription = "Photo of DouPi",
                modifier = Modifier
                    .width(310.dp)
                    .height(290.dp)
            )

            Image(

                painter = painterResource(id = R.drawable.bgp_unicast_multicast),
                contentDescription = "Photo of DouPi",
                modifier = Modifier
                    .width(310.dp)
                    .height(290.dp)
            )
            Image(

                painter = painterResource(id = R.drawable.route_prefix),
                contentDescription = "Photo of DouPi",
                modifier = Modifier
                    .width(310.dp)
                    .height(290.dp)
            )

            Image(

                painter = painterResource(id = R.drawable.icon2),
                contentDescription = "Photo of DouPi",
                modifier = Modifier
                    .width(400.dp)
                    .height(300.dp)
            )

            Image(

                painter = painterResource(id = R.drawable.icon3),
                contentDescription = "Photo of DouPi",
                modifier = Modifier
                    .width(400.dp)
                    .height(300.dp)
            )

            Image(

                painter = painterResource(id = R.drawable.icon4),
                contentDescription = "Photo of DouPi",
                modifier = Modifier
                    .width(400.dp)
                    .height(300.dp)
            )

            Image(

                painter = painterResource(id = R.drawable.icon5),
                contentDescription = "Photo of DouPi",
                modifier = Modifier
                    .width(400.dp)
                    .height(300.dp)
            )

            Image(

                painter = painterResource(id = R.drawable.icon6),
                contentDescription = "Photo of DouPi",
                modifier = Modifier
                    .width(400.dp)
                    .height(300.dp)
            )

            Image(

                painter = painterResource(id = R.drawable.icon7),
                contentDescription = "Photo of DouPi",
                modifier = Modifier
                    .width(400.dp)
                    .height(300.dp)
            )

            Image(

                painter = painterResource(id = R.drawable.icon8),
                contentDescription = "Photo of DouPi",
                modifier = Modifier
                    .width(400.dp)
                    .height(300.dp)
            )

            Image(

                painter = painterResource(id = R.drawable.icon9),
                contentDescription = "Photo of DouPi",
                modifier = Modifier
                    .width(400.dp)
                    .height(300.dp)
            )

            Image(

                painter = painterResource(id = R.drawable.icon10),
                contentDescription = "Photo of DouPi",
                modifier = Modifier
                    .width(400.dp)
                    .height(300.dp)
            )

            Image(

                painter = painterResource(id = R.drawable.icon11),
                contentDescription = "Photo of DouPi",
                modifier = Modifier
                    .width(400.dp)
                    .height(300.dp)
            )

            Image(

                painter = painterResource(id = R.drawable.icon12),
                contentDescription = "Photo of DouPi",
                modifier = Modifier
                    .width(400.dp)
                    .height(300.dp)
            )

            Image(

                painter = painterResource(id = R.drawable.icon13),
                contentDescription = "Photo of DouPi",
                modifier = Modifier
                    .width(400.dp)
                    .height(300.dp)
            )

            Image(

                painter = painterResource(id = R.drawable.icon14),
                contentDescription = "Photo of DouPi",
                modifier = Modifier
                    .width(400.dp)
                    .height(300.dp)
            )

            Image(

                painter = painterResource(id = R.drawable.icon15),
                contentDescription = "Photo of DouPi",
                modifier = Modifier
                    .width(400.dp)
                    .height(300.dp)
            )

            Image(

                painter = painterResource(id = R.drawable.icon16),
                contentDescription = "Photo of DouPi",
                modifier = Modifier
                    .width(400.dp)
                    .height(300.dp)
            )
        }
        }
    }


@Composable
fun RSSItemImage(rssItem: RSSItem) {
    Card(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ){
        Text(
            text = rssItem.title,
            fontSize = 32.sp,
            lineHeight = 32.sp,
            fontWeight = FontWeight.Black,
            modifier = Modifier.padding(0.dp)
        )
      //  rssItem.media?.let {  photo ->
        //    Image(
          //      painter = painterResource(id = photo),
            //    ContentDescription = "Photo of Person",
              //  modifier = Modifier.fillMaxSize()
            //)


        }

    }
