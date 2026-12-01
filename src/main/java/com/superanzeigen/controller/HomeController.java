package com.superanzeigen.controller;
import com.superanzeigen.repository.ListingRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
@Controller
public class HomeController {
    private final ListingRepository repo;
    public HomeController(ListingRepository repo){this.repo=repo;}

    @GetMapping("/")
    public String home(Model model){
        model.addAttribute("listings", repo.findByActiveTrueOrderByFeaturedDescCreatedAtDesc());
        model.addAttribute("pageTitle", "SuperAnzeigen - Kostenlos inserieren");
        return "home";
    }

    @GetMapping("/suche")
    public String suche(@RequestParam(required=false) String q,
                        @RequestParam(required=false) String category,
                        @RequestParam(required=false) String ort,
                        @RequestParam(required=false) Double min,
                        @RequestParam(required=false) Double max,
                        Model model){
        var all = repo.findByActiveTrueOrderByFeaturedDescCreatedAtDesc();
        var filtered = all.stream()
            .filter(l -> q == null || q.isBlank() || l.getTitle().toLowerCase().contains(q.toLowerCase()) || (l.getDescription()!=null && l.getDescription().toLowerCase().contains(q.toLowerCase())))
            .filter(l -> category == null || category.equals("Alle") || category.isBlank() || l.getCategory().equals(category))
            .filter(l -> ort == null || ort.isBlank() || (l.getCity()!=null && l.getCity().toLowerCase().contains(ort.toLowerCase())))
            .filter(l -> min == null || l.getPrice() >= min)
            .filter(l -> max == null || l.getPrice() <= max)
            .toList();
        model.addAttribute("listings", filtered);
        model.addAttribute("q", q); model.addAttribute("category", category);
        model.addAttribute("ort", ort); model.addAttribute("min", min); model.addAttribute("max", max);
        return "search";
    }

    @GetMapping("/about")
    public String about(){ return "about"; }
}