package com.example.expensetracker

import com.example.expensetracker.domain.BudgetService
import com.example.expensetracker.domain.SessionStore
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test
import org.mockito.InjectMocks
import org.mockito.Mock
import org.mockito.Mockito.`when`
import org.mockito.Mockito.verify
import org.mockito.Mockito.verifyNoInteractions
import org.mockito.MockitoAnnotations

/**
 * Lab 06 — Mockito على كود حقيقي من التطبيق.
 *
 * [SessionStore] بيتعمل عليه Mock، و[BudgetService] بيتعمل عليه Inject
 * من الـ constructor — نفس نمط UserRepository/UserService في اللاب.
 */
class BudgetServiceTest {

    @Mock
    private lateinit var store: SessionStore

    @InjectMocks
    private lateinit var service: BudgetService

    private lateinit var mocks: AutoCloseable

    @Before
    fun setUp() {
        // Lab 06: "MockitoAnnotations.openMocks(this) initializes all @Mock fields"
        mocks = MockitoAnnotations.openMocks(this)
    }

    @After
    fun tearDown() {
        mocks.close()
    }

    @Test
    fun `saves a valid budget`() {
        val error = service.setBudget("1000")

        assertNull("valid budget must not return an error", error)
        verify(store).saveBudget(1000.0)
    }

    @Test
    fun `accepts commas as decimal separator`() {
        val error = service.setBudget("1200,75")

        assertNull(error)
        verify(store).saveBudget(1200.75)
    }

    @Test
    fun `rejects zero budget and never touches the store`() {
        val error = service.setBudget("0")

        assertNotNull(error)
        assertEquals("Enter a budget greater than 0", error)
        verifyNoInteractions(store)
    }

    @Test
    fun `rejects negative budget`() {
        assertNotNull(service.setBudget("-50"))
        verifyNoInteractions(store)
    }

    @Test
    fun `rejects empty and garbage input`() {
        assertNotNull(service.setBudget(""))
        assertNotNull(service.setBudget("   "))
        assertNotNull(service.setBudget("abc"))
        verifyNoInteractions(store)
    }

    @Test
    fun `returns budget from the store`() {
        // Lab 06: when(...).thenReturn(...)
        `when`(store.budgetFor("nour")).thenReturn(1500.0)

        assertEquals(1500.0, service.currentBudget("nour"), 0.001)
        verify(store).budgetFor("nour")
    }
}
