package sqa.test;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import sqa.main.TVPlan;
import sqa.main.TVPlan.TVPackage;

import java.lang.reflect.Method;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

class TVPlanTest {

    
    private static Stream<Arguments> costPerMonthTestCases() {
        return Stream.of(
            Arguments.of(TVPackage.STANDARD, false, false, false, 150.0), 
            Arguments.of(TVPackage.STANDARD, true,  true,  true,  300.0), 
            Arguments.of(TVPackage.PREMIUM,  false, false, false, 350.0), 
            Arguments.of(TVPackage.PREMIUM,  false, true,  true,  400.0), 
            Arguments.of(TVPackage.FAMILY,   false, false, false, 450.0), 
            Arguments.of(TVPackage.STANDARD, true,  false, false, 250.0), 
            Arguments.of(TVPackage.FAMILY,   true,  true,  true,  600.0), 
            Arguments.of(TVPackage.PREMIUM,  false, false, true,  300.0), 
            Arguments.of(TVPackage.FAMILY,   false, true,  false, 550.0)  
        );
    }

    @DisplayName("Total Cost Test")
    @ParameterizedTest(name = "TC0{index}: {0}, offline={1}, live={2}, discount={3} = Expected {4} บาท")
    @MethodSource("costPerMonthTestCases")
    void testPricePerMonth(TVPackage selectedPackage, boolean offline, boolean live, boolean discount, double expectedPrice) {
        
        TVPlan plan = new TVPlan(offline, live, discount);
        
        try {
            Method method = TVPlan.class.getDeclaredMethod("pricePerMonth", TVPackage.class);
            
            // ตั้งค่าให้สามารถเข้าถึงเมธอดได้ แม้จะไม่ใช่ public
            method.setAccessible(true);
            
            // เรียกใช้เมธอด (invoke) โดยส่ง object และค่าพารามิเตอร์เข้าไป
            double actualPrice = (double) method.invoke(plan, selectedPackage);

            assertEquals(expectedPrice, actualPrice, 0.001);

        } catch (Exception e) {
            fail("เกิดข้อผิดพลาดในการเรียกใช้ Reflection: " + e.getMessage());
        }
    }
}