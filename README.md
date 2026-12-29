# YouTube Video Search App

 1. Project Overview
YouTube Video Search App is an Android application developed using Java and XML.

The application allows users to search for YouTube videos by entering a keyword. It retrieves video information from the YouTube Data API and displays the results in a RecyclerView.

2. Project Features
- Search for YouTube videos using keywords.
- Display video thumbnails.
- Display video titles and descriptions.
- Show channel names and publishing dates.
- Sort search results by:
  - Relevance
  - View Count
  - Rating
  - Date
- Show a loading indicator while fetching data.
- Display a message when no videos are found.
- Handle API and network errors.

 3. Project Structure

 MainActivity.java
The main screen of the application.

It is responsible for:
- Initializing ViewBinding.
- Setting up the RecyclerView.
- Handling the Search button click.
- Reading the selected sorting option from the Spinner.
- Sending search requests using Retrofit.
- Displaying results and handling loading, empty, and error states.

 Video.java
A model class that represents a single video.

It stores the video information:
- Title
- Description
- Channel title
- Publish time
- Thumbnail URL

 VideoAdapter.java
Connects the video data to the RecyclerView.

It is responsible for:
- Creating video item views.
- Displaying video information.
- Loading video thumbnails using Glide.

 YouTubeApi.java
An interface that defines the YouTube API search request.

It uses Retrofit annotations to specify the API endpoint and request parameters, such as the search query, maximum results, sorting order, and API key.

### SearchResponse.java
Represents the JSON response returned by the YouTube Data API.

It contains the video items and their details, including video IDs, snippets, titles, descriptions, channel names, publishing dates, and thumbnails.

 activity_main.xml
Defines the main screen layout.

It contains:
- Search EditText
- Search Button
- Sorting Spinner
- ProgressBar
- Empty state TextView
- RecyclerView

 item_video.xml
Defines the layout of a single video item displayed in the RecyclerView.

It contains:
- Video thumbnail
- Video title
- Video description
- Channel name
- Publishing date

 strings.xml
Stores application string resources.

It contains the sorting options displayed in the Spinner.

### AndroidManifest.xml
Contains important application configuration, including the INTERNET permission required to connect to the YouTube Data API.

4. Technologies and Libraries Used
- RecyclerView: Used to display search results in a scrollable list.
- Retrofit: Used to send API requests and receive responses.
- Gson Converter: Used to convert JSON responses into Java objects.
- Glide: Used to load video thumbnails from URLs.
- YouTube Data API v3: Used to retrieve YouTube video search results.

## 5. How the Application Works

1. The user enters a search keyword.
2. The user selects a sorting option.
3. The application sends a request to the YouTube Data API using Retrofit.
4. The API returns video information in JSON format.
5. Gson converts the response into Java objects.
6. The application stores the video information in an ArrayList.
7. VideoAdapter displays the results in the RecyclerView.
8. Glide loads the video thumbnails.
9. The application displays a message if no videos are found or an error occurs.
