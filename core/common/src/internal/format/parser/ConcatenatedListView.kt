/*
 * Copyright 2019-2025 JetBrains s.r.o. and contributors.
 * Use of this source code is governed by the Apache 2.0 License that can be found in the LICENSE.txt file.
 */

package kotlinx.datetime.internal.format.parser

internal class ConcatenatedListView<T>(val list1: List<T>, val list2: List<T>) : AbstractList<T>() {
    override val size: Int
        get() = list1.size + list2.size

    override fun get(index: Int): T = if (index < list1.size) list1[index] else list2[index - list1.size]
}
