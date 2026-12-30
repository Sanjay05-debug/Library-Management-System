
package com.example.librarymanagementsystem.controller;

import com.example.librarymanagementsystem.entity.Member;
import com.example.librarymanagementsystem.service.MemberService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    @GetMapping("/members")
    public String showMembers(Model model) {
        model.addAttribute("members", memberService.getAllMembers());
        model.addAttribute("member", new Member());
        return "members";
    }

    @PostMapping("/members/add")
    public String addMember(@ModelAttribute Member member) {
        memberService.addMember(member);
        return "redirect:/members";
    }

    @GetMapping("/members/edit/{id}")
    public String editMember(@PathVariable Long id, Model model) {
        model.addAttribute("member", memberService.getMemberById(id));
        return "edit-member";
    }

    @PostMapping("/members/update/{id}")
    public String updateMember(@PathVariable Long id,
                               @ModelAttribute Member member) {
        memberService.updateMember(id, member);
        return "redirect:/members";
    }

    @GetMapping("/members/delete/{id}")
    public String deleteMember(@PathVariable Long id) {
        memberService.deleteMember(id);
        return "redirect:/members";
    }
}
