# AndroidVersions

Assignment 2 - Mobile App Development 1

An Android app (Java) that lists Android releases from Donut (1.6) to Oreo (8.1).

## Features
- RecyclerView with LinearLayoutManager
- CardView item layout with ConstraintLayout (logo, code name, version)
- Custom Adapter and `AndroidVersion` model class
- Toast on item click, e.g. "You selected: Lollipop (5.0 - 5.1.1)"
- Alternating colors for even and odd rows
- Sort by name (A-Z) or by version (newest first), kept after screen rotation
- Responsive list width for tablets and landscape

## Run
Open the project in Android Studio, wait for Gradle Sync, then press Run (minimum SDK 24).
