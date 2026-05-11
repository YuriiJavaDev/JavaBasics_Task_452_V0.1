## Set: HashSet and TreeSet, uniqueness of elements.

### 1. Introduction

Let's start with a real-life example. Imagine you're organizing a party and creating a guest list. You send out invitations, and then you discover that the same person is on the list twice (or even three times—they sure do love parties!). If you use a regular List, such duplicates can easily occur. But if you had a collection that prevented the same guest from being added twice, life would be easier.

This is where the Set collection comes in.

A Set is a collection that stores only unique elements. If you try to add an existing element, it simply won't be added (and no one will be offended).

#### Set Interface: Basic Properties

In Java, Set is an interface that defines the behavior of a duplicate-free collection. It inherits from the Collection interface, meaning it supports operations such as adding (**add**), removing (**remove**), checking for the presence of an element (**contains**), and iteration.

**Key Features:**

- A Set cannot have two identical elements.
- Elements can be stored in any order, depending on the specific implementation.
- No indexes: you can't access an element by number, like in a list.

#### Declaration Syntax

```java
Set<String> guests = new HashSet<>();
```

### 2. HashSet: Fast, Simple, and Unordered

**HashSet** is the most popular implementation of the Set interface. It is based on a hash table (like **HashMap**, but without the key-value pair, simply with unique values). Its main advantage is the speed of adding, removing, and searching operations. How does a HashSet work?

Imagine a box where you store things. To quickly see if something similar already exists, each item is assigned a "number"—a hash code. When you add an item to a HashSet, this hash code is first calculated. If the item hasn't already existed, it's simply added to the collection. If the hash code already exists, equality is checked using equals(). Only if the objects are indeed identical is the new item added.

This means that a HashSet automatically ensures uniqueness: no two identical objects will appear in it.

An interesting point: if you're working with your own classes and want to store them in a HashSet, you'll have to override the equals() and hashCode() methods. Without this, the collection may behave unpredictably—seemingly identical objects will be considered different.

#### Basic HashSet Methods

```java
    Set<String> guests = new HashSet<>();
    
    guests.add("Ivan");
    guests.add("Maria");
    guests.add("Peter");
    guests.add("Ivan"); // Duplicate! Will not be added.
    
    System.out.println(guests); // [Ivan, Maria, Peter] — can be in any order
    
    guests.remove("Peter"); // Remove the element
    System.out.println(guests.contains("Maria")); // true
    System.out.println(guests.size()); // 2
```

**Let's try this in code**

Let's say in our application we want to store unique task names so that no two tasks have the same name:

```java
import java.util.HashSet;
import java.util.Set;

public class UniqueTasksDemo {
    public static void main(String[] args) {
        Set<String> tasks = new HashSet<>();
        tasks.add("Do Java homework");
        tasks.add("Pet the cat");
        tasks.add("Do Java homework"); // Duplicate!
        
        System.out.println("List of tasks:");
        for (String task : tasks) {
            System.out.println("- " + task);
        }
        // There will only be two tasks in the list; duplicates won't be added
    }
}
```

### 3. TreeSet: Order Matters!

Sometimes we need not just uniqueness, but also a sorted set of elements. For example, we want to see guest names in alphabetical order, not in random order. That's what TreeSet is for.

TreeSet is an implementation of the Set interface that stores elements in sorted order (ascending). It is based on the red-black tree structure.

#### TreeSet Usage Example

```java
import java.util.Set;
import java.util.TreeSet;

public class SortedGuestsDemo {
    public static void main(String[] args) {
        Set<String> guests = new TreeSet<>();
        guests.add("Vladimir");
        guests.add("Alexey");
        guests.add("Ekaterina");
        guests.add("Alexey"); // Duplicate!
        
        System.out.println("Guests (alphabetically):");
        for (String guest : guests) {
            System.out.println("- " + guest);
        }
        // Output:
        // - Alexey
        // - Vladimir
        // - Ekaterina
    }
}
```

**Note:** If you add a duplicate, it will not appear in the set. Everything is as it should be!

#### When to use TreeSet?

- When a **sorted** set of unique elements is needed.
- When fast lookup is important, but insertion speed is not critical (slightly slower than **HashSet**).
- If the elements are your own classes, they must be "comparable" (implement the **Comparable** interface) or you must provide your own **Comparator**.

### 4. Useful nuances

#### HashSet vs. TreeSet: which one to choose?

| **Criteria** | **HashSet** | **TreeSet** |
| --- | --- | --- |
| Storage order | Not guaranteed | Sorted ascending |
| Operation speed | Faster (O(1)) | Slower (O(log n)) |
| Type requirements | Any (equals()/hashCode() are sufficient) | Comparable or Comparator |
| Common Scenarios | When fast access to unique elements is needed | When ordered output/traversal is important |

#### Working with Set

- **No indices.** Unlike **List**, **Set** does not have a **get(int index)** method. If you need access by index, use **List**.

```java
    List<String> list = new ArrayList<>(set);
    System.out.println(list.get(0));
```

- **No duplicates.** If you try to add an element that already exists, it will not be added. The **add** method will return **false**.
- **Order not guaranteed (except for TreeSet).** In **HashSet**, the order of elements may differ each time it is run. If you need ordering of additions, use **LinkedHashSet**. - Null values.**
- HashSet allows you to store a single null element.
- TreeSet doesn't allow you to add nulls without a special Comparator, otherwise you'll get a NullPointerException.

### 5. Typical Tasks for Set

#### Removing Duplicates from a List

Let's say we have a list of students, some of which are listed twice. We want to keep only unique names:

```java
import java.util.*;

public class RemoveDuplicatesDemo {
    public static void main(String[] args) {
        List<String> students = Arrays.asList("Anna", "Igor", "Anna", "Maria", "Igor", "Pavel");
        
        Set<String> uniqueStudents = new HashSet<>(students);
        
        System.out.println("Unique students: " + uniqueStudents);
        // Order is not guaranteed!
    }
}
```

If you need a sorted result, use **TreeSet**:

```java
    Set<String> sortedUniqueStudents = new TreeSet<>(students);
    System.out.println("Unique students (alphabetically): " + sortedUniqueStudents);
```

#### Check for uniqueness (e.g., user login)

```java
    Set<String> usedLogins = new HashSet<>();
    usedLogins.add("student1");
    usedLogins.add("java_lover");
    
    String newLogin = "student1";
    if (usedLogins.contains(newLogin)) {
        System.out.println("This login is already taken!");
    } else {
        System.out.println("Login is available!");
    }
```

#### Iterating over a set

Iteration is done using a **for-each** loop:

```java
    for (String name : uniqueStudents) {
        System.out.println(name);
    }
```

### 6. Common Errors When Working with Sets

**Error №1: Expecting a Specific Order of Elements in a HashSet.** Many beginners are surprised why the set elements are printed in a "strange" order. This is normal—HashSet doesn't guarantee order. If you need the order of addition, use LinkedHashSet; if you need sorting, use TreeSet.

**Error №2: Trying to access an element by index.** Sometimes people try to write something like set.get(0). This is not allowed: Set doesn't support indexing. If you need access by index, use List.

**Error №3: Storing mutable objects.** If you store objects that can change fields involved in equals()/hashCode(), changing those fields can cause the element to be "lost" in the set. Make the elements immutable or don't change the identifying fields.

**Error №4: Expecting duplicates to be added.** Adding the same element multiple times will not increase the size of the set—duplicates are ignored, and the add method will return false.

**Error №5: Using primitive types.** Something like Set<int> won't compile. Use wrapper classes: Set<Integer>, Set<Double>, etc.
