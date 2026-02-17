package from.scratch.hash;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.Optional;

import static org.assertj.core.api.Assertions.*;

/**
 * Tests for our revolutionary HashTable implementation.
 * Because code without tests is like a parachute that "probably works".
 */
@DisplayName("HashTable Tests - Where We Pretend to be Professional")
class HashTableTest {
    
    private HashTable<String, Integer> hashTable;
    
    /**
     * Set up a fresh hash table before each test.
     * Clean slate, fresh start, new opportunities to break things.
     */
    @BeforeEach
    void setUp() {
        hashTable = new HashTable<>();
    }
    
    @Test
    @DisplayName("New hash table should be empty - shocking revelation")
    void testNewHashTableIsEmpty() {
        assertThat(hashTable.isEmpty()).isTrue();
        assertThat(hashTable.size()).isZero();
    }
    
    @Test
    @DisplayName("Put and get actually work - who would have thought?")
    void testPutAndGet() {
        hashTable.put("one", 1);
        hashTable.put("two", 2);
        hashTable.put("three", 3);
        
        assertThat(hashTable.get("one")).isEqualTo(1);
        assertThat(hashTable.get("two")).isEqualTo(2);
        assertThat(hashTable.get("three")).isEqualTo(3);
        assertThat(hashTable.size()).isEqualTo(3);
    }
    
    @Test
    @DisplayName("Null keys are rejected - we have standards, people")
    void testNullKeyThrowsException() {
        assertThatThrownBy(() -> hashTable.put(null, 42))
            .isInstanceOf(NullPointerException.class)
            .hasMessageContaining("Null keys?");
    }
    
    @Test
    @DisplayName("Null values are fine - we're not that strict")
    void testNullValuesAreAllowed() {
        assertThatCode(() -> hashTable.put("nullable", null))
            .doesNotThrowAnyException();
        
        assertThat(hashTable.get("nullable")).isNull();
        assertThat(hashTable.containsKey("nullable")).isTrue(); // key exists, value just happens to be null
    }
    
    @Test
    @DisplayName("Updating existing key returns old value - groundbreaking stuff")
    void testUpdateExistingKey() {
        hashTable.put("answer", 42);
        Integer oldValue = hashTable.put("answer", 43);
        
        assertThat(oldValue).isEqualTo(42);
        assertThat(hashTable.get("answer")).isEqualTo(43);
        assertThat(hashTable.size()).isEqualTo(1); // Size shouldn't change
    }
    
    @Test
    @DisplayName("Remove actually removes things - mind = blown")
    void testRemove() {
        hashTable.put("delete", 999);
        assertThat(hashTable.containsKey("delete")).isTrue();
        
        Integer removed = hashTable.remove("delete");
        
        assertThat(removed).isEqualTo(999);
        assertThat(hashTable.containsKey("delete")).isFalse();
        assertThat(hashTable.size()).isZero();
    }
    
    @Test
    @DisplayName("Removing non-existent key returns null - the void stares back")
    void testRemoveNonExistentKey() {
        Integer removed = hashTable.remove("phantom");
        
        assertThat(removed).isNull();
        assertThat(hashTable.size()).isZero();
    }
    
    @Test
    @DisplayName("Clear wipes everything - scorched earth policy")
    void testClear() {
        hashTable.put("one", 1);
        hashTable.put("two", 2);
        hashTable.put("three", 3);
        
        assertThat(hashTable.size()).isEqualTo(3);
        
        hashTable.clear();
        
        assertThat(hashTable.isEmpty()).isTrue();
        assertThat(hashTable.get("one")).isNull();
        assertThat(hashTable.get("two")).isNull();
        assertThat(hashTable.get("three")).isNull();
    }
    
    @Test
    @DisplayName("Hash table resizes when needed - because growth is important")
    void testResize() {
        // Add enough elements to trigger resize (default capacity is 16, load factor 0.75)
        // So we need more than 12 elements to trigger resize
        // Let's add 20 to be sure, because overkill is underrated
        
        for (int i = 0; i < 20; i++) {
            hashTable.put("key" + i, i);
        }
        
        // All elements should still be accessible after resize
        // If they're not, well... we have bigger problems
        for (int i = 0; i < 20; i++) {
            assertThat(hashTable.get("key" + i)).isEqualTo(i);
        }
        
        assertThat(hashTable.size()).isEqualTo(20);
    }
    
