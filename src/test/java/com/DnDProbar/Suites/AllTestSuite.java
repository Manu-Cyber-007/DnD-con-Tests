package com.DnDProbar.Suites;

import org.junit.platform.suite.api.*;

@Suite
@SelectPackages("com.DnDProbar")
public class AllTestSuite {

    static {
        System.out.println("== Ejecutando SUITE: AllTestsSuite ==");
    }
}