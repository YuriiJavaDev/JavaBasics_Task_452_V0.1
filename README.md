# Shopping List: Automated Deduplication (JavaBasics_Task_452_V0.1)

## 📖 Description
Redundancy in data can lead to unnecessary processing and logical errors. This project addresses the common problem of **Removing Duplicates from a Collection**. Using a shopping list scenario, we demonstrate a highly efficient Java idiom: converting a `List` containing duplicate entries into a `Set`. Since the `Set` interface fundamentally prohibits duplicate elements, the conversion process automatically filters the data, leaving only unique items.

## 📋 Requirements Compliance
- **Effective Deduplication**: Successfully reduced a five-item list with duplicates to three unique items ("apple", "pear", "plum").
- **Collection Interoperability**: Demonstrated how different collection types can be initialized using other collections as data sources.
- **Optimized Logic**: Avoided manual iteration and conditional checks, following the "Clean Code" principle of leveraging standard library features.

## 🚀 Architectural Stack
- Java 8+ (Collections Framework, ArrayList, HashSet)

## 🏗️ Implementation Details
- **ShoppingManagerApp**: The main class performing the conversion and displaying the unique results.

## 📋 Expected result
```text
[apple, pear, plum]
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_452/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 └── app/
    │                     └── ShoppingManagerApp.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ShoppingManagerApp {

    public static void main(String[] args) {

        List<String> rawList = new ArrayList<>();
        rawList.add("apple");
        rawList.add("pear");
        rawList.add("apple");
        rawList.add("plum");
        rawList.add("pear");

        Set<String> uniqueItems = new HashSet<>(rawList);

        System.out.println(uniqueItems);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