    @Test
    @DisplayName("Collision handling works - because perfect hash functions don't exist")
    void testCollisionHandling() {
        // Create keys that will likely collide
        // Using simple strings with similar patterns
        hashTable.put("abc", 1);
        hashTable.put("bca", 2);
        hashTable.put("cab", 3);
        
        assertThat(hashTable.get("abc")).isEqualTo(1);
        assertThat(hashTable.get("bca")).isEqualTo(2);
        assertThat(hashTable.get("cab")).isEqualTo(3);
    }
    
    @Test
    @DisplayName("Getting non-existent key returns null - the abyss returns null")
    void testGetNonExistentKey() {
        assertThat(hashTable.get("nothere")).isNull();
    }
    
    @Test
    @DisplayName("Contains key works for existing keys - elementary, Watson")
    void testContainsKey() {
        hashTable.put("exists", 100);
        
        assertThat(hashTable.containsKey("exists")).isTrue();
        assertThat(hashTable.containsKey("notexists")).isFalse();
    }
    
    @Test
    @DisplayName("Large dataset stress test - let's see if this thing can handle it")
    void testLargeDataset() {
        int testSize = 1000;
        
        // Add 1000 entries - because we're not scared of big numbers
        for (int i = 0; i < testSize; i++) {
            hashTable.put("key" + i, i);
        }
        
        assertThat(hashTable.size()).isEqualTo(testSize);
        
        // Verify all entries are still there
        // If even one is missing, we have failed spectacularly
        for (int i = 0; i < testSize; i++) {
            assertThat(hashTable.get("key" + i))
                .as("Entry %d should exist", i)
                .isEqualTo(i);
        }
    }
    
    @Test
    @DisplayName("ToString doesn't crash - low bar, I know")
    void testToString() {
        hashTable.put("test", 42);
        
        String result = hashTable.toString();
        
        assertThat(result).isNotNull();
        assertThat(result).contains("HashTable");
        assertThat(result).contains("size=1");
    }

    // ── Null-safety tests ──────────────────────────────────────────────────

    @Test
    @DisplayName("containsKey returns true even when value is null — old impl was lying to us")
    void testContainsKeyWithNullValue() {
        hashTable.put("ghost", null);

        assertThat(hashTable.containsKey("ghost")).isTrue();  // key exists!
        assertThat(hashTable.get("ghost")).isNull();          // value happens to be null
        assertThat(hashTable.size()).isEqualTo(1);
    }

    @Test
    @DisplayName("getOptional returns empty for missing key, present for existing key")
    void testGetOptional() {
        hashTable.put("found", 42);
        hashTable.put("nullValue", null);

        assertThat(hashTable.getOptional("found")).hasValue(42);
        assertThat(hashTable.getOptional("nullValue")).isEmpty(); // Optional.ofNullable(null)
        assertThat(hashTable.getOptional("missing")).isEmpty();
    }

    @Test
    @DisplayName("getOrDefault returns default only for missing keys, not for null values")
    void testGetOrDefault() {
        hashTable.put("present", 7);
        hashTable.put("nullMapped", null);

        assertThat(hashTable.getOrDefault("present", -1)).isEqualTo(7);
        assertThat(hashTable.getOrDefault("nullMapped", -1)).isNull(); // key exists, value is null
        assertThat(hashTable.getOrDefault("missing", -1)).isEqualTo(-1);
    }

    @Test
    @DisplayName("putIfAbsent only inserts when key is absent")
    void testPutIfAbsent() {
        hashTable.put("existing", 10);

        assertThat(hashTable.putIfAbsent("existing", 99)).isEqualTo(10); // returns old, does not overwrite
        assertThat(hashTable.get("existing")).isEqualTo(10);                 // unchanged

        assertThat(hashTable.putIfAbsent("newKey", 55)).isNull();            // freshly inserted
        assertThat(hashTable.get("newKey")).isEqualTo(55);
    }

    @Test
    @DisplayName("getBucketIndex handles Integer.MIN_VALUE hash without throwing")
    void testIntegerMinValueHash() {
        // A key whose hashCode() == Integer.MIN_VALUE would previously cause
        // Math.abs(Integer.MIN_VALUE) == Integer.MIN_VALUE (still negative) → AIOOBE
        HashTable<MinValueKey, String> table = new HashTable<>();
        table.put(new MinValueKey(), "survived");
        assertThat(table.get(new MinValueKey())).isEqualTo("survived");
    }

    /** A test key whose hashCode() is always Integer.MIN_VALUE. The devil's hashcode. */
    private static class MinValueKey {
        @Override public int hashCode() { return Integer.MIN_VALUE; }
        @Override public boolean equals(Object o) { return o instanceof MinValueKey; }
    }
}
