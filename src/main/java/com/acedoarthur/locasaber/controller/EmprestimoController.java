package com.acedoarthur.locasaber.controller;

import java.time.LocalDate;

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

import com.acedoarthur.locasaber.model.Emprestimo;
import com.acedoarthur.locasaber.service.EmprestimoService;
import com.acedoarthur.locasaber.service.ExemplarService;
import com.acedoarthur.locasaber.service.UsuarioService;

@Controller
@RequestMapping("/emprestimos")
public class EmprestimoController {

	private final EmprestimoService emprestimoService;
	private final UsuarioService usuarioService;
	private final ExemplarService exemplarService;

	public EmprestimoController(EmprestimoService emprestimoService,
			UsuarioService usuarioService, ExemplarService exemplarService) {
		this.emprestimoService = emprestimoService;
		this.usuarioService = usuarioService;
		this.exemplarService = exemplarService;
	}

	@GetMapping
	public String listar(Model model) {
		model.addAttribute("emprestimos", emprestimoService.listarTodos());
		return "emprestimos/listar";
	}

	@GetMapping("/novo")
	public String novo(Model model) {
		Emprestimo emprestimo = new Emprestimo();
		emprestimo.setDataEmprestimo(LocalDate.now());
		model.addAttribute("emprestimo", emprestimo);
		model.addAttribute("usuarios", usuarioService.listarAtivos());
		model.addAttribute("exemplares", exemplarService.listarDisponiveis());
		return "emprestimos/formulario";
	}

	@PostMapping
	public String salvar(@ModelAttribute Emprestimo emprestimo,
			@RequestParam Long usuarioCodigo,
			@RequestParam Long exemplarCodigo,
			RedirectAttributes ra) {
		emprestimo.setUsuario(usuarioService.buscarPorCodigo(usuarioCodigo));
		emprestimo.setExemplar(exemplarService.buscarPorCodigo(exemplarCodigo));
		emprestimoService.salvar(emprestimo);
		ra.addFlashAttribute("mensagem", "Empréstimo registrado com sucesso!");
		return "redirect:/emprestimos";
	}

	@PutMapping("/{codigo}/finalizar")
	public String finalizar(@PathVariable Long codigo, RedirectAttributes ra) {
		emprestimoService.finalizar(codigo);
		ra.addFlashAttribute("mensagem", "Devolução registrada com sucesso!");
		return "redirect:/emprestimos";
	}
}
