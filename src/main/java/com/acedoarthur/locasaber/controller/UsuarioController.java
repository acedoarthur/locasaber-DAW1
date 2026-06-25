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

import com.acedoarthur.locasaber.model.Usuario;
import com.acedoarthur.locasaber.service.UsuarioService;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

	private final UsuarioService usuarioService;

	public UsuarioController(UsuarioService usuarioService) {
		this.usuarioService = usuarioService;
	}

	@GetMapping
	public String listar(Model model) {
		model.addAttribute("usuarios", usuarioService.listarTodos());
		return "usuarios/listar";
	}

	@GetMapping("/novo")
	public String novo(Model model) {
		model.addAttribute("usuario", new Usuario());
		return "usuarios/formulario";
	}

	@PostMapping
	public String salvar(@ModelAttribute Usuario usuario, RedirectAttributes ra) {
		usuarioService.salvar(usuario);
		ra.addFlashAttribute("mensagem", "Usuário salvo com sucesso!");
		return "redirect:/usuarios";
	}

	@GetMapping("/{codigo}/editar")
	public String editar(@PathVariable Long codigo, Model model) {
		model.addAttribute("usuario", usuarioService.buscarPorCodigo(codigo));
		return "usuarios/formulario";
	}

	@PutMapping("/{codigo}")
	public String atualizar(@PathVariable Long codigo, @ModelAttribute Usuario usuario, RedirectAttributes ra) {
		usuario.setCodigo(codigo);
		usuarioService.salvar(usuario);
		ra.addFlashAttribute("mensagem", "Usuário atualizado com sucesso!");
		return "redirect:/usuarios";
	}

	@PutMapping("/{codigo}/ativo")
	public String alternarAtivo(@PathVariable Long codigo, RedirectAttributes ra) {
		usuarioService.alternarAtivo(codigo);
		ra.addFlashAttribute("mensagem", "Status do usuário alterado!");
		return "redirect:/usuarios";
	}
}
