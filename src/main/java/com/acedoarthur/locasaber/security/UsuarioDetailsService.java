package com.acedoarthur.locasaber.security;

import java.util.List;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.acedoarthur.locasaber.model.Usuario;
import com.acedoarthur.locasaber.repository.UsuarioRepository;

@Service
public class UsuarioDetailsService implements UserDetailsService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioDetailsService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String nomeUsuario) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.findByNomeUsuario(nomeUsuario)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado: " + nomeUsuario));

        if (!usuario.isAtivo()) {
            throw new UsernameNotFoundException("Usuário inativo: " + nomeUsuario);
        }

        List<SimpleGrantedAuthority> authorities = usuario.getPapeis().stream()
                .map(p -> new SimpleGrantedAuthority(p.getNome()))
                .toList();

        return User.builder()
                .username(usuario.getNomeUsuario())
                .password(usuario.getSenha())
                .authorities(authorities)
                .build();
    }
}
