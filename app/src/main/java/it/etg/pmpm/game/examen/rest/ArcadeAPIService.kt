package it.etg.pmpm.game.examen.rest

import retrofit2.Response
import retrofit2.http.GET

interface ArcadeAPIService {
    @GET("api")
    suspend fun getJuegos(): Response<List<ArcadeLista>>
}