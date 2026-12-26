/*
 * SPDX-License-Identifier: GPL-2.0-or-later
 * Copyright 2011-2026 the original author or authors.
 */
println '****************************'
println 'Checking Git Build Log'
println '****************************'

File buildlog = new File(basedir, 'build.log')
assert buildlog.exists()

println '*********************************'
println 'Checking Build Log was successful'
println '*********************************'

String buildlogText = buildlog.text

// On Windows portable git is downloaded; on other platforms the mojo skips gracefully
assert buildlogText.contains( "Portable git is only applicable on Windows" ) ||
       buildlogText.contains( "Portable git is available at:" ) ||
       buildlogText.contains( "Using existing 'Git' found at" )
