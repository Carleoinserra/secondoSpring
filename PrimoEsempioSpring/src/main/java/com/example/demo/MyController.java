package com.example.demo;

import java.util.ArrayList;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MyController {
	
	ArrayList<Persona> lista = new ArrayList<Persona>();
	
	boolean fatto = false;
	
	@GetMapping("/")
	 public String getHello(Model model){
		
   	    if (fatto == false) {
		
		lista.add(new Persona("Rossi", "operaio", 2000, "https://m.media-amazon.com/images/I/514ejUU7VHL._AC_UL960_FMwebp_QL65_AIweblab1378949,T1_.jpg"));
		lista.add(new Persona("Bianchi", "funzionario", 2000, "https://m.media-amazon.com/images/I/81ZiOramv5L._AC_UL960_FMwebp_QL65_AIweblab1378949,T1_.jpg"));
   	    }
		
		model.addAttribute("lista", lista);
		fatto = true;
		 
		 return "hello";
		 
	 }
	
	@GetMapping("/corsoJava")
	 public String getCorso(Model model){
		
String nome = "Carlo";
		
		model.addAttribute("nome", nome);
		
		 
		 return "corso";
		 
	 }
	
	@PostMapping("/addPersona")
	public String addPersona(Model model, @RequestParam("nome") String nome,
			@RequestParam("mansione") String mansione, @RequestParam("stipendio") String stipendio,
			@RequestParam("url") String url) 
	{
		
		System.out.println(nome);
		System.out.println(mansione);
		double stip = Double.parseDouble(stipendio);
		Persona p1 = new Persona(nome, mansione, stip, url);
		lista.add(p1);
		model.addAttribute("p1", p1);
		
		return "ciao";
	}

}
