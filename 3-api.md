**Mobile Development 2024/25 Portfolio**
# API Description

Student ID: `23024404`

# User Interface (UI)

My app utilises _Views_ for the UI, as opposed to _Jetpack Compose_, as I have more experience with _Views_ from this semester. _Views_ allow the use of _RecyclerViews_, which are extremely optimised for large lists of data, such as tournament results, compared to _Jetpack's_ LazyColumn which is still evolving performance-wise.

I use _RecyclerView_ to dynamically display the list of active tournaments, and allow the user to smoothly scroll through these. The use of a _RecyclerView_ is very performance efficient and ensures minimal memory usage. 

I implement a _BottomNavigationView_ to facilitate seamless navigation between between Home and Settings, without losing a user's place on either section. An app drawer is slower as it requires a button press or swipe to open. A _BottomNavigationView_ also follows Google's Material Design guidelines, being very intuitive for users.

# Data Storage

For persistent settings (namely dark mode and notification preferences), I utilise _Preferences DataStore_, which is a modern storage solution recommended to be used instead of _SharedPreferences_. _Preferences DataStore_ is optimised for small, simple datasets, such as those that will be found within my app.

# Network

Tournament data retrieved from the Lichess API using _Retrofit_, which automatically converts JSON responses into Kotlin objects using _Retrofit's_ _converter-gson_ class. The _Retrofit_ library is the Android Developers (https://developer.android.com/) recommended way to accomplish this, as opposed to _Volley_, as it efficiently processes large API responses (namely detailed tournament data) and supports coroutines, preventing API calls from blocking the main thread, ensuring smooth UI performance.

# Notifications

Notifications can be managed and displayed using Android's _NotificationManager_, which is the Android Developers recommended way of handling notifications. An Android _WorkManager_ may be needed to handle tasks in the background such as fetching updated tournament results.