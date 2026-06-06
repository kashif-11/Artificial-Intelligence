package com.example.theskill_exchangenetwork;

import java.util.HashMap;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface ApiService {

    // =========================================================================
    // NETWORK BASE URL CONFIGURATION
    // =========================================================================
    // LIVE CLOUD URL DEPLOYED ON PYTHONANYWHERE
    String BASE_URL = "http://kashifiqbal.pythonanywhere.com/";

    // PREVIOUS LOCAL TESTING IP
    // String BASE_URL = "http://10.104.9.157:5000/";

    // =========================================================================
    // ENDPOINTS FOR SKILL EXCHANGE ROUTING PIPELINE
    // =========================================================================

    @POST("api/register")
    Call<Void> registerUser(@Body HashMap<String, Object> map);

    @POST("api/login")
    Call<LoginResponse> loginUser(@Body HashMap<String, String> map);

    @GET("api/matches")
    Call<List<MatchModel>> getMatches(@Query("email") String email);

    @GET("api/search")
    Call<List<MatchModel>> searchSkills(@Query("keyword") String keyword);

    @POST("api/update_profile")
    Call<Void> updateProfile(@Body HashMap<String, Object> map);

    @GET("api/get_messages")
    Call<List<ChatModel>> getMessages(@Query("sender") String sender, @Query("receiver") String receiver);

    @POST("api/send_message")
    Call<Void> sendMessage(@Body HashMap<String, String> map);
}