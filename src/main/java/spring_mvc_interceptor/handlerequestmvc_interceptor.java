package spring_mvc_interceptor;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class handlerequestmvc_interceptor {
    
    @RequestMapping("/handle")
    public String handlerequest() {
        System.out.print("hellow");
        return "welcome";
    }

    @RequestMapping("/handler")
    public String welcome(@RequestParam("str") String name, Model m) {

        System.out.print(name);

        // Add attribute to model so JSP can show it
        m.addAttribute("strr", name);

        return "home";
    }
}
