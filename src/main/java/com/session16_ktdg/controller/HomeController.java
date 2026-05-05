package com.session16_ktdg.controller;


import com.session16_ktdg.model.TransactionHistory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomeController {
        public String home() {
            return "home";
        }


}
