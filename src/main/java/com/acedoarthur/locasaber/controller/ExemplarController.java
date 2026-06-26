package com.acedoarthur.locasaber.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.acedoarthur.locasaber.model.Exemplar;
import com.acedoarthur.locasaber.model.Livro;
import com.acedoarthur.locasaber.model.StatusExemplar;
import com.acedoarthur.locasaber.service.ExemplarService;
import com.acedoarthur.locasaber.service.LivroService;

@Controller
@RequestMapping("/livros/{codigoLivro}/exemplares")
public class ExemplarController {

	private final LivroService livroService;
	private final ExemplarService exemplarService;

	public ExemplarController(LivroService livroService, ExemplarService exemplarService) {
		this.livroService = livroService;
		this.exemplarService = exemplarService;
	}

	@GetMapping
	public String listar(@PathVariable Long codigoLivro, Model model) {
		Livro livro = livroService.buscarPorCodigo(codigoLivro);
		model.addAttribute("livro", livro);
		model.addAttribute("exemplares", exemplarService.listarPorLivro(livro));
		return "exemplares/listar";
	}

	@GetMapping("/novo")
	public String novo(@PathVariable Long codigoLivro, Model model) {
		Livro livro = livroService.buscarPorCodigo(codigoLivro);
		model.addAttribute("livro", livro);
		model.addAttribute("exemplar", new Exemplar());
		model.addAttribute("statusOpcoes", StatusExemplar.values());
		return "exemplares/formulario";
	}

	@PostMapping
	public String salvar(@PathVariable Long codigoLivro, @ModelAttribute Exemplar exemplar,
			RedirectAttributes ra) {
		exemplar.setLivro(livroService.buscarPorCodigo(codigoLivro));
		exemplarService.salvar(exemplar);
		ra.addFlashAttribute("mensagem", "Exemplar adicionado com sucesso!");
		return "redirect:/livros/" + codigoLivro + "/exemplares";
	}

	@GetMapping("/{codigo}/editar")
	public String editar(@PathVariable Long codigoLivro, @PathVariable Long codigo, Model model) {
		model.addAttribute("livro", livroService.buscarPorCodigo(codigoLivro));
		model.addAttribute("exemplar", exemplarService.buscarPorCodigo(codigo));
		model.addAttribute("statusOpcoes", StatusExemplar.values());
		return "exemplares/formulario";
	}

	@PutMapping("/{codigo}")
	public String atualizar(@PathVariable Long codigoLivro, @PathVariable Long codigo,
			@ModelAttribute Exemplar exemplar, RedirectAttributes ra) {
		exemplar.setCodigo(codigo);
		exemplar.setLivro(livroService.buscarPorCodigo(codigoLivro));
		exemplarService.salvar(exemplar);
		ra.addFlashAttribute("mensagem", "Exemplar atualizado com sucesso!");
		return "redirect:/livros/" + codigoLivro + "/exemplares";
	}

	@PutMapping("/{codigo}/status")
	public String alternarStatus(@PathVariable Long codigoLivro, @PathVariable Long codigo,
			RedirectAttributes ra) {
		exemplarService.alternarStatus(codigo);
		ra.addFlashAttribute("mensagem", "Status do exemplar alterado!");
		return "redirect:/livros/" + codigoLivro + "/exemplares";
	}
}
