package com.example.githubclient.github.data.remote.network

import com.example.githubclient.github.data.remote.api.GithubApi
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {
    private fun getInstance(): Retrofit = Retrofit.Builder()
        .baseUrl(GithubApi.BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val githubApi: GithubApi by lazy {
        getInstance().create(GithubApi::class.java)
    }
}