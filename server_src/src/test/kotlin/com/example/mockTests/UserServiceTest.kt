//package com.example.mockTests
//
//import com.example.datasource.local.service.UserService
//import com.example.domain.repository.UserRepository
//import com.example.domain.model.User
//import io.mockk.mockk
//import io.mockk.every
//import io.mockk.impl.annotations.MockK
//
//import org.junit.Assert
//import org.junit.Test
//
//
//class UserServiceTest {
//    @Test
//    fun testLoginSuccess() {
//        val correctUserId = 1
//
//        @MockK
//        val repository = mockk<UserRepository>()
//        every { repository.getUserByEmailAndPassword("yurchenkomika@yandex.ru", "12345") } returns correctUserId
//        val service = UserService(repository)
//
//        val result = service.login("yurchenkomika@yandex.ru", "12345")
//        Assert.assertEquals(result, correctUserId)
//    }
//
//    @Test
//    fun testLoginFail() {
//        val errorUserId = -1
//
//        @MockK
//        val repository = mockk<UserRepository>()
//        every { repository.getUserByEmailAndPassword("yurchenkomika@yandex.ru", "12345") } returns errorUserId
//        val service = UserService(repository)
//
//        val result = service.login("yurchenkomika@yandex.ru", "12345")
//        Assert.assertEquals(result, errorUserId)
//    }
//
//    @Test
//    fun testRegisterSuccess() {
//        val correctUserId = 1
//        val error = -1
//
//        @MockK
//        val repository = mockk<UserRepository>()
//        every { repository.getUserByEmail("yurchenkomika@yandex.ru") } returns error
//        every { repository.getUserByPhoneNumber("+79991112233") } returns error
//        every {
//            repository.createUser(
//                "Misha",
//                "Yurchenko",
//                "yurchenkomika@yandex.ru",
//                "+79991112233",
//                "lololo")
//        } returns correctUserId
//        val service = UserService(repository)
//
//        val result = service.register("Misha",
//            "Yurchenko",
//            "yurchenkomika@yandex.ru",
//            "+79991112233",
//            "lololo")
//        Assert.assertEquals(result, correctUserId)
//    }
//
//    @Test
//    fun testRegisterFail() {
//        val correctUserId = 1
//        val error = -1
//
//        @MockK
//        val repository = mockk<UserRepository>()
//        every { repository.getUserByEmail("yurchenkomika@yandex.ru") } returns correctUserId
//        every { repository.getUserByPhoneNumber("+79991112233") } returns error
//        every {
//            repository.createUser(
//                "Misha",
//                "Yurchenko",
//                "yurchenkomika@yandex.ru",
//                "+79991112233",
//                "lololo")
//        } returns correctUserId
//        val service = UserService(repository)
//
//        val result = service.register("Misha",
//            "Yurchenko",
//            "yurchenkomika@yandex.ru",
//            "+79991112233",
//            "lololo")
//        Assert.assertEquals(result, error)
//    }
//
//    @Test
//    fun testUpdateUserSuccess() {
//        val correctUserId = 1
//
//        @MockK
//        val repository = mockk<UserRepository>()
//        every {
//            repository.updateUser(
//                10,
//                "Misha",
//                "Yurchenko")
//        } returns correctUserId
//        val service = UserService(repository)
//
//        val result = service.updateUser(10, "Misha", "Yurchenko")
//        Assert.assertEquals(result, correctUserId)
//    }
//
//    @Test
//    fun testUpdateUserFail() {
//        val errorUserId = -1
//
//        @MockK
//        val repository = mockk<UserRepository>()
//        every {
//            repository.updateUser(
//                -1,
//                "Misha",
//                "Yurchenko")
//        } returns errorUserId
//        val service = UserService(repository)
//
//        val result = service.updateUser(-1, "Misha", "Yurchenko")
//        Assert.assertEquals(result, errorUserId)
//    }
//
//    @Test
//    fun testDeleteUserSuccess() {
//        val correctUserId = 1
//
//        @MockK
//        val repository = mockk<UserRepository>()
//        every { repository.deleteUser(10) } returns correctUserId
//        val service = UserService(repository)
//
//        val result = service.deleteUser(10)
//        Assert.assertEquals(result, correctUserId)
//    }
//
//    @Test
//    fun testDeleteUserFail() {
//        val errorUserId = -1
//
//        @MockK
//        val repository = mockk<UserRepository>()
//        every { repository.deleteUser(-10) } returns errorUserId
//        val service = UserService(repository)
//
//        val result = service.deleteUser(-10)
//        Assert.assertEquals(result, errorUserId)
//    }
//
//    @Test
//    fun testGetUsersSuccess() {
//        val correctUserList = listOf<User>()
//
//        @MockK
//        val repository = mockk<UserRepository>()
//        every { repository.getUsers() } returns correctUserList
//        val service = UserService(repository)
//
//        val result = service.getUsers()
//        Assert.assertEquals(result, correctUserList)
//    }
//
//    @Test
//    fun testGetUserByIdSuccess() {
//        val correctUser = User()
//
//        @MockK
//        val repository = mockk<UserRepository>()
//        every { repository.getUserById(5) } returns correctUser
//        val service = UserService(repository)
//
//        val result = service.getUserById(5)
//        Assert.assertEquals(result, correctUser)
//    }
//
//    @Test
//    fun testGetUserByIdFail() {
//        val errorUser = null
//
//        @MockK
//        val repository = mockk<UserRepository>()
//        every { repository.getUserById(10) } returns errorUser
//        val service = UserService(repository)
//
//        val result = service.getUserById(10)
//        Assert.assertEquals(result, errorUser)
//    }
//}