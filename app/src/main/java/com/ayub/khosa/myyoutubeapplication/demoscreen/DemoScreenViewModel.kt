package com.ayub.khosa.myyoutubeapplication.demoscreen


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ayub.khosa.myyoutubeapplication.demoscreen.data.YoutubeResponce
import com.ayub.khosa.myyoutubeapplication.utils.PrintLogs
import com.ayub.khosa.myyoutubeapplication.vediodetail.data.VideoItem
import com.ayub.khosa.myyoutubeapplication.vediodetail.data.YouTubeVideoResponse
import com.google.api.services.youtube.YouTubeScopes
import com.google.auth.oauth2.GoogleCredentials
import com.google.gson.Gson
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import okhttp3.OkHttpClient
import okhttp3.Protocol
import okhttp3.Request
import java.io.ByteArrayInputStream
import java.io.InputStream
import java.nio.charset.StandardCharsets
import javax.inject.Inject
import org.json.JSONException

@HiltViewModel
class DemoScreenViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(DemoUiState())
    val uiState: StateFlow<DemoUiState> = _uiState.asStateFlow()


    init {
        PrintLogs.printInfo("DemoScreenViewModel init")


        postUserData("BigBuckBunny")

    }

    fun postUserData(url_q: String) {

        viewModelScope.launch(Dispatchers.IO) {
            try {

                PrintLogs.printInfo("url_q ->  " + url_q)


                // ok


                var accessToken = "empty access token"
                val deferredResult = async(Dispatchers.IO) {
                    try {

                        val jsonString = "{\n" +
                                "  \"type\": \"service_account\",\n" +
                                "  \"project_id\": \"myyoutubeapplication-485715\",\n" +
                                "  \"private_key_id\": \"c2b31ef378fca3cfabb0a96baaa7d747a7ad8ef8\",\n" +
                                "  \"private_key\": \"-----BEGIN PRIVATE KEY-----\\nMIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQCnuHRF+YlaKyql\\nCCE+19SrpRMmZtPYAy9uR/ayaJrK0DmOw0KX+oz7rMNGqKV/IDGmYqe/3hgYjSRT\\nKVVpoR5T6mSqQGsKjsRR/P8bkW1UGXss7LYfvrpmlDW8b1XMcFhBvcxOHBkfdqTU\\n4YfyoeYDD/qhMJnGx8izFhS0rZCz92InvLi/N6Ys8dsQUzvfxWJuVuUWuO86mbjc\\nnqaGzzHjuwPkjXXiZl73faYDyAnlrBcOjM6xJzLbiB7MgMqEpcg/3WuEVb6Kcolf\\nyW1nFzRq/kQx/94sXWurddNQr3lHZQ5Ds9F/X4OskpB0hKFX5uQnjNxEwbTEXjmo\\nc5KKrNpzAgMBAAECggEAUFgNpxmvQPkNwCnhVyvoLmNxBYPbto5sEb26gWOXx1Ex\\nSWDjTU+SaturXfVa9keTUTvQVRrM2zH9tTLHPkcW8qcFmwMp49BZXlc+U9P6Ff/w\\n4Cfy5MkmnQ4hoceJx9oHhVKpBL/0Dvz0YCA70jDZMR1d+AqCl9VLoPKSb6z3dSXk\\nuTPdaREUai/QvJkz1gFyNGvDVhOVHgHNxRppM56qnNVNtZq6zMFR5Rky7pYt/KJT\\nX3Z5O1OYJLvmKDkYOWR6oPACPFCjxffNSGcbr8I3PTpyIa9HJ2Ecy/4rjWM23Ifz\\nK21S0O7qDqBHj2j/70zlKgtw8zMCI90HL8HxK9RFqQKBgQDkB1m0DjfwCTfKMYFz\\noFOHSrxc59G1dJTvFdIFplud1ZYR3KtEHf8DpufCuZAZakD4LXOVQAuW9I+6sY08\\nFUnm+DHSt/FOpPms4QlWhVtF1ej7M19nODfa0SpZIRvYoVnzwtxBC0/rbmIhhreC\\nalOWql94cBgmfeGEm+G9ulkCOwKBgQC8S0gf4eiNrgrLRjEjmk9RGJqP/xAJTbw/\\n2PDv4BTfWh1O/6gI4KtsZxxotD5q2NLGHQWIxLglsNmRlbl3Mw5l0QQbMwHKMCDO\\nG/lkmOzaiiBX77JxLumeO6lVNbCyEG4O7u/zqArsIDYVLVfVtD9+PnY2QVW/Sra5\\ngMqxGIONKQKBgDKcdwqBxWSfhyR3jHXvddqnedtdEKynrY7LVwwt+lOz3lUkl1bN\\nGZbj6rjLmvIpJTZwUCEmT+w3Z9dWJTTavMZo/BX7AbIk5825POtZOgLsEYP/yQMN\\n9Ue5+R5DPPz+AwsZiu1c52Yn39v1HLHzi437Tqlap+GTOwTF3HrR64OVAoGAW5JB\\nAUBcWIrLtQ/t1eK1sDrG8ECbC+tCIcrfYckYXYb1ufWbQrYAqDd9GW6O7GeGGdMD\\nXgBNjgbzyFmIWO/7kIiV9qRXunytd48jOkkk5yNFl356yZCHDOz27PmvdOmInLqW\\n92hB55PCuYnTrZp7RmoaE0iy6tTrCEwaRwYk9AECgYEAhtKpZjjzHKBabNWrXSQd\\nO0ta+/8Y7BlaDudAng+ss16ZKDz+TtXsYC6BVREs/uZyCG6Ju4Eltp4dVVLJ6b67\\nkS+zKJKEYubjGRC4K7DdfQ+ilf6PqB0kEh4F9xI+TsmcliND7syNq6CodhmnusWf\\n64wx6207o+AnXUpoy0SIvCk=\\n-----END PRIVATE KEY-----\\n\",\n" +
                                "  \"client_email\": \"muhammad-ayub-aslam@myyoutubeapplication-485715.iam.gserviceaccount.com\",\n" +
                                "  \"client_id\": \"117841456354653795558\",\n" +
                                "  \"auth_uri\": \"https://accounts.google.com/o/oauth2/auth\",\n" +
                                "  \"token_uri\": \"https://oauth2.googleapis.com/token\",\n" +
                                "  \"auth_provider_x509_cert_url\": \"https://www.googleapis.com/oauth2/v1/certs\",\n" +
                                "  \"client_x509_cert_url\": \"https://www.googleapis.com/robot/v1/metadata/x509/muhammad-ayub-aslam%40myyoutubeapplication-485715.iam.gserviceaccount.com\",\n" +
                                "  \"universe_domain\": \"googleapis.com\"\n" +
                                "}"
                        //   PrintLogs.printInfo("  credentials.json ->  " + jsonString)
                        var stream: InputStream =
                            ByteArrayInputStream(jsonString.toByteArray(StandardCharsets.UTF_8))


                        // 2. Define the necessary YouTube scope(s)
                        // Use YouTubeScopes.YOUTUBE_READONLY or YouTubeScopes.YOUTUBE, etc.
                        val scopes = mutableListOf<String?>(YouTubeScopes.YOUTUBE_READONLY)

                        val credentials = GoogleCredentials.fromStream(stream)
                            .createScoped(scopes)
                        credentials.refreshIfExpired()

                        //    PrintLogs.printInfo("Google Access Token   -> " + credentials.accessToken.tokenValue)
                        accessToken = credentials.accessToken.tokenValue // This is the result

                    } catch (e: Exception) {
                        e.printStackTrace()
                        PrintLogs.printD("sendMessage Exception  " + e.message)
                    }
                }
                deferredResult.await()


                PrintLogs.printInfo("Google Access Token: $accessToken")

                var finalList: List<VedioidandVedioItem> = emptyList()


                val deferredResult1 = async(Dispatchers.IO) {
                    try {
                        async(Dispatchers.IO) {
                            val client = OkHttpClient.Builder()
                                .protocols(
                                    listOf(
                                        Protocol.HTTP_2,
                                        Protocol.HTTP_1_1
                                    )
                                ) // Prioritize H2, fallback to HTTP/1.1
                                .build()

                            val q = url_q

                            val key: String =
                                com.ayub.khosa.myyoutubeapplication.BuildConfig.YOUTUBE_API_KEY

                            val url =
                                "https://www.googleapis.com/youtube/v3/search?q=$q&type=video&key=[$key]"
                            val request = Request.Builder()
                                .url(url)
                                .addHeader("Authorization", "Bearer $accessToken")
                                .addHeader("Content-Type", "application/json")
                                .build()
                            val response = client.newCall(request).execute()


                            //  PrintLogs.printInfo(" response -> " + response.toString())

                            if (response.isSuccessful) {
                                PrintLogs.printInfo(" response.isSuccessful ")
                                //    PrintLogs.printInfo(" response body -> " + response.body)
                                // Inside your Retrofit/OkHttp callback or coroutine:
                                val jsonString: String? = response.body?.string()
                                //   PrintLogs.printInfo(" response body jsonString -> " + jsonString)

                                try {
                                    val gson = Gson()
                                    val youtuberesponce: YoutubeResponce? = gson.fromJson(
                                        jsonString,
                                        YoutubeResponce::class.java

                                    )



                                    youtuberesponce?.items?.forEach { item ->

                                        val videoId = item.id?.videoId
                                        if (videoId != null) {
                                            val url1 =
                                                "https://www.googleapis.com/youtube/v3/videos?part=snippet,statistics&id=$videoId&key=$key"

                                            //  val encoded = Uri.encode(url)

                                            val request1 = Request.Builder()
                                                .url(url1)
                                                .addHeader("Authorization", "Bearer $accessToken")
                                                .addHeader("Content-Type", "application/json")
                                                .build()
                                            val response1 = client.newCall(request1).execute()
                                            //   PrintLogs.printInfo(" response1 -> " + response1.toString())

                                            if (response1.isSuccessful) {
                                           //     PrintLogs.printInfo(" response1.isSuccessful ")
                                                //     PrintLogs.printInfo(" response1 body -> " + response1.body)
                                                val jsonString1: String? = response1.body?.string()
                                                //    PrintLogs.printInfo(" response1 body jsonString1 -> " + jsonString1)
                                                val youtubeVideoResponse: YouTubeVideoResponse =
                                                    gson.fromJson(
                                                        jsonString1,
                                                        YouTubeVideoResponse::class.java
                                                    )

                                                val myvideo: VideoItem? =
                                                    youtubeVideoResponse.items?.firstOrNull()
                                                //    PrintLogs.printInfo("myvideo -> " + myvideo)
                                                if (myvideo != null) {
                                                    val vedioidandVedioItem =
                                                        VedioidandVedioItem(videoId, myvideo)
                                                    val anotherList: List<VedioidandVedioItem> =
                                                        listOf(
                                                            VedioidandVedioItem(
                                                                videoId,
                                                                myvideo
                                                            )
                                                        )
                                                    finalList = finalList + anotherList

                                                } else {
                                                    PrintLogs.printInfo("myvideo -> null ")
                                                }
//                                                youtubeVideoResponse.items?.forEach { video ->
//
//                                                    PrintLogs.printInfo("Title: ${video.snippet?.title}")
//                                                    PrintLogs.printInfo("Channel: ${video.snippet?.channelTitle}")
//                                                    PrintLogs.printInfo("Views: ${video.statistics?.viewCount}")
//                                                    PrintLogs.printInfo("Thumbnail: ${video.snippet?.thumbnails?.high}")
//                                                }


                                            }


                                        } else {
                                            PrintLogs.printE("videoId is null")
                                        }


                                    }


                                } catch (e: JSONException) {
                                    PrintLogs.printE("JSON parsing error: ${e.message}")
                                    e.printStackTrace()
                                }

                            }

                        }
                    } catch (e: Exception) {
                        e.printStackTrace()
                        PrintLogs.printE("Network exception: ${e.message}")
                    }
                }
                deferredResult1.await()
             //   PrintLogs.printInfo(" finalList " + finalList.size)
                val demoUiState =
                    DemoUiState(finalList)
                _uiState.update { demoUiState }


            } catch (e: Exception) {
                e.printStackTrace()
                PrintLogs.printE("Network exception: ${e.message}")
            }


        }


    }


}


data class DemoUiState(

    val list: List<VedioidandVedioItem> = emptyList(),
)

data class VedioidandVedioItem(
    val vedioid: String = "",
    val vedioItem: VideoItem? = null,
)
