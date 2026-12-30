package org.koali.kor
import org.junit.Test
import org.junit.Assert.*

class FacetThemeTest {
    @Test fun educationLinkIsExplicitAndContainsNoPrivateContext() {
        assertEquals("https://school.example/education-session", educationPortalUrl("https://school.example/education-session"))
        for(value in listOf("", "http://school.example/education-session",
            "https://school.example/education-session?actor=abc",
            "https://school.example/education-session#session=abc",
            "https://name@school.example/education-session",
            "https://school.example/elsewhere", "javascript:alert(1)")) {
            assertNull(value,educationPortalUrl(value))
        }
    }
}
