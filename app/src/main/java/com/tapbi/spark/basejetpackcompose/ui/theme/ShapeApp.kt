/*
 * Copyright 2020 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.tapbi.spark.basejetpackcompose.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp
import com.tapbi.spark.basejetpackcompose.utils.ShapeProvider


object ShapeApp {
    val round4 = ShapeProvider.getRound(4.dp)
    val round8 = ShapeProvider.getRound(8.dp)
    val bottomRound8 = ShapeProvider.getBottomRound(8.dp)
    val topRound8 = ShapeProvider.getTopRound(8.dp)
    val small = RoundedCornerShape(percent = 50)
    val medium = RoundedCornerShape(20.dp)
    val large = RoundedCornerShape(0.dp)

    val materialShapes =
        Shapes(
            small = small,
            medium = medium,
            large = large,
        )
}