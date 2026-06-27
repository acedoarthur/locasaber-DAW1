package com.acedoarthur.locasaber.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.acedoarthur.locasaber.model.Usuario;
import com.acedoarthur.locasaber.repository.UsuarioRepository;

@Service
@Transactional
public class UsuarioService {

	private final UsuarioRepository usuarioRepository;

	public UsuarioService(UsuarioRepository usuarioRepository) {
		this.usuarioRepository = usuarioRepository;
	}

	@Transactional(readOnly = true)
	public List<Usuario> listarTodos() {
		return usuarioRepository.findAll();
	}

	@Transactional(readOnly = true)
	public List<Usuario> listarAtivos() {
		return usuarioRepository.findByAtivoTrue();
	}

	@Transactional(readOnly = true)
	public Usuario buscarPorCodigo(Long codigo) {
		return usuarioRepository.findById(codigo)
				.orElseThrow(() -> new RuntimeException("Usuário não encontrado: " + codigo));
	}

	public Usuario salvar(Usuario usuario) {
		return usuarioRepository.save(usuario);
	}

	public void alternarAtivo(Long codigo) {
		Usuario usuario = buscarPorCodigo(codigo);
		usuario.setAtivo(!usuario.isAtivo());
	}
}
