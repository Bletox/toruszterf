/*
* File: TestTorus.java
* Author: Lengyel István
* Copyright: 2026, Lengyel István
* Group: Szoft IN
* Date: 2026-04-17
* Github: https://github.com/janos12345/
* Licenc: MIT
*/


package com.example;

import org.testng.annotations.Test;
import org.testng.Assert;

public class TestTorus {
    @Test
    public void testCalcVolume_30_35() {
        //Assert.assertTrue(true);
        double expected = 621785.07;
        double actual = Torus.calcVolume(30, 35);
        Assert.assertEquals(actual, expected, 0.1);
    }

    @Test
    public void testCalcVolume_12_47() {
        double expected = 133594.96;
        double actual = Torus.calcVolume(12, 47);
        Assert.assertEquals(actual, expected, 0.1);
    }

    @Test
    public void testCalcVolume_1_35() {
        double expected = 690.87;
        double actual = Torus.calcVolume(1, 35);
        Assert.assertEquals(actual, expected, 0.1);
    }
}
