package com.example.directorycountry.data

import com.example.directorycountry.BuildConfig
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Query

interface CountriesApiService {

    @GET("countries/v5")
    suspend fun getCountriesPage(
        @Header("Authorization") authHeader: String = "Bearer rc_live_619d10a1e7a641998ae5944a632f63fc",
        @Query("limit") limit: Int = 50,
        @Query("offset") offset: Int = 0,
        @Query("response_fields") fields: String =
            "uuid,names.common,names.official,names.native.rus,names.translations.rus," +
                    "codes.alpha_3,capitals,flag.url_png,region,subregion,borders," +
                    "calling_codes,currencies,government_type,links.wikipedia,population,area,languages"
    ): CountryAll
}

