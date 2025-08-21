package com.reezvan.chatapp.presentation

import android.os.Build
import android.widget.Toast
import android.widget.Toast.LENGTH_SHORT
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.reezvan.chatapp.model.ChatMessageModel
import com.reezvan.chatapp.ui.theme.Model
import com.reezvan.chatapp.ui.theme.User
import com.reezvan.chatapp.viewModel.ChatViewModel

@RequiresApi(Build.VERSION_CODES.VANILLA_ICE_CREAM)
@Composable
fun ChatScreen(viewModel: ChatViewModel) {
    Column() {
        if(viewModel.conversationList.isEmpty()){
            Column(modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
                ) {
                TopBar()
                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ){
                    Icon(
                        imageVector = Icons.Filled.Person,
                        contentDescription = null,
                        modifier = Modifier.size(100.dp)
                    )
                    Spacer(Modifier.height(16.dp))
                    Text(
                        text = "Ask Anything",
                        fontWeight = FontWeight.W500,
                        fontFamily = FontFamily.Monospace,
                        fontSize = 24.sp
                    )
                }
                InputArea(modifier = Modifier.padding(16.dp),viewModel = viewModel)
            }
        }else{
            TopBar()
            ShowMessage(messageList = viewModel.conversationList, modifier = Modifier.weight(1f).fillMaxWidth())
            InputArea(modifier = Modifier.padding(16.dp),viewModel = viewModel)
        }

    }

    
   }


@Composable
fun TopBar(modifier: Modifier = Modifier) {
    Row (modifier = Modifier
        .fillMaxWidth()
        .height(100.dp)
        .background(MaterialTheme.colorScheme.primary), verticalAlignment = Alignment.CenterVertically)
    {
        Text(
            text = "Mera Chat GPT",
            color = Color.White,
            fontWeight = FontWeight.W500,
            fontSize = 32.sp,
            modifier = Modifier.padding(top=32.dp, start = 16.dp)
        )
    }

}

@RequiresApi(Build.VERSION_CODES.VANILLA_ICE_CREAM)
@Composable
fun InputArea(viewModel: ChatViewModel, modifier: Modifier) {

    var message by remember { mutableStateOf("") }
    Row (modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 16.dp,bottom = 64.dp),
        verticalAlignment = Alignment.CenterVertically
        )
    {

        OutlinedTextField(
            value = message,
            onValueChange = {message=it},
            modifier = Modifier.weight(1f),
            label = {Text(text="Ask Anything")}
        )
       val context= LocalContext.current

        IconButton(onClick = {if(message.isBlank()) Toast.makeText(context,"Please input text",
            LENGTH_SHORT).show() else viewModel.sendMessage(message)
            message=""
        })
        {
            Icon(imageVector = Icons.Default.Send, contentDescription = "")
        }
    }
    
}


@Composable
fun ShowMessage(modifier: Modifier = Modifier,messageList: List<ChatMessageModel>) {
    val isModel = "model"
    LazyColumn(
        modifier = modifier,
        reverseLayout = true
    )
    {
        items(messageList.reversed()) { item ->
         Box(modifier = Modifier.fillMaxWidth(),
             contentAlignment = if(item.role==isModel) Alignment.CenterStart else Alignment.CenterEnd
         ) {
             Box(modifier = if(item.role==isModel) Modifier.fillMaxWidth(1f).padding(start = 8.dp, end = 70.dp).background(
                 color= Model , shape = RoundedCornerShape(8.dp))
             else Modifier.fillMaxWidth(1f).padding(start = 70.dp, end = 8.dp)
                 .background(
                     color= User , shape = RoundedCornerShape(8.dp)
                 )
             ){
                 Text(item.message, modifier = Modifier.padding(top=1.dp, bottom = 1.dp, start = 8.dp))

             }

         }
            Spacer(Modifier.height(16.dp))
        }
    }
}

