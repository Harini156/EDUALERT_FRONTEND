package com.saveetha.edualert

import com.saveetha.edualert.models.Receivedmsg
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.http.*

interface ApiService {

    @FormUrlEncoded
    @POST("api/register.php")
    fun registerUser(
        @Field("name") name: String,
        @Field("email") email: String,
        @Field("password") password: String,
        @Field("cpassword") cpassword: String,
        @Field("usertype") usertype: String,
        @Field("dept") department: String? = null,
        @Field("year") year: String? = null
    ): Call<RegisterResponse>

    // Save Student Details
    @FormUrlEncoded
    @POST("api/student_details.php")
    fun saveStudentDetails(
        @Field("user_id") user_id: String,
        @Field("dob") dob: String,
        @Field("gender") gender: String,
        @Field("blood_group") blood_group: String,
        @Field("department") department: String,
        @Field("year") year: String,
        @Field("cgpa") cgpa: String,
        @Field("backlogs") backlogs: String,
        @Field("stay_type") stay_type: String,
        @Field("phone") phone: String,
        @Field("address") address: String
    ): Call<GenericResponse>

    // Save Staff Details
    @FormUrlEncoded
    @POST("api/staff_details.php")
    fun saveStaffDetails(
        @Field("user_id") user_id: String,
        @Field("dob") dob: String,
        @Field("staff_type") staff_type: String,
        @Field("department") department: String? = null,
        @Field("designation") designation: String? = null,
        @Field("phone") phone: String,
        @Field("address") address: String
    ): Call<GenericResponse>

    // ------------------------------
    // Reset Password APIs
    // ------------------------------

    @FormUrlEncoded
    @POST("api/send_otp.php")
    fun sendOtp(
        @Field("email") email: String
    ): Call<GenericResponse>

    @FormUrlEncoded
    @POST("api/reset_password.php")
    fun resetPassword(
        @Field("email") email: String,
        @Field("otp") otp: String,
        @Field("new_password") newPassword: String
    ): Call<GenericResponse>


    // ------------------------------
    // ✅ New: Send Message API
    // ------------------------------
    @Multipart
    @POST("api/adminsendmsg.php")
    fun sendMessage(
        @Part("title") title: RequestBody,
        @Part("content") content: RequestBody,
        @Part("recipient_type") recipientType: RequestBody,

        // optional filters
        @Part("department") department: RequestBody? = null,
        @Part("staff_type") staffType: RequestBody? = null,
        @Part("designation") designation: RequestBody? = null,
        @Part("year") year: RequestBody? = null,
        @Part("stay_type") stayType: RequestBody? = null,
        @Part("gender") gender: RequestBody? = null,
        @Part("cgpa") cgpa: RequestBody? = null,
        @Part("backlogs") backlogs: RequestBody? = null,

        // attachment (optional)
        @Part attachment: MultipartBody.Part? = null
    ): Call<MessageResponse>


    @FormUrlEncoded
    @POST("api/change_password.php")
    fun changePassword(
        @Field("email") email: String,
        @Field("old_password") oldPassword: String,
        @Field("new_password") newPassword: String
    ): Call<ChangePasswordResponse>


    // ✅ Fetch Sent Messages
    @GET("api/adminsent.php")
    fun getMessages(): Call<GetMessagesResponse>

    @FormUrlEncoded
    @POST("api/admindelete.php")
    fun deleteMessage(
        @Field("id") messageId: Long,
        @Field("usertype") userType: String
    ): Call<DeleteMessageResponse>

    @Multipart
    @POST("api/hodsendmessage.php")
    fun sendMessages(
        @Part("title") title: RequestBody,
        @Part("content") content: RequestBody,
        @Part("recipient_type") recipientType: RequestBody,
        @Part("department") department: RequestBody?,
        @Part("year") year: RequestBody?,
        @Part("designation") designation: RequestBody?,
        @Part attachment: MultipartBody.Part?
    ): Call<HodMessageResponse>

    @GET("api/staffsentmsg.php") // Your PHP file endpoint
    fun getStaffMessages(): Call<StaffMessagesResponse>


    @GET("api/gethodmsg.php")   // your PHP backend
    fun getReceivedMessages(
        @Query("user_type") userType: String,
        @Query("department") department: String?,
        @Query("year") year: String?,
        @Query("designation") designation: String?
    ): Call<List<Receivedmsg>>

    @FormUrlEncoded
    @POST("api/staff_details.php")
    fun getStaffDetails(
        @Field("user_id") userId: String
    ): Call<StaffDetailsResponse>
}
