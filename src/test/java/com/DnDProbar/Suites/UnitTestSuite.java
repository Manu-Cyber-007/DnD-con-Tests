package com.DnDProbar.Suites;

import org.junit.platform.suite.api.*;

@Suite
@SelectPackages("com.DnDProbar")
@IncludeTags("unit")
@ExcludeTags("integration")
public class UnitTestSuite {

    static {
        System.out.println("== Ejecutando SUITE: UnitTestSuite ==");
    }
}