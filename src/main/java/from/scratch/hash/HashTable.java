package from.scratch.hash;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * A hash table implementation from scratch.
 * Because Java's HashMap is apparently not good enough after 20+ years of battle-testing.
 * 
 * This brilliant piece of engineering uses separate chaining for collision resolution,
 * because we're not complete savages who use open addressing.
 * 
 * @param <K> the type of keys - hopefully something that actually implements hashCode() properly
 * @param <V> the type of values - literally anything, we don't care
 */
public class HashTable<K, V> {
    
    /**
     * The default initial capacity.
     * 16 buckets, because powers of 2 make bit operations fast, and we like fast things.
     */
    private static final int DEFAULT_CAPACITY = 16;
    
    /**
     * Load factor threshold for resizing.
     * 0.75 is the magic number that computer scientists decided on decades ago.
     * Who are we to question their wisdom?
     */
    private static final double LOAD_FACTOR = 0.75;
    
    /**
     * The array of buckets. Each bucket is a linked list because collisions happen.
     * Just like bugs in production - inevitable and annoying.
     */
    private List<Entry<K, V>>[] buckets;
    
    /**
     * Number of key-value pairs currently stored.
     * We track this because apparently Math.random() isn't good enough for determining when to resize.
     */
    private int size;
    
    /**
     * Creates a new hash table with default capacity.
     * Surprise! It's empty. Revolutionary.
     */
    @SuppressWarnings("unchecked")
    public HashTable() {
        this.buckets = new ArrayList[DEFAULT_CAPACITY];
        this.size = 0;
        // Initialize each bucket as an empty list
        // Because null buckets lead to NullPointerExceptions, and nobody wants that at 2 AM
        for (int i = 0; i < buckets.length; i++) {
            buckets[i] = new ArrayList<>();
        }
    }
    
    /**
     * Puts a key-value pair into the hash table.
     * If the key already exists, we'll overwrite it like a boss.
     * 
     * @param key the key - cannot be null because we're not monsters
     * @param value the value - can be null if you're into that sort of thing
     * @return the previous value associated with the key, or null if there wasn't one
     */
    public V put(K key, V value) {
        Objects.requireNonNull(key, "Null keys? Really? This isn't JavaScript.");
        
        // Check if we need to resize before adding
        // Because running out of space is awkward
        if (shouldResize()) {
            resize();
        }
        
        int bucketIndex = getBucketIndex(key);
        List<Entry<K, V>> bucket = buckets[bucketIndex];
        
        // Check if key already exists in this bucket
        // Linear search through the bucket - not the most efficient, but hey, it works
        for (Entry<K, V> entry : bucket) {
            if (entry.key.equals(key)) {
                // Key exists! Update the value and return the old one
                V oldValue = entry.value;
                entry.value = value;
                return oldValue;
            }
        }
        
        // Key doesn't exist, so add a new entry
        // Welcome to the hash table, little entry!
        bucket.add(new Entry<>(key, value));
        size++;
        return null;
    }
    
    /**
     * Gets the value associated with the given key.
     * Returns null if the key doesn't exist, which is totally not confusing at all.
     * 
     * @param key the key to look up
     * @return the value, or null if you're unlucky
     */
    public V get(K key) {
        Objects.requireNonNull(key, "Searching for null keys? That's a bold strategy, Cotton.");
        
        int bucketIndex = getBucketIndex(key);
        List<Entry<K, V>> bucket = buckets[bucketIndex];
        
        // Linear search strikes again!
        // O(n) in the worst case, but who's counting?
        for (Entry<K, V> entry : bucket) {
            if (entry.key.equals(key)) {
                return entry.value;
            }
        }
        
        return null; // Key not found, better luck next time
    }
    
    /**
     * Removes the key-value pair associated with the given key.
     * 
     * @param key the key to remove
     * @return the value that was removed, or null if the key wasn't found
     */
    public V remove(K key) {
        Objects.requireNonNull(key, "Can't remove what doesn't exist... or can you?");
        
        int bucketIndex = getBucketIndex(key);
        List<Entry<K, V>> bucket = buckets[bucketIndex];
        
        // Find and remove the entry
        // Iterator magic to avoid ConcurrentModificationException
        for (int i = 0; i < bucket.size(); i++) {
            Entry<K, V> entry = bucket.get(i);
            if (entry.key.equals(key)) {
                bucket.remove(i);
                size--;
                return entry.value;
            }
        }
        
        return null; // Nothing to remove, mission failed successfully
    }
    
