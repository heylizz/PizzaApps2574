package com.example.pizzaapps2574.client

import com.example.pizzaapps2574.response.account.LoginResponse
import com.example.pizzaapps2574.response.food.FoodResult
import retrofit2.Call
import retrofit2.http.*

interface Api {

    // ===== LOGIN =====
    @FormUrlEncoded
    @POST("account/login")
    fun login(
        @Field("username") username: String,
        @Field("password") password: String
    ): Call<LoginResponse>

    // ===== GET FOOD =====
    @GET("food")
    fun getFood(): Call<FoodResult>

    @FormUrlEncoded
    @POST("account/update")
    fun updateAccount(
        @Field("username") username: String,
        @Field("name") name: String,
        @Field("email") email: String
    ): Call<LoginResponse>
}
