package com.restaurant.ss9_bai3.controller;

@Controller
public class ThemeController {

    @PostMapping("/change-theme")
    public String changeTheme(@RequestParam("theme") String theme,
                              HttpServletResponse response) {

        if (!theme.equals("light") && !theme.equals("dark")) {
            theme = "light";
        }

        Cookie cookie = new Cookie("theme", theme);

        cookie.setMaxAge(30 * 24 * 60 * 60);

        cookie.setPath("/");

        cookie.setHttpOnly(true);

        cookie.setSecure(true);

        response.addCookie(cookie);

        return "redirect:/";
    }

    @GetMapping("/")
    public String home(
            @CookieValue(value = "theme", defaultValue = "light") String theme,
            Model model) {

        // sanitize lần nữa (defense in depth)
        if (!theme.equals("dark")) {
            theme = "light";
        }

        model.addAttribute("theme", theme);

        return "home-page";
    }
}