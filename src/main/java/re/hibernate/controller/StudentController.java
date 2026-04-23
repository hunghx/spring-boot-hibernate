package re.hibernate.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import re.hibernate.service.IStudentService;

@Controller
@RequiredArgsConstructor
public class StudentController{
    private final IStudentService studentService;
}
