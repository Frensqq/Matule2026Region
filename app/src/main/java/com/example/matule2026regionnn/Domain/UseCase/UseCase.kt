package com.example.matule2026regionnn.Domain.UseCase

import com.example.networklibrary.domain.model.ConfirmPasswordReset
import com.example.networklibrary.domain.model.NetworkResult
import com.example.networklibrary.domain.model.OTPRequest
import com.example.networklibrary.domain.model.OTPResponse
import com.example.networklibrary.domain.model.OTPResponses
import com.example.networklibrary.domain.model.PassReset
import com.example.networklibrary.domain.model.Product
import com.example.networklibrary.domain.model.Project
import com.example.networklibrary.domain.model.RequestAuth
import com.example.networklibrary.domain.model.RequestCart
import com.example.networklibrary.domain.model.RequestOrder
import com.example.networklibrary.domain.model.RequestProject
import com.example.networklibrary.domain.model.RequestProjectImage
import com.example.networklibrary.domain.model.RequestRegister
import com.example.networklibrary.domain.model.RequestUser
import com.example.networklibrary.domain.model.ResponseAuth
import com.example.networklibrary.domain.model.ResponseCart
import com.example.networklibrary.domain.model.ResponseOrder
import com.example.networklibrary.domain.model.ResponseProducts
import com.example.networklibrary.domain.model.ResponseRegister
import com.example.networklibrary.domain.model.ResponsesCart
import com.example.networklibrary.domain.model.ResponsesNews
import com.example.networklibrary.domain.model.ResponsesOrders
import com.example.networklibrary.domain.model.ResponsesProject
import com.example.networklibrary.domain.model.User
import com.example.networklibrary.domain.model.UsersAuth
import com.example.networklibrary.domain.repository.PBRepository

class UseCase(private val Repository: PBRepository) {

     suspend fun registration(request: RequestRegister): NetworkResult<ResponseRegister> {
         return Repository.registration(request)
     }

     suspend fun viewUser(idUser: String): NetworkResult<User> {
         return Repository.viewUser(idUser)
     }

     suspend fun redactProfile(idUser: String, request: RequestUser): NetworkResult<User>{
         return Repository.redactProfile(idUser, request)
     }
     suspend fun authorizationUser(request: RequestAuth): NetworkResult<ResponseAuth>
         { return Repository.authorizationUser(request) }

     suspend fun returnIdToken(token: String): NetworkResult<UsersAuth>
         { return Repository.returnIdToken(token) }

     suspend fun deleteUser(idToken: String): NetworkResult<Unit>
         { return Repository.deleteUser(idToken) }

     suspend fun promoAndNews(): NetworkResult<ResponsesNews>
         { return Repository.promoAndNews() }

     suspend fun listProduct(filter: String?): NetworkResult<ResponseProducts>
         { return Repository.listProduct(filter) }

     suspend fun descriptionProduct(idProduct: String): NetworkResult<Product>
         { return Repository.descriptionProduct(idProduct) }

     suspend fun listProject(filter: String?): NetworkResult<ResponsesProject>
         { return Repository.listProject(filter) }

     suspend fun createProject(request: RequestProjectImage): NetworkResult<Project>
         { return Repository.createProjectWithImage(request) }

     suspend fun listBucket(filter: String?): NetworkResult<ResponsesCart>
         {return  Repository.listBucket(filter) }
     suspend fun createBucket(request: RequestCart): NetworkResult<ResponseCart>
         { return Repository.createBucket(request) }

     suspend fun deleteBucket(id: String): NetworkResult<Unit>
         { return  Repository.deleteBucket(id) }

     suspend fun redactBucket(idBucket: String, request: RequestCart): NetworkResult<ResponseCart>
         {return  Repository.redactBucket(idBucket, request) }

     suspend fun listOrders(filter: String?): NetworkResult<ResponsesOrders>
         {return   Repository.listOrders(filter) }
     suspend fun createOrder(request: RequestOrder): NetworkResult<ResponseOrder>
         {return   Repository.createOrder(request) }

     suspend fun logout(token:String, idToken: String): NetworkResult<Unit>
         {return   Repository.logout(token,idToken ) }

     suspend fun OTPAuth(request: OTPRequest): NetworkResult<OTPResponses>
        {return  Repository.OTPAuth(request)}

     suspend fun OTPRequest(request: PassReset): NetworkResult<OTPResponse>
         {return  Repository.OTPRequest(request) }

    suspend fun PasswordReset(request: PassReset): NetworkResult<Unit>
    {return  Repository.ResetPass(request) }

    suspend fun ConfirmPasswordReset(request: ConfirmPasswordReset): NetworkResult<Unit>
    {return  Repository.ConfirmResetPass(request) }

}