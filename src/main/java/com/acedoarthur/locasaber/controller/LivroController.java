package com.acedoarthur.locasaber.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.acedoarthur.locasaber.model.Livro;
import com.acedoarthur.locasaber.model.Status;
import com.acedoarthur.locasaber.service.LivroService;

@Controller
@RequestMapping("/livros")
public class LivroController {

	private final LivroService livroService;

	public LivroController(LivroService livroService) {
		this.livroService = livroService;
	}

	@GetMapping
	public String listar(@RequestParam(required = false) String busca, Model model) {
		model.addAttribute("livros", livroService.buscar(busca));
		model.addAttribute("busca", busca);
		return "livros/listar";
	}

	@GetMapping("/novo")
	public String novo(Model model) {
		model.addAttribute("livro", new Livro());
		model.addAttribute("statusOpcoes", Status.values());
		return "livros/formulario";
	}

	@PostMapping
	public String salvar(@ModelAttribute Livro livro, RedirectAttributes ra) {
		livroService.salvar(livro);
		ra.addFlashAttribute("mensagem", "Livro salvo com sucesso!");
		return "redirect:/livros";
	}

	@GetMapping("/{codigo}/editar")
	public String editar(@PathVariable Long codigo, Model model) {
		model.addAttribute("livro", livroService.buscarPorCodigo(codigo));
		model.addAttribute("statusOpcoes", Status.values());
		return "livros/formulario";
	}

	@PutMapping("/{codigo}")
	public String atualizar(@PathVariable Long codigo, @ModelAttribute Livro livro, RedirectAttributes ra) {
		livro.setCodigo(codigo);
		livroService.salvar(livro);
		ra.addFlashAttribute("mensagem", "Livro atualizado com sucesso!");
		return "redirect:/livros";
	}

	@PutMapping("/{codigo}/status")
	public String alternarStatus(@PathVariable Long codigo, RedirectAttributes ra) {
		livroService.alternarStatus(codigo);
		ra.addFlashAttribute("mensagem", "Status do livro alterado!");
		return "redirect:/livros";
	}
}
