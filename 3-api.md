**Mobile Development 2024/25 Portfolio**
# API Description

Student ID: `23024404`

# User Interface

My app employs the use of _Views_ for the creation of the user interface, as opposed to similar frameworks such as _Jetpack Compose_, simply because I have gained more experience using and creating _Views_ over the course of the semester. 

I employ the use of _RecyclerView_ to allow me to dynamically display the list of active tournaments, and allow the user to scroll through these. The use of a _RecyclerView_ is fairly performance efficient. 

I also employ the use of a _BottomNavigationView_ to facilitate navigation between varying sections of my app, e.g. the home and settings pages.

I utilise _Fragments_ which extend the _View_ system and allow me to manage multiple screens within a single activity.

# Data Storage

For persistent settings (namely dark mode and notification preferences), I am planning to use _DataStore_, which is a modern storage solution recommended to be used instead of _SharedPreferences_. _DataStore_ is ideal for small, simple datasets, such as those that will be found within my app.

# Network

Tournament data and details is currently retrieved from the Lichess API, using the _Retrofit_ library. The JSON data that is fetched from this API endpoint is parsed using _Retrofit's_ _converter-gson_ class by converting the JSON response data into Kotlin objects. The _Retrofit_ library is the recommended way to accomplish this.

# Notifications

Notifications can be managed and displayed using Android's _NotificationManager_, which is the recommended way of handling notifications. An Android _WorkManager_ may be needed to handle tasks in the background such as fetching updated tournament results.

<!--
Here are my thoughts, I hope they are useful as you move towards completing your portfolio: 
- On the use of Views based activities... yes, I think your rationale makes very good from a practical perspective, but I think it'd be better to have a more technical argument if you can. Is there anything about your project that is particularly well suited to Views (you're using RecyclerView, for instance). Otherwise, I might suggest dropping this out and focusing on other decisions that you've made?
- The explanation of ReyclerView makes sense, although it's a little tricky to justify in some ways because for Views there's not really a sensible alternative!
- BottomNavigationView is a reasonable choice, but what were the other choices here? How else could navigation happen, and why was BottomNavigationView the best choice for your use case (rather, than, say, app drawer?) Comparisons help to show your broader knowledge of the API and demonstrates your ability to match things up to your use cases.
- Really good to see SharedPrefs in the bin, yes, DataStore Prefs (be specific) all the way.
- Who recommends Retrofit? Can you tie its benefits more closely to your use case? (Why is it better over, say, Volley?)
-->