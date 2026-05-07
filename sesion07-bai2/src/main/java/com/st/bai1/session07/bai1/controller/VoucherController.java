package com.st.bai1.session07.bai1.controller;

import com.st.bai1.session07.bai1.model.Voucher;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("merchant/vourcher")
public class VoucherController {
    @ModelAttribute
    public Voucher setUpVoucher(){
        return new Voucher();
    }

    @GetMapping("/add")
    public String getVoucherPage(){
        return "voucher/add";
    }
}
