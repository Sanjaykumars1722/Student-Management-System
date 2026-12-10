package com.sms.controller;

import com.sms.model.Student;
import com.sms.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    @Autowired
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // Home page - list all students (with optional search)
    @GetMapping({"", "/"})
    public String listStudents(@RequestParam(value = "keyword", required = false) String keyword, Model model) {
        model.addAttribute("students", studentService.searchStudents(keyword));
        model.addAttribute("keyword", keyword);
        model.addAttribute("totalCount", studentService.countStudents());
        return "index";
    }

    // Show form to add a new student
    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("formTitle", "Add New Student");
        model.addAttribute("formAction", "/students/save");
        return "student-form";
    }

    // Show form to edit an existing student
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Student student = studentService.getStudentById(id);
        model.addAttribute("student", student);
        model.addAttribute("formTitle", "Edit Student");
        model.addAttribute("formAction", "/students/save");
        return "student-form";
    }

    // Save (insert or update) a student
    @PostMapping("/save")
    public String saveStudent(@Valid @ModelAttribute("student") Student student,
                               BindingResult result,
                               Model model,
                               RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            model.addAttribute("formTitle", student.getId() == null ? "Add New Student" : "Edit Student");
            model.addAttribute("formAction", "/students/save");
            return "student-form";
        }

        // Check duplicate roll number / email only when creating a NEW student,
        // or when the value has changed for an existing one.
        if (student.getId() == null) {
            if (studentService.rollNumberExists(student.getRollNumber())) {
                result.rejectValue("rollNumber", "duplicate", "Roll number already exists");
            }
            if (studentService.emailExists(student.getEmail())) {
                result.rejectValue("email", "duplicate", "Email already exists");
            }
            if (result.hasErrors()) {
                model.addAttribute("formTitle", "Add New Student");
                model.addAttribute("formAction", "/students/save");
                return "student-form";
            }
        }

        studentService.saveStudent(student);
        redirectAttributes.addFlashAttribute("message",
                "Student " + (student.getId() != null ? "updated" : "added") + " successfully!");
        return "redirect:/students";
    }

    // Delete a student
    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        studentService.deleteStudent(id);
        redirectAttributes.addFlashAttribute("message", "Student deleted successfully!");
        return "redirect:/students";
    }

    // View details of a single student
    @GetMapping("/view/{id}")
    public String viewStudent(@PathVariable Long id, Model model) {
        model.addAttribute("student", studentService.getStudentById(id));
        return "student-details";
    }
}
