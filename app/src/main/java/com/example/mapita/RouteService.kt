package com.example.mapita

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

data class RouteResponse(
    val routes: List<Route>
)

data class Route(
    val geometry: String,
    val duration: Double,
    val distance: Double
)

interface RouteService {
    @GET("route/v1/driving/{coordinates}")
    suspend fun getRoute(
        @Path("coordinates") coordinates: String,
        @Query("overview") overview: String = "full",
        @Query("geometries") geometries: String = "polyline"
    ): RouteResponse
}
