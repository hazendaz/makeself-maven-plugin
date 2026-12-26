/*
 * SPDX-License-Identifier: GPL-2.0-or-later
 * Copyright 2011-2026 the original author or authors.
 */
println '*********************************'
println 'Checking Sample Build Log Created'
println '*********************************'

File buildlog = new File(basedir, 'build.log')
assert buildlog.exists()

println '******************************'
println 'Checking Build Log was failure'
println '******************************'

assert buildlog.text.contains( "makeself-missing-script: StartupScript: missing" )
