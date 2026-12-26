/*
 * SPDX-License-Identifier: GPL-2.0-or-later
 * Copyright 2011-2026 the original author or authors.
 */
package com.hazendaz.maven.makeself;

import org.apache.maven.plugin.MojoFailureException;
import org.apache.maven.plugin.logging.SystemStreamLog;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * The Class PortableGitTest.
 */
public class PortableGitTest {

    /**
     * Instantiates a new portable git test.
     */
    public PortableGitTest() {
    }

    /**
     * Process git test.
     *
     * @throws MojoFailureException
     *             the mojo failure exception
     */
    @Test
    void processGitTest() throws MojoFailureException {
        final PortableGit portableGit = new PortableGit(new SystemStreamLog());
        Assertions.assertEquals("git-for-windows", portableGit.getArtifactId());
        Assertions.assertEquals("portable", portableGit.getClassifier());
        Assertions.assertEquals("com.github.hazendaz.git", portableGit.getGroupId());
        Assertions.assertEquals("PortableGit", portableGit.getName());
        Assertions.assertEquals("tar.gz", portableGit.getExtension());
        Assertions.assertNotEquals("${git.version}", portableGit.getVersion());
    }

}
