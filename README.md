## Simple Reproducer https://issuetracker.google.com/issues/438577478

`./gradlew :mylibrary:assemble`

```

1: Task failed with an exception.
-----------
* What went wrong:
Execution failed for task ':mylibrary:mergingArtifactAAR_METADATA'.
> A failure occurred while executing com.android.build.gradle.tasks.FusedLibraryMergeArtifactTask$FusedLibraryMergeArtifactWorkAction
   > Creating a property of type 'Property<RegularFile>' is unsupported. Use 'RegularFileProperty' instead.

* Try:
> Run with --stacktrace option to get the stack trace.
> Run with --info or --debug option to get more log output.
> Get more help at https://help.gradle.org.
==============================================================================

2: Task failed with an exception.
-----------
* What went wrong:
Execution failed for task ':mylibrary:mergingArtifactAIDL'.
> A failure occurred while executing com.android.build.gradle.tasks.FusedLibraryMergeArtifactTask$FusedLibraryMergeArtifactWorkAction
   > Creating a property of type 'Property<Directory>' is unsupported. Use 'DirectoryProperty' instead.

* Try:
> Run with --stacktrace option to get the stack trace.
> Run with --info or --debug option to get more log output.
> Get more help at https://help.gradle.org.
==============================================================================

```

Build Scan https://ge.solutions-team.gradle.com/s/hx63y3xrfqwks/failures#1
