package com.DnDProbar.Suites;

import org.junit.platform.suite.api.*;

@Suite
@SelectPackages("com.DnDProbar")
@IncludeTags("critical")
public class CriticalTestSuite {

    static {
        System.out.println("== Ejecutando SUITE: CriticalTestSuite ==");
    }
}