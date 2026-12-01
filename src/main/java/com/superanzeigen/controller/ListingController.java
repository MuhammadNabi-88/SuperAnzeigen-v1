package com.superanzeigen.controller;
import com.superanzeigen.model.Listing;
import com.superanzeigen.model.User;
import com.superanzeigen.repository.ListingRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
// import java.io.File; 
import java.nio.file.*;
import java.util.*;

@Controller
public class ListingController {
    private final ListingRepository repo;
    public ListingController(ListingRepository repo){this.repo=repo;}

    @GetMapping("/anzeige/{id}")
    public String detail(@PathVariable Long id, Model model){
        var l = repo.findById(id).orElseThrow();
        model.addAttribute("a", l);
        return "detail";
    }

    @GetMapping("/erstellen")
    public String createForm(Model model, HttpSession session){
        if(session.getAttribute("user")==null) return "redirect:/login";
        model.addAttribute("listing", new Listing());
        return "create";
    }

    @PostMapping("/erstellen")
    public String create(@ModelAttribute Listing listing,
                         @RequestParam("files") MultipartFile[] files,
                         HttpSession session) throws Exception {
        User user = (User) session.getAttribute("user");
        if(user==null) return "redirect:/login";
        listing.setSellerName(user.getName());
        listing.setSellerEmail(user.getEmail());
        listing.setActive(true);

        // Save images to /uploads/
        List<String> urls = new ArrayList<>();
        Path uploadDir = Paths.get("uploads");
        if(!Files.exists(uploadDir)) Files.createDirectories(uploadDir);
        for(MultipartFile f : files){
            if(f.isEmpty() || urls.size()>=10) continue;
            String fn = System.currentTimeMillis()+"-"+f.getOriginalFilename();
            Files.copy(f.getInputStream(), uploadDir.resolve(fn));
            urls.add("/uploads/"+fn);
        }
        if(urls.isEmpty()) urls.add("https://via.placeholder.com/800x600?text=SuperAnzeigen");
        listing.setImageUrls(urls);
        repo.save(listing);
        return "redirect:/meine";
    }

    @GetMapping("/meine")
    public String meine(Model model, HttpSession session){
        User u = (User) session.getAttribute("user");
        if(u==null) return "redirect:/login";
        var mine = repo.findByActiveTrueOrderByFeaturedDescCreatedAtDesc().stream()
            .filter(l -> u.getEmail().equals(l.getSellerEmail())).toList();
        model.addAttribute("listings", mine);
        return "search";
    }

    @PostMapping("/loeschen/{id}")
    public String delete(@PathVariable Long id, HttpSession session){
        User u = (User) session.getAttribute("user");
        if(u!=null){
            var l = repo.findById(id).orElseThrow();
            if(u.getEmail().equals(l.getSellerEmail()) || u.getEmail().equals("admin@superanzeigen.de")){
                repo.deleteById(id);
            }
        }
        return "redirect:/";
    }
}