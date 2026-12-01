# Polymorphia Strategy Interface

This is the interface for the Polymorphia strategy assignment. It is a Java service provider interface (SPI) that allows 
students to implement their own strategies for the Polymorphia game.

The library is published to GitHub Pages (and Packages) and can be included in your project by adding the following to 
your build.gradle file:

```gradle
repositories {
    mavenCentral()
    maven {
        url = uri('https://billwrightcuprof.github.io/PolymorphiaStrategyInterface/maven-repo')
    }
}

dependencies {
    implementation 'io.github.billwrightcuprof:polymorphia-strategy-interface:2.1.0'
}
```

The steps to publish this artifact are as follows:

For future releases, your workflow is straightforward:
1. Update version in your library's build.gradle (e.g., 2.2.0).
2. Run ./gradlew publish.
3. Commit and push the updated docs/maven-repo directory.
4. Students update their dependency version.

One nice benefit: previous versions remain available, so students working on older assignments won't be affected 
when you publish a new version.