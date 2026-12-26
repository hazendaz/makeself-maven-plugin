/*
 * SPDX-License-Identifier: GPL-2.0-or-later
 * Copyright 2011-2026 the original author or authors.
 */
package com.hazendaz.maven.makeself;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * The Class ProcessUtilsTest.
 */
class ProcessUtilsTest {

    /**
     * Instantiates a new process utils test.
     */
    ProcessUtilsTest() {
    }

    /**
     * Test instantiation.
     */
    @Test
    void testInstantiation() {
        Assertions.assertNotNull(new ProcessUtils());
    }

}
