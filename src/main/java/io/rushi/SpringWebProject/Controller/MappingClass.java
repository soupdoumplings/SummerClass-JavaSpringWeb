package io.rushi.SpringWebProject.Controller;

import io.rushi.SpringWebProject.Model.UserTable;
import io.rushi.SpringWebProject.Repository.UserRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@Controller  //Handles Http Requests : Get, Post, etc
public class MappingClass {

    @Autowired
    private UserRepository uRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

@GetMapping("/") //url pattern for mapping
    public String openFirstPage()
    {
        return "firstPage.html";
    }


    @GetMapping("/nextPage")
    public String OpenNextPage()
    {
        return "nextPage.html";
    }

    @GetMapping("/login")
    public String loginPage()
    {
        return "login.html";
    }

    @PostMapping("/login")
    public String loginPost(HttpServletRequest request, Model m)
    {
String username= request.getParameter("username");
String password = request.getParameter("password");
        UserTable user = uRepo.findByUsername(username);

        if (user != null && passwordMatches(password, user)) {
            List<UserTable> totalUsers = uRepo.findAll();
            m.addAttribute("totalUsers", totalUsers);

            HttpSession session = request.getSession();
            session.setAttribute("username",username);

            return "home.html";
        }

            return "login.html";


//When a form data does post request, HttpServletRequest obtains
        //those data as parameters in controller.


    }

    private boolean passwordMatches(String rawPassword, UserTable user) {
        String storedPassword = user.getPassword();

        if (storedPassword != null && storedPassword.startsWith("$2")) {
            return passwordEncoder.matches(rawPassword, storedPassword);
        }

        // Upgrade legacy MD5 passwords after a successful login.
        String legacyHash = DigestUtils.md5DigestAsHex(rawPassword.getBytes());
        if (legacyHash.equals(storedPassword)) {
            user.setPassword(passwordEncoder.encode(rawPassword));
            uRepo.save(user);
            return true;
        }

        return false;
    }
    @GetMapping("/home")
    public String homeGet(Model m)
    {
        m.addAttribute("totalUsers", uRepo.findAll());
        return "home.html";
    }

    @GetMapping("/logout")
    public String logoutGet(HttpServletRequest request){

        HttpSession session = request.getSession();
        session.invalidate();
        //Logouts your session

        return "login";
    }

}
