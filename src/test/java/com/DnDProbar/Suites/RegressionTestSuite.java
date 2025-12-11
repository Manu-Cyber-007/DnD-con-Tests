package com.DnDProbar.Suites;

import org.junit.platform.suite.api.*;

@Suite
@SelectPackages("com.DnDProbar")
@IncludeTags("regression")
public class RegressionTestSuite {

    static {
        System.out.println("== Ejecutando SUITE: RegressionTestSuite ==");
    }
}