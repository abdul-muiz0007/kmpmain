package com.example.kmpmain

import com.example.kmpmain.data.repository.LeadsRepositoryImpl
import com.example.kmpmain.domain.model.Lead
import com.example.kmpmain.domain.repository.LeadsRepository
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertTrue

class LeadRepositoryTest {

    private lateinit var repository: LeadsRepository

    @BeforeTest
    fun setup() {
        repository = LeadsRepositoryImpl()
    }

    @Test
    fun `TC01 - create lead should return success`() {
        // Arrange
        val lead = Lead(
            id = "1",
            name = "John Doe",
            company = "Google",
            status = "New",
            contactDate = null,
            assignedTo = null
        )

        // Act
        val result = repository.createLead(lead)

        // Assert
        assertTrue(result.isSuccess)
    }

}