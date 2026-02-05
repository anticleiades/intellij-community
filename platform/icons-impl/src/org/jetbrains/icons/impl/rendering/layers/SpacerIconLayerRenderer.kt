// Copyright 2000-2026 JetBrains s.r.o. and contributors. Use of this source code is governed by the Apache 2.0 license.
package org.jetbrains.icons.impl.rendering.layers

import org.jetbrains.icons.design.dp
import org.jetbrains.icons.rendering.Bounds
import org.jetbrains.icons.rendering.Dimensions
import org.jetbrains.icons.rendering.LayerPaintingContext
import org.jetbrains.icons.rendering.RenderingContext
import org.jetbrains.icons.rendering.ScalingContext
import org.jetbrains.icons.impl.layers.SpacerIconLayer
import org.jetbrains.icons.impl.modifiers.applyTo

class SpacerIconLayerRenderer(
  private val layer: SpacerIconLayer,
  renderingContext: RenderingContext
) : IconLayerRenderer {
  override val layout: LayerLayout = applyLayout(layer.modifier, 1.dp.compoundSize(), 1.dp.compoundSize())

  override fun render(paintingContext: LayerPaintingContext) {
    // Render nothing
  }
}