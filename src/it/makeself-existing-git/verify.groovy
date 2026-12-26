/*
 * SPDX-License-Identifier: GPL-2.0-or-later
 * Copyright 2011-2026 the original author or authors.
 */
println '***********************************'
println 'Checking Existing Git Shell Created'
println '***********************************'

File makeself = new File( localRepositoryPath, "com/github/hazendaz/makeself-existing-git/testing/makeself-existing-git-testing.sh" );
assert makeself.exists()

println '***************************************'
println 'Checking Existing Git Build Log Created'
println '***************************************'

File buildlog = new File(basedir, 'build.log')
assert buildlog.exists()

println '*********************************'
println 'Checking Build Log was successful'
println '*********************************'

assert buildlog.text.contains( "[INFO] hello" )
