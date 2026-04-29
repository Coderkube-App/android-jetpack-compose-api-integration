package com.composeapiintegration.app.data.models

import com.google.gson.annotations.SerializedName

data class MovieDetailDto(
    @SerializedName("adult") val adult: Boolean = false,
    @SerializedName("backdrop_path") val backdropPath: String? = "",
    @SerializedName("belongs_to_collection") val belongsToCollection: BelongsToCollectionDto? = null,
    @SerializedName("budget") val budget: Int = 0,
    @SerializedName("genres") val genres: List<GenreDto> = listOf(),
    @SerializedName("homepage") val homepage: String = "",
    @SerializedName("id") val id: Int = 0,
    @SerializedName("imdb_id") val imdbId: String = "",
    @SerializedName("original_language") val originalLanguage: String = "",
    @SerializedName("original_title") val originalTitle: String = "",
    @SerializedName("overview") val overview: String = "",
    @SerializedName("popularity") val popularity: Double = 0.0,
    @SerializedName("poster_path") val posterPath: String? = "",
    @SerializedName("production_companies") val productionCompanies: List<ProductionCompanyDto> = listOf(),
    @SerializedName("production_countries") val productionCountries: List<ProductionCountryDto> = listOf(),
    @SerializedName("release_date") val releaseDate: String = "",
    @SerializedName("revenue") val revenue: Int = 0,
    @SerializedName("runtime") val runtime: Int = 0,
    @SerializedName("spoken_languages") val spokenLanguages: List<SpokenLanguageDto> = listOf(),
    @SerializedName("status") val status: String = "",
    @SerializedName("status_message") val statusMessage: String? = "",
    @SerializedName("tagline") val tagline: String = "",
    @SerializedName("title") val title: String = "",
    @SerializedName("video") val video: Boolean = false,
    @SerializedName("vote_average") val voteAverage: Double = 0.0,
    @SerializedName("vote_count") val voteCount: Int = 0
)

data class GenreDto(
    @SerializedName("id") val id: Int = 0,
    @SerializedName("name") val name: String = ""
)

data class BelongsToCollectionDto(
    @SerializedName("backdrop_path") val backdropPath: String? = "",
    @SerializedName("id") val id: Int = 0,
    @SerializedName("name") val name: String = "",
    @SerializedName("poster_path") val posterPath: String? = ""
)

data class ProductionCompanyDto(
    @SerializedName("id") val id: Int = 0,
    @SerializedName("logo_path") val logoPath: String? = "",
    @SerializedName("name") val name: String = "",
    @SerializedName("origin_country") val originCountry: String = ""
)

data class ProductionCountryDto(
    @SerializedName("iso_3166_1") val iso31661: String = "",
    @SerializedName("name") val name: String = ""
)

data class SpokenLanguageDto(
    @SerializedName("english_name") val englishName: String = "",
    @SerializedName("iso_639_1") val iso6391: String = "",
    @SerializedName("name") val name: String = ""
)
