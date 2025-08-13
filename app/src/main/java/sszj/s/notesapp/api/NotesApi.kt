package sszj.s.notesapp.api

import retrofit2.Response
import retrofit2.http.*
import sszj.s.notesapp.models.GetNotes

data class ApiResponse(
    val success: Boolean,
    val message: String? = null,
    val id: Int? = null
)

interface NotesApi {

    // READ
    @GET("notes_list.php")
    suspend fun getNotes(): Response<GetNotes>

    // CREATE
    @FormUrlEncoded
    @POST("notes_create.php")
    suspend fun createNote(
        @Field("title") title: String,
        @Field("content") content: String
    ): Response<ApiResponse>

    // UPDATE
    @FormUrlEncoded
    @POST("notes_update.php")
    suspend fun updateNote(
        @Field("id") id: Int,
        @Field("title") title: String,
        @Field("content") content: String
    ): Response<ApiResponse>

    // DELETE (soft)
    @FormUrlEncoded
    @POST("notes_delete.php")
    suspend fun deleteNote(
        @Field("id") id: Int
    ): Response<ApiResponse>
}
