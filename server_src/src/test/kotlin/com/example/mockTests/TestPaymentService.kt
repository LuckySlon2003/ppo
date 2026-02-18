//package com.example.mockTests
//
//import com.example.domain.model.Payment
//import com.example.datasource.local.service.PaymentService
//import com.example.domain.repository.PaymentRepository
//import io.mockk.mockk
//import io.mockk.every
//import io.mockk.impl.annotations.MockK
//
//import org.junit.Assert
//import org.junit.Test
//
//class TestPaymentService {
//    @Test
//    fun testAddPaymentSuccess() {
//        val correctPaymentId = 1
//
//        @MockK
//        val paymentRepository = mockk<PaymentRepository>()
//
//        every { paymentRepository.createPayment("awaiting payment", 10000.99) } returns correctPaymentId
//
//        val service = PaymentService(paymentRepository)
//
//        val result = service.addPayment("awaiting payment", 10000.99)
//        Assert.assertEquals(result, correctPaymentId)
//    }
//
//    @Test
//    fun testAddPaymentFail() {
//        val errorPaymentId = -1
//
//        @MockK
//        val paymentRepository = mockk<PaymentRepository>()
//
//        every { paymentRepository.createPayment("awaiting payment", 10000.99) } returns errorPaymentId
//
//        val service = PaymentService(paymentRepository)
//
//        val result = service.addPayment("awaiting payment", 10000.99)
//        Assert.assertEquals(result, errorPaymentId)
//    }
//
//    @Test
//    fun testUpdatePaymentSuccess() {
//        val correctPaymentId = 1
//        val correctPayment = Payment()
//
//        @MockK
//        val paymentRepository = mockk<PaymentRepository>()
//
//        every { paymentRepository.getPaymentById(10) } returns correctPayment
//        every { paymentRepository.updatePayment(10) } returns correctPaymentId
//
//        val service = PaymentService(paymentRepository)
//
//        val result = service.updatePayment(10)
//        Assert.assertEquals(result, correctPaymentId)
//    }
//
//    @Test
//    fun testUpdatePaymentFail() {
//        val errorPaymentId = -1
//        val errorPayment = null
//
//        @MockK
//        val paymentRepository = mockk<PaymentRepository>()
//
//        every { paymentRepository.getPaymentById(10) } returns errorPayment
//        every { paymentRepository.updatePayment(10) } returns errorPaymentId
//
//        val service = PaymentService(paymentRepository)
//
//        val result = service.updatePayment(10)
//        Assert.assertEquals(result, errorPaymentId)
//    }
//
//    @Test
//    fun testDeletePaymentSuccess() {
//        val correctPaymentId = 1
//        val correctPayment = Payment()
//
//        @MockK
//        val paymentRepository = mockk<PaymentRepository>()
//
//        every { paymentRepository.getPaymentById(10) } returns correctPayment
//        every { paymentRepository.deletePayment(10) } returns correctPaymentId
//
//        val service = PaymentService(paymentRepository)
//
//        val result = service.deletePayment(10)
//        Assert.assertEquals(result, correctPaymentId)
//    }
//
//    @Test
//    fun testDeletePaymentFail() {
//        val incorrectPaymentId = -1
//        val incorrectPayment = null
//
//        @MockK
//        val paymentRepository = mockk<PaymentRepository>()
//
//        every { paymentRepository.getPaymentById(10) } returns incorrectPayment
//        every { paymentRepository.deletePayment(10) } returns incorrectPaymentId
//
//        val service = PaymentService(paymentRepository)
//
//        val result = service.deletePayment(10)
//        Assert.assertEquals(result, incorrectPaymentId)
//    }
//
//    @Test
//    fun testGetPaymentsSuccess() {
//        val correctPaymentsList = listOf<Payment>()
//
//        @MockK
//        val paymentRepository = mockk<PaymentRepository>()
//
//        every { paymentRepository.getPayments() } returns correctPaymentsList
//
//        val service = PaymentService(paymentRepository)
//
//        val result = service.getPayments()
//        Assert.assertEquals(result, correctPaymentsList)
//    }
//
//    @Test
//    fun testGetPaymentByIdSuccess() {
//        val correctPayment = Payment()
//
//        @MockK
//        val paymentRepository = mockk<PaymentRepository>()
//
//        every { paymentRepository.getPaymentById(10) } returns correctPayment
//
//        val service = PaymentService(paymentRepository)
//
//        val result = service.getPaymentById(10)
//        Assert.assertEquals(result, correctPayment)
//    }
//
//    @Test
//    fun testGetPaymentByIdFail() {
//        val incorrectPayment = null
//
//        @MockK
//        val paymentRepository = mockk<PaymentRepository>()
//
//        every { paymentRepository.getPaymentById(10) } returns incorrectPayment
//
//        val service = PaymentService(paymentRepository)
//
//        val result = service.getPaymentById(10)
//        Assert.assertEquals(result, incorrectPayment)
//    }
//}