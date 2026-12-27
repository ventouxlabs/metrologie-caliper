package io.github.bearyjd.metrologie

import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class LicencesScreenTest {
    @Test fun theTextIsSplitAtBlankLinesAndNothingElseIsLost() =
        assertEquals(listOf("  a\n b", "c", "d"), paragraphs("\n\n  a\n b\n  \nc\n\n\n\nd\n"))

    @Test fun wrappedSentencesAreJoinedAndListsAndCopyrightLinesAreNot() {
        val wrapped = "  * Redistributions of source code must retain the above copyright\n    notice, this list of conditions.\n  * Next"
        assertEquals(listOf("  * Redistributions of source code must retain the above copyright notice, this list of conditions.\n  * Next"), paragraphs(wrapped))
        for (kept in listOf(
            "Apache-2.0 (2)\n  - androidx.compose.foundation:foundation-layout-android:1.13.1\n  - b",
            " Copyright (C) 2007 Free Software Foundation, Inc. <https://fsf.org/>\n Everyone is permitted to copy",
            "A line that is long enough to have been wrapped by its author\nCopyright 2026 Somebody",
        )) assertEquals(listOf(kept), paragraphs(kept))
    }

    @Test fun theTitlesOfTheBuildAreHeadingsAndTheTextIsNot() {
        val titles = listOf("NOTICE", "GNU AFFERO GENERAL PUBLIC LICENSE, VERSION 3", "LIBRARIES IN THIS APP", "LICENCE TEXT: Apache-2.0", "FROM androidx.camera:camera-core:1.7.0")
        titles.forEach { assertTrue(isTitle(it), it) }
        listOf("----------------------------------------", "   END OF TERMS AND CONDITIONS", "Copyright 2011 The LibYuv Project Authors.", "Apache-2.0 (165)").forEach { assertFalse(isTitle(it), it) }
    }
}
