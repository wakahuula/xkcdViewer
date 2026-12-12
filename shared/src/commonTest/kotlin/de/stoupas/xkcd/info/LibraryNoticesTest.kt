package de.stoupas.xkcd.info

import com.mikepenz.aboutlibraries.Libs
import kotlin.test.Test
import kotlin.test.assertEquals

class LibraryNoticesTest {
    @Test
    fun variantsOfOneLibraryAreListedOnce() {
        fun library(id: String, name: String, version: String) =
            """{"uniqueId":"$id","name":"$name","artifactVersion":"$version","developers":[],"licenses":["MIT"]}"""
        val json = """{"libraries":[${library("g:zoom", "Zoom", "1.0")},${library("g:zoom-android", "Zoom", "1.0")},${library("g:zoom-jvm", "Zoom", "1.1")},${library("g:a", "annotation", "2.0")}],"licenses":{"MIT":{"name":"MIT License","hash":"MIT"}}}"""

        val notices = libraryNotices(Libs.Builder().withJson(json).build().libraries.toList())

        assertEquals(
            listOf(LibraryNotice("annotation", "2.0", "MIT License"), LibraryNotice("Zoom", "1.0, 1.1", "MIT License")),
            notices,
        )
    }
}
