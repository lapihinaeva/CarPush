package org.example.web;

import jakarta.servlet.http.HttpSession;
import org.example.service.QrCodeService;
import org.example.transaction.entity.Transaction;
import org.example.transaction.entity.TransactionCategory;
import org.example.transaction.service.TransactionService;
import org.example.vehicle.entity.Vehicle;
import org.example.vehicle.service.VehicleService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Controller
public class PageController {
    private final org.example.user.service.UserService userService;
    private final QrCodeService qrCodeService;
    private final VehicleService vehicleService;
    private final TransactionService transactionService;

    public PageController(QrCodeService qrCodeService,
                          VehicleService vehicleService,
                          TransactionService transactionService,
                          org.example.user.service.UserService userService) {
        this.qrCodeService = qrCodeService;
        this.vehicleService = vehicleService;
        this.transactionService = transactionService;
        this.userService = userService;
    }

    @GetMapping("/")
    public String rootPage(HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId != null) {
            return "redirect:/home";
        }
        return "login";
    }

    @GetMapping("/home")
    public String home(Model model, HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");

        if (userId == null) {
            return "redirect:/";
        }

        Optional<Vehicle> vehicleOptional = vehicleService.getByUserId(userId);
        model.addAttribute("hasVehicle", vehicleOptional.isPresent());

        if (vehicleOptional.isPresent()) {
            Vehicle vehicle = vehicleOptional.get();
            model.addAttribute("carName", vehicle.getBrand() + " " + vehicle.getModel());
            model.addAttribute("carPlate", vehicle.getPlateNumber() != null ? vehicle.getPlateNumber() : "Без номера");
        } else {
            model.addAttribute("carName", "Машина не добавлена");
            model.addAttribute("carPlate", "Заполните карточку");
        }

        BigDecimal monthTotal = transactionService.getTotalAmount(userId);
        model.addAttribute("monthTotal", monthTotal);
        model.addAttribute("walletBalance", 6200);

        model.addAttribute("labels", transactionService.getChartLabels(userId));
        model.addAttribute("values", transactionService.getChartValues(userId));
        model.addAttribute("recentTransactions", transactionService.getUserTransactions(userId).stream().limit(5).toList());
        model.addAttribute("categories", Arrays.stream(TransactionCategory.values()).toList());
        model.addAttribute("transactionService", transactionService);

        org.example.user.entity.User user = userService.getById(userId);

        String qrText = "https://carpush.local/pay/" + user.getPaymentToken();
        String qrBase64 = qrCodeService.generateBase64QrCode(qrText, 220, 220);

        model.addAttribute("qrCode", qrBase64);
        model.addAttribute("paymentToken", user.getPaymentToken());
        return "index";
    }
    @GetMapping("/partners-map")
    public String partnersMapPage() {
        return "partners-map";
    }
    @GetMapping("/register")
    public String registerPage(HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId != null) {
            return "redirect:/home";
        }
        return "register";
    }

    @GetMapping("/login")
    public String loginPage(HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId != null) {
            return "redirect:/home";
        }
        return "login";
    }

    @GetMapping("/profile")
    public String profilePage() {
        return "profile";
    }

    @GetMapping("/wallet")
    public String walletPage() {
        return "wallet";
    }

    @GetMapping("/orders")
    public String ordersPage() {
        return "orders";
    }

    @GetMapping("/transactions")
    public String transactionsPage(Model model, HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");

        if (userId == null) {
            return "redirect:/";
        }

        List<Transaction> transactions = transactionService.getUserTransactions(userId);
        model.addAttribute("transactions", transactions);
        model.addAttribute("transactionService", transactionService);

        return "transactions";
    }
}