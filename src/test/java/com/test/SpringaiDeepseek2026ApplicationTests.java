package com.test;

import com.test.entity.School;
import com.test.tools.CourseTools;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class SpringaiDeepseek2026ApplicationTests {

    @Autowired
    private CourseTools courseTools;

    @Test
    void testCourseTools() {
        List<School> schools = courseTools.queryAllSchool();
        System.out.println(schools);
    }

    @Test
    void testGenerateCourseReservation() {
        courseTools.generateCourseReservation("编程", "张三", "123456789", "校区A", "无");
    }

}
