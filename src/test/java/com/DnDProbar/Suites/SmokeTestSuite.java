package com.DnDProbar.Suites;

import org.junit.platform.suite.api.*;

@Suite
@SelectPackages("com.DnDProbar")
@IncludeTags("smoke")
public class SmokeTestSuite {

    static {
        System.out.println("== Ejecutando SUITE: SmokeTestSuite ==");
    }
}