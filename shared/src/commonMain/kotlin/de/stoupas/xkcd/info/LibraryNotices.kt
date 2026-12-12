package de.stoupas.xkcd.info

import com.mikepenz.aboutlibraries.entity.Library

internal data class LibraryNotice(val name: String, val versions: String, val licenses: String)

/** Multiplatform publications list one library several times, for example as `-android` and `-jvm`. */
internal fun libraryNotices(libraries: List<Library>): List<LibraryNotice> =
    libraries.groupBy { library -> library.name to library.licenses.map { it.name }.sorted().joinToString() }
        .map { (key, entries) ->
            LibraryNotice(key.first, entries.mapNotNull { it.artifactVersion }.distinct().sorted().joinToString(), key.second)
        }
        .sortedBy { it.name.lowercase() }