    /**
     * Checks if the hash table contains the given key.
     * Spoiler: it calls get() and checks for null. Mind-blowing stuff.
     * 
     * @param key the key to check
     * @return true if the key exists, false otherwise
     */
    public boolean containsKey(K key) {
        return get(key) != null;
    }
    
    /**
     * Returns the number of key-value pairs in the hash table.
     * 
     * @return the size - a number that's hopefully >= 0
     */
    public int size() {
        return size;
    }
    
    /**
     * Checks if the hash table is empty.
     * 
     * @return true if empty, false if not - rocket science, really
     */
    public boolean isEmpty() {
        return size == 0;
    }
    
    /**
     * Clears all entries from the hash table.
     * Goodbye, data! It was nice knowing you.
     */
    public void clear() {
        for (List<Entry<K, V>> bucket : buckets) {
            bucket.clear();
        }
        size = 0;
    }
    
    /**
     * Calculates the bucket index for a given key.
     * Uses the key's hashCode and some bit manipulation wizardry.
     * 
     * @param key the key
     * @return the bucket index - a number between 0 and buckets.length - 1
     */
    private int getBucketIndex(K key) {
        // Get hash code (could be negative, because Java)
        int hash = key.hashCode();
        
        // Math.abs() to make it positive, then modulo to fit in array bounds
        // The % operator: making math useful since forever
        return Math.abs(hash) % buckets.length;
    }
    
    /**
     * Checks if the hash table should be resized.
     * Spoiler: it should when we hit the load factor threshold.
     * 
     * @return true if resize is needed, false if we can squeeze in a few more entries
     */
    private boolean shouldResize() {
        return (double) size / buckets.length >= LOAD_FACTOR;
    }
    
    /**
     * Resizes the hash table by doubling its capacity.
     * This is an O(n) operation, so buckle up.
     * 
     * Why double? Because computer scientists said so, and they're usually right.
     * Usually.
     */
    @SuppressWarnings("unchecked")
    private void resize() {
        // Save the old buckets because we'll need them
        List<Entry<K, V>>[] oldBuckets = buckets;
        
        // Create new buckets array with double the capacity
        // More buckets = fewer collisions = happier hash table
        int newCapacity = buckets.length * 2;
        buckets = new ArrayList[newCapacity];
        
        // Initialize new buckets
        for (int i = 0; i < buckets.length; i++) {
            buckets[i] = new ArrayList<>();
        }
        
        // Reset size because we're about to re-add everything
        size = 0;
        
        // Rehash all entries into the new buckets
        // This is why resize is expensive - we touch every single entry
        for (List<Entry<K, V>> bucket : oldBuckets) {
            for (Entry<K, V> entry : bucket) {
                put(entry.key, entry.value);
            }
        }
    }
    
    /**
     * Returns a string representation of the hash table.
     * Useful for debugging when println is your best friend at 3 AM.
     * 
     * @return a string showing the buckets and their contents
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("HashTable{\n");
        for (int i = 0; i < buckets.length; i++) {
            if (!buckets[i].isEmpty()) {
                sb.append("  Bucket ").append(i).append(": ").append(buckets[i]).append("\n");
            }
        }
        sb.append("  size=").append(size).append(", capacity=").append(buckets.length);
        sb.append("\n}");
        return sb.toString();
    }
    
    /**
     * Inner class representing a key-value pair.
     * Also known as an "Entry" because we're creative like that.
     * 
     * @param <K> key type
     * @param <V> value type
     */
    private static class Entry<K, V> {
        final K key;
        V value;
        
        /**
         * Creates a new entry.
         * 
         * @param key the key - immutable because changing keys in a hash table is a bad idea
         * @param value the value - mutable because we're not complete control freaks
         */
        Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }
        
        @Override
        public String toString() {
            return key + "=" + value;
        }
    }
}
