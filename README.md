# From Scratch

> "Why use battle-tested libraries when you can reinvent the wheel?" - Every developer at 2 AM

A collection of data structures and algorithms implemented from scratch in Java, because apparently the standard library wasn't good enough.

## Current Implementations

### Hash Table (`from.scratch.hash`)

A hash table implementation that probably works most of the time. Features include:

- ✅ Separate chaining for collision resolution (because we're civilized)
- ✅ Automatic resizing when load factor hits 0.75 (the magic number)
- ✅ Sarcastic comments throughout the codebase (the real feature)
- ✅ Null key rejection (we have standards)
- ✅ Actual tests (shocking, I know)

#### Usage

```java
import from.scratch.hash.HashTable;

// Create a hash table - groundbreaking stuff
HashTable<String, Integer> map = new HashTable<>();

// Add some entries
map.put("answer", 42);
map.put("meaning", 43); // Close enough

// Get values
Integer value = map.get("answer"); // Returns 42

// Update existing key
map.put("answer", 41); // Wrong answer, but it's your table

// Remove entries
map.remove("meaning"); // Goodbye, existential crisis

// Check if key exists
boolean exists = map.containsKey("answer"); // Spoiler: it does

// Clear everything
map.clear(); // Scorched earth policy
```

## Project Structure

```
from-scratch/
├── src/
│   ├── main/java/from/scratch/
│   │   └── hash/
│   │       └── HashTable.java
│   └── test/java/from/scratch/
│       └── hash/
│           └── HashTableTest.java
├── pom.xml
└── README.md (you are here)
```

## Building

Requires:
- Java 17+ (because we're living in the future)
- Maven 3.6+ (the build tool that actually works)

```bash
# Compile
mvn compile

# Run tests (they all pass, surprisingly)
mvn test

# Package into JAR (for reasons)
mvn package

# Clean build artifacts (fresh start)
mvn clean
```

## Testing

We have tests. Actual, working tests. With assertions and everything.

```bash
mvn test
```

Expected output: A sea of green checkmarks and your ego inflated by 200%.

## Future Additions

Plans for more "from scratch" implementations:

- **Linked List** - Because `java.util.LinkedList` is too mainstream
- **Binary Search Tree** - Trees are cool, right?
- **Sorting Algorithms** - Bubble sort FTW
- **Graph Structures** - For when you want to model complex relationships
- **Priority Queue** - Because sometimes order matters
- **Trie** - For when you're feeling fancy

## Why Though?

Great question. Here are some totally legitimate reasons:

1. **Educational purposes** - Learning by doing (and suffering)
2. **Interview prep** - Because companies love asking about data structures
3. **Masochism** - Some people climb mountains, we implement hash tables
4. **Trust issues** - Can't trust the JDK? Implement it yourself!
5. **Bragging rights** - "I built my own hash table" sounds cooler than it is

## Contributing

Found a bug? Have a suggestion? Want to add more sarcasm?

1. Fork the repo
2. Create a feature branch (`git checkout -b feature/my-reinvented-wheel`)
3. Commit your changes (`git commit -am 'Add yet another data structure'`)
4. Push to the branch (`git push origin feature/my-reinvented-wheel`)
5. Create a Pull Request
6. Wait for code review (prepare for sarcasm)

## License

MIT License - Do whatever you want with this code. We're not responsible for production disasters.

## Disclaimer

**DO NOT USE THIS IN PRODUCTION.**

Seriously. Java's standard library exists for a reason. It's been tested by millions of developers over decades. This? This was written by one person who thought it would be "fun" to implement a hash table.

If you use this in production and things go wrong, that's on you, buddy.

---

*"Premature optimization is the root of all evil, but reinventing the wheel is just for fun."* - Not Donald Knuth
