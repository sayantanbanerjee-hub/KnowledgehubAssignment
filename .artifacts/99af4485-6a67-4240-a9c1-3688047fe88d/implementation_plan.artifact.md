# Fix Unresolved Reference 'Ai' in screen2activity.kt

The error "Unresolved reference 'Ai'" occurs because the code is using descriptive names (`Ai`, `Ml`, `Sw`, etc.) as type parameters for `findViewById`, but these types are not defined in the project. These views are actually `CardView`s and `Button`s as defined in `activity_screen2.xml`.

## Proposed Changes

### [app]

#### [MODIFY] [screen2activity.kt](file:///D:/Fristassingment/app/src/main/java/com/example/fristassingment/screen2activity.kt)
- Replace unresolved types `Ai`, `Ml`, `Sw`, `App`, `Cyber`, `analytics` with `androidx.cardview.widget.CardView`.
- Replace unresolved type `Contact` with `android.widget.Button`.
- Move the `setup` extension function outside of `onCreate`, add the `infix` modifier to support the `ai setup(ai)` syntax, and ensure it is properly defined as a member function.
- Add necessary imports for `CardView` and `Button`.

## Verification Plan

### Automated Tests
- Run `./gradlew :app:compileDebugKotlin` to verify that the unresolved reference errors are resolved.

### Manual Verification
- Deploy the app to a device or emulator to ensure it launches without crashing.
