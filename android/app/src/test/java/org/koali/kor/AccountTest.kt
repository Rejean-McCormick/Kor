package org.koali.kor
import org.junit.Assert.*
import org.junit.Test
class AccountTest {
    @Test fun cacheIdentityIsUnambiguousAndScoped() {
        assertNotEquals(accountKey("tenant-a", "alice"), accountKey("tenant-b", "alice"))
        assertNotEquals(accountKey("tenant-a", "alice"), accountKey("tenant-a", "bob"))
        assertEquals(accountKey("a", "b"), accountKey("a", "b"))
        assertNotEquals(accountKey("a\u0000b", "c"), accountKey("a", "b\u0000c"))
    }
}
