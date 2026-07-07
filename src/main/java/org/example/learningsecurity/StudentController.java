package org.example.learningsecurity;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {

    List<StudentData> st = new ArrayList<>(List.of(
            new StudentData(1, "Chinni", 98),
            new StudentData(2, "Ravi", 89),
            new StudentData(3, "Vishnu", 88)
    ));

    @GetMapping("/getAll")
    public List<StudentData> getst() {
        return st;
    }

    @GetMapping("/getToken")
    public CsrfToken getToken(HttpServletRequest request) {
        return (CsrfToken) request.getAttribute("_csrf");
    }

    @PostMapping("/addStu")
    public String addStu(@RequestBody StudentData stt) {
        st.add(stt);
        return "Success";
    }
}