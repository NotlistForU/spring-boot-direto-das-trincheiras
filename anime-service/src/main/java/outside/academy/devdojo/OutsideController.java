package outside.academy.devdojo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class OutsideController {

    @GetMapping("test")
    public String outside() {
        return "outside!";
    }
}
