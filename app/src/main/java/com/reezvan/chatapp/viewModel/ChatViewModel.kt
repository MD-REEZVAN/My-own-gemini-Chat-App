package com.reezvan.chatapp.viewModel

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.animation.core.rememberTransition
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.content
import com.reezvan.chatapp.model.ApiKey
import com.reezvan.chatapp.model.ChatMessageModel
import kotlinx.coroutines.launch

class ChatViewModel: ViewModel() {
    //Generative ai model ka instance banaya
    val model= GenerativeModel(apiKey = ApiKey.apiKey, modelName = "gemini-2.5-flash")

    //history ko model me pass karne ke liye list
     val conversationList by lazy {
        mutableStateListOf<ChatMessageModel>()
    }


    @RequiresApi(Build.VERSION_CODES.VANILLA_ICE_CREAM)
    fun sendMessage(message: String){
        //it takes some type to process thats why coroutines
          viewModelScope.launch {

              //initialize kiya chat ko
              val chat= model.startChat(history = conversationList.map {
                  content(role = it.role)
                  {
                      text(it.message)
                  }
              })
              conversationList.add(ChatMessageModel(message = message, role = "user"))
              conversationList.add(ChatMessageModel(message = "thinking....","model"))
              val response= chat.sendMessage(message)
              conversationList.removeLast()
              conversationList.add(
                  ChatMessageModel(message = response.text.toString(), role = "model")
              )


          }
    }
}