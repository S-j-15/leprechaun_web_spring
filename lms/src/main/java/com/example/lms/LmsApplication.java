package com.example.lms;
import com.example.lms.service.evilFacade;
import models.loan;
import models.user;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import java.sql.SQLException;
import java.util.List;

@SpringBootApplication
@RestController
@RequestMapping("/api")
public class LmsApplication {

    @Autowired
    private evilFacade facade;

    @PostMapping("/auth/signup")
    public boolean signup(@RequestParam String username, @RequestParam String password) throws SQLException {
        return facade.signup(username, password);
    }

    @PostMapping("/auth/login")
    public user login(@RequestParam String username, @RequestParam String password) throws SQLException {
        return facade.login(username, password);
    }

    @PostMapping("/user/applyLoan")
    public void applyLoan(@RequestParam double principle, @RequestParam double rate, @RequestParam int months) throws SQLException {
        facade.applyLoan(principle, rate, months);
    }

    @GetMapping("/user/loans")
    public List<loan> getMyLoans() throws SQLException {
        return facade.getMyLoans();
    }

    @GetMapping("/user/loans/status")
    public List<loan> getMyLoansWithStatus(@RequestParam String status) throws SQLException {
        return facade.getMyLoansWithStatus(status);
    }

    @PostMapping("/user/payLoan")
    public boolean payLoan(@RequestParam String loanId, @RequestParam double amount) throws SQLException {
        loan ln = facade.getUserLoan(loanId);
        return facade.payLoan(ln, amount);
    }

    @PostMapping("/admin/addAdmin")
    public boolean addAdmin(@RequestParam String username, @RequestParam String password) throws SQLException {
        return facade.addNewAdmin(username, password);
    }

    @PostMapping("/admin/makeAdmin")
    public boolean makeAdmin(@RequestParam String userId) throws SQLException {
        user u = new user(userId, "", "");
        return facade.makeAdmin(u);
    }

    @PostMapping("/admin/removeAdmin")
    public boolean removeAdmin(@RequestParam String userId) throws SQLException {
        user u = new user(userId, "", "");
        return facade.removeAdmin(u);
    }

    @PostMapping("/admin/terminateAccount")
    public boolean terminateAccount(@RequestParam String userId) throws SQLException {
        user u = new user(userId, "", "");
        return facade.terminateAccount(u);
    }

    @GetMapping("/admin/users")
    public List<user> getAllUsers() throws SQLException {
        return facade.getAllUsers();
    }

    @GetMapping("/admin/user")
    public user getUser(@RequestParam String username) throws SQLException {
        return facade.login(username, "");
    }

    @GetMapping("/admin/userLoans")
    public List<loan> getLoansOfUser(@RequestParam String userId) throws SQLException {
        user u = new user(userId, "", "");
        return facade.getLoansOfUser(u);
    }

    @GetMapping("/admin/userLoans/status")
    public List<loan> getLoansOfUserWithStatus(@RequestParam String userId, @RequestParam String status) throws SQLException {
        user u = new user(userId, "", "");
        return facade.getLoansOfUserWithStatus(u, status);
    }

    @PostMapping("/admin/approveLoan")
    public boolean approveLoan(@RequestParam String loanId) throws SQLException {
        loan ln = facade.getUserLoan(loanId);
        return facade.approveLoan(ln);
    }

    @PostMapping("/admin/rejectLoan")
    public boolean rejectLoan(@RequestParam String loanId) throws SQLException {
        loan ln = facade.getUserLoan(loanId);
        return facade.rejectLoan(ln);
    }

    public static void main(String[] args) {
        SpringApplication.run(LmsApplication.class, args);
    }
}