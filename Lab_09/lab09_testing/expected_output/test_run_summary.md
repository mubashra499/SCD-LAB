# Test run summary (read this note)

`mvn test` could not be run where this lab was prepared (no internet access to download Maven and JUnit).
Instead, the 38 test methods were compiled and executed with a small JUnit-compatible stand-in runner that
supports `@Test`, `@BeforeEach` and the assertions used here (`assertEquals`, `assertTrue`, `assertFalse`,
`assertThrows`, `assertSame`). **All 38 passed.**

On your computer `mvn test` uses the real JUnit 5 and should end with a summary similar to:

```
[INFO] Tests run: 38, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

That is the *expected* result, not captured output. Please run it yourself and attach your own screenshot
as evidence (it is a required deliverable in the manual).

| Test class | Tests |
|---|---|
| `service.LibraryServiceTest` | 16 |
| `model.LibraryItemTest` | 6 |
| `factory.LibraryItemFactoryTest` | 4 |
| `database.LibraryDatabaseTest` | 4 |
| `observer.LoanTest` | 3 |
| `util.LibraryUtilsTest` | 5 |
| **Total** | **38** |
