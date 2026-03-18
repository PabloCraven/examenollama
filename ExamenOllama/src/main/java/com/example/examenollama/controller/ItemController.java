package com.example.examenollama.controller;

import com.example.examenollama.model.Item;
import com.example.examenollama.service.ItemService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@Controller
public class ItemController {
    private final ItemService service;

    public ItemController( ItemService service) {
        this.service = service;
    }

    @GetMapping("/login")
    public String login() {
        return "vista-login";
    }
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("Item", service.listarTodosLosItems());
        return "vista-home";
    }

    @PostMapping("/Item/guardar")
    public String addLibro(@ModelAttribute Item item) {
        service.guardarItems(item);
        return "redirect:/";
    }
    @GetMapping("/Item/buscar")
    public String buscarPorId(@RequestParam(required = false) String id, Model model) {
        model.addAttribute("Item", service.buscarItemPorId(id));
        return "vista-home";
    }
    @PostMapping("/Item/eliminar/{id}")
    public String eliminarLibro(@PathVariable String id) {
        service.borraritem(id);
        return "redirect:/";
    }
    @GetMapping("/Item/{category}")
    public Optional<Item> findOne(@PathVariable String category){
        return service.findByCategory(category);
    }
    @GetMapping("/Item/detalle/{id}")
    public String verDetalle(@PathVariable String id, Model model) {
        Item item = (Item) service.buscarItemPorId(id);
        model.addAttribute("item", item);
        return "vista-detalle";
    }
    @PostMapping("/Item/editar/{id}")
    public String editarItem(@PathVariable String id, @ModelAttribute Item item) {
        service.actualizarItem(id, item);
        return "redirect:/";
    }
}
