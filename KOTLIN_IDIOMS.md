# Kotlin Idiomatic Improvements

This document outlines the Kotlin idioms and best practices applied to this codebase, along with areas for potential future improvement.

## Changes Made

### 1. Data Classes

**Files Changed:**
- `Invoice.kt` - Converted to data class with default parameter values
- `SubmittedInvoice.kt` - Converted to data class
- `Book.kt` - Converted to data class

**Benefits:**
- Automatic `equals()`, `hashCode()`, `toString()`, and `copy()` implementations
- More concise code
- Better support for destructuring declarations

### 2. Properties Over Getter Functions

**Files Changed:**
- `Book.kt` - Changed `title()` function to `title` property
- `MyLocalBookStore.kt` - Updated to use `it.title` instead of `it.title()`
- `MyLocalBookStoreBookShopDriver.kt` - Updated to use property access

**Before:**
```kotlin
fun title(): String {
    return title
}
// Usage: book.title()
```

**After:**
```kotlin
val title: String
// Usage: book.title
```

### 3. Functional Operations Over Loops

**Files Changed:**
- `MyLocalBookStoreBookShopDriver.kt`
- `DummyAccountingSystemProtocolDriver.kt` (both versions)

**Before:**
```kotlin
for (book in booksByTitle) {
    if (book.isWrittenBy(author)) {
        selectedBook = book
    }
}
```

**After:**
```kotlin
selectedBook = booksByTitle.find { it.isWrittenBy(author) }
```

**Before:**
```kotlin
for (item in invoices) {
    if (item.user.name == userName && item.invoice.invoiceName == invoice) {
        return
    }
}
fail("Invoice not found!")
```

**After:**
```kotlin
val found = invoices.any { it.user.name == userName && it.invoice.invoiceName == invoice }
if (!found) {
    fail("Invoice not found!")
}
```

### 4. Null Safety Patterns

**Files Changed:**
- `DummyAccountingSUT.kt`
- `BookShopDrivers.kt` (both versions)
- `MyLocalBookStoreBookShopDriver.kt`

**Patterns Applied:**

**Elvis operator for null checks:**
```kotlin
// Before
if (user == null || !user.validate(password)) {
    throw UserAccessDeniedException()
}

// After
val user = registeredUsers[name] ?: throw UserAccessDeniedException()
if (!user.validate(password)) {
    throw UserAccessDeniedException()
}
```

**`requireNotNull` for assertions:**
```kotlin
// Before
store.addToBasket(selectedBook!!)

// After
val book = requireNotNull(selectedBook) { "No book selected" }
store.addToBasket(book)
```

**`getValue` for map access:**
```kotlin
// Before
return drivers[channels[0]]!!

// After
return drivers.getValue(channels.first())
```

### 5. Collection Literals and Operators

**Files Changed:**
- `BookShopDrivers.kt` (both versions)
- `StubExternalKYCCheck.kt` (both versions)

**Map initialization:**
```kotlin
// Before
private val drivers = mutableMapOf<String, BookShopDriver>()
init {
    drivers["Amazon"] = AmazonBookShopDriver()
    drivers["BookDepository"] = BookDepositoryBookShopDriver()
}

// After
private val drivers = mapOf(
    "Amazon" to AmazonBookShopDriver(),
    "BookDepository" to BookDepositoryBookShopDriver()
)
```

**`in` operator for containment:**
```kotlin
// Before
return validUsers.contains(name)

// After
return name in validUsers
```

### 6. Expression Body Functions

**Files Changed:**
- `Book.kt`
- `MyLocalBookStore.kt`
- `StubExternalKYCCheck.kt`
- `DummyAccountingSUT.kt`

```kotlin
// Before
fun isWrittenBy(author: String): Boolean {
    return this.author.contains(author)
}

// After
fun isWrittenBy(author: String): Boolean = this.author.contains(author)
```

### 7. Defensive Copying of Mutable Collections

**Files Changed:**
- `DummyAccountingSUT.kt`

```kotlin
// Before (exposes internal mutable list)
fun listSubmittedInvoices(): List<SubmittedInvoice> {
    return submittedInvoices
}

// After (returns defensive copy)
fun listSubmittedInvoices(): List<SubmittedInvoice> = submittedInvoices.toList()
```

### 8. Removed `@Throws` Annotations

**Files Changed:**
- `DummyAccountingSUT.kt`

Kotlin doesn't have checked exceptions, so `@Throws` is only needed for Java interoperability. Since this is a pure Kotlin project, these annotations were removed.

## Remaining Areas for Improvement

### 1. WebDriver Lazy Initialization

The `AmazonBookShopDriver.kt` and `BookDepositoryBookShopDriver.kt` files use manual null-check patterns for WebDriver initialization:

```kotlin
// Current
private var driver: WebDriver? = null
private fun driver(): WebDriver {
    if (driver == null) {
        driver = RemoteWebDriver(URL("..."), ChromeOptions())
    }
    return driver!!
}

// Recommended
private val driver: WebDriver by lazy {
    RemoteWebDriver(URL("http://localhost:4444/wd/hub/"), ChromeOptions())
}
```

### 2. Consider Coroutines for Polling

The `PollWithTimeOut.kt` class uses `Thread.sleep()` for polling. Consider using Kotlin coroutines for non-blocking delays:

```kotlin
// Current
Thread.sleep(waitDuration)

// Recommended (with coroutines)
delay(waitDuration)
```

### 3. Sealed Classes for UserRole

If the roles are exhaustive and need pattern matching, consider using sealed classes:

```kotlin
sealed class UserRole {
    object Accountant : UserRole()
    object AccountingSupervisor : UserRole()
    object Submitter : UserRole()
}
```

### 4. Consider Extension Functions

Repeated patterns could be extracted to extension functions for reusability:

```kotlin
fun List<SubmittedInvoice>.findByUserAndInvoice(userName: String, invoiceName: String) =
    find { it.user.name == userName && it.invoice.invoiceName == invoiceName }
```

### 5. Use Kotlin Test Framework

Consider migrating from JUnit 4 to kotlin.test or JUnit 5 with Kotlin extensions for more idiomatic test code.

## Summary

| Category | Items Changed | Files Affected |
|----------|--------------|----------------|
| Data classes | 3 | Invoice.kt, SubmittedInvoice.kt, Book.kt |
| Properties over functions | 1 | Book.kt |
| Functional operations | 4 | MyLocalBookStoreBookShopDriver.kt, DummyAccountingSystemProtocolDriver.kt (x2) |
| Null safety patterns | 4 | DummyAccountingSUT.kt, BookShopDrivers.kt (x2), MyLocalBookStoreBookShopDriver.kt |
| Collection idioms | 4 | BookShopDrivers.kt (x2), StubExternalKYCCheck.kt (x2) |
| Expression bodies | Multiple | Various files |
