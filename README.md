# easylog-android-client-library
**UNDER DEVELOPMENT!!!**

In order to use **EasyLog**, you have to import this library into your Android app:

> ```
> implementation("com.github.peter-szrnka:easylog-android-client-library:0.0.2")
> ```

Next, you have to set it up. Open your activity and add the following code parts:

> ```kotlin
> lateinit var easyLogClient: EasyLogClient
> 
> onCreate() {
> (...)
> easyLogClient = EasyLogClient(this,
>          EasyLogClientConfig(
>              serviceType = "_easyLog._tcp.",
>              serviceName = "EasyLogService"
>          )
>      )
>      easyLogClient.start()
> (...)
> }
> ```

> ```kotlin
> override fun onResume() {
> super.onResume()
> easyLogClient.resume()
> }
> ```

> ```kotlin
> override fun onPause() {
> super.onPause()
> easyLogClient.pause()
> }
> ```

To log any message:

> ```
> EasyLog.d(LOG_TAG,"Update flow completed successfully")
> ```
