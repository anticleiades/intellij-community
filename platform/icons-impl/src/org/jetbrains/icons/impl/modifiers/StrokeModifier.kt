// Copyright 2000-2026 JetBrains s.r.o. and contributors. Use of this source code is governed by the Apache 2.0 license.
package org.jetbrains.icons.impl.modifiers

import kotlinx.serialization.Serializable
import org.jetbrains.annotations.ApiStatus
import org.jetbrains.icons.design.Color
import org.jetbrains.icons.impl.rendering.layers.LayerLayout
import org.jetbrains.icons.rendering.ScalingContext

@Serializable
class StrokeModifier(
  val color: Color
): ApplyableIconModifier {
  override fun equals(other: Any?): Boolean {
    if (this === other) return true
    if (javaClass != other?.javaClass) return false

    other as StrokeModifier

    return color == other.color
  }

  override fun hashCode(): Int {
    return color.hashCode()
  }

  override fun toString(): String {
    return "StrokeIconModifier(color=$color)"
  }

  override fun applyTo(layout: LayerLayout): LayerLayout {
    return layout.copy(
      stroke = color
    )
  }

}