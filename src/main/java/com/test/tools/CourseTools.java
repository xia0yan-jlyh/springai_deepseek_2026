package com.test.tools;

import com.baomidou.mybatisplus.extension.conditions.query.QueryChainWrapper;
import com.test.entity.Course;
import com.test.entity.CourseReservation;
import com.test.entity.School;
import com.test.entity.query.CourseQuery;
import com.test.service.ICourseReservationService;
import com.test.service.ICourseService;
import com.test.service.ISchoolService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

@RequiredArgsConstructor
@Component
public class CourseTools {

    private final ICourseService courseService;
    private final ISchoolService schoolService;
    private final ICourseReservationService courseReservationService;

    @Tool(description = "根据条件查询课程")
    public List<Course> queryCourse(@ToolParam(required = false,description = "课程查询条件") CourseQuery query) {
        QueryChainWrapper<Course> wrapper = courseService.query();
        wrapper
                .eq(query.getType() != null, "type", query.getType())
                .le(query.getEdu() != null, "edu", query.getEdu());
        if(query.getSorts() != null){
            for(CourseQuery.Sort sort : query.getSorts()){
                wrapper.orderBy(true, sort.getAsc(), sort.getField());
            }
        }
        return wrapper.list();
    }

    @Tool(description = "查询所有学校")
    public List<School> queryAllSchool() {
        return schoolService.list();
    }

    @Tool(description = "生成课程预约,并返回预约单号")
    public String generateCourseReservation(@ToolParam(required = true, description = "预约课程") String course,
                                             @ToolParam(required = true, description = "学生姓名") String studentName,
                                             @ToolParam(required = true, description = "联系方式") String contactInfo,
                                             @ToolParam(required = true, description = "预约校区") String school,
                                             @ToolParam(required = false, description = "备注") String remark) {
        CourseReservation reservation = new CourseReservation();
        reservation.setCourse(course);
        reservation.setStudentName(studentName);
        reservation.setContactInfo(contactInfo);
        reservation.setSchool(school);
        reservation.setRemark(remark);
        courseReservationService.save(reservation);
        return reservation.getId().toString();
    }
}
