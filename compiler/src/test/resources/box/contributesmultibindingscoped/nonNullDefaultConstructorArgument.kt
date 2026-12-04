package com.test

import com.squareup.dagger.ContributesMultibindingScoped
import dev.zacsweers.metro.ForScope
import mortar.Scoped

class RequiredDependency(val value: String)

@ContributesMultibindingScoped(Unit::class)
class MyScoped(
  private val requiredDependency: RequiredDependency,
  private val suffixes: Set<String> = emptySet(),
) : Scoped {
  val value: String = (listOf(requiredDependency.value) + suffixes).joinToString("-")
}

@DependencyGraph(Unit::class)
interface MyGraph {
  @ForScope(Unit::class) val scoped: Set<Scoped>

  @Provides fun provideRequiredDependency(): RequiredDependency = RequiredDependency("required")
}

fun box(): String {
  val graph = createGraph<MyGraph>()
  val scoped = graph.scoped.singleOrNull()
  assertTrue(scoped is MyScoped)
  assertEquals("required", (scoped as MyScoped).value)
  return "OK"
}
