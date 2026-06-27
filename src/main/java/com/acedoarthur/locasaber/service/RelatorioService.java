package com.acedoarthur.locasaber.service;

import com.acedoarthur.locasaber.dto.EmprestimoDTO;
import com.acedoarthur.locasaber.dto.UsuarioRelatorioDTO;
import com.acedoarthur.locasaber.model.Emprestimo;
import com.acedoarthur.locasaber.model.Usuario;
import com.acedoarthur.locasaber.repository.EmprestimoRepository;
import com.acedoarthur.locasaber.repository.UsuarioRepository;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class RelatorioService {

	private final UsuarioRepository usuarioRepository;
	private final EmprestimoRepository emprestimoRepository;

	public RelatorioService(UsuarioRepository usuarioRepository,
			EmprestimoRepository emprestimoRepository) {
		this.usuarioRepository = usuarioRepository;
		this.emprestimoRepository = emprestimoRepository;
	}

	@Transactional(readOnly = true)
	public byte[] gerarRelatorioEmprestimosPorUsuario() throws JRException {

		List<Usuario> usuarios = usuarioRepository.findAll();
		List<Emprestimo> emprestimos = emprestimoRepository.findAllComDetalhes();

		Map<Long, List<EmprestimoDTO>> emprestimosPorUsuario = emprestimos.stream()
				.collect(Collectors.groupingBy(
						e -> e.getUsuario().getCodigo(),
						Collectors.mapping(this::toEmprestimoDTO, Collectors.toList())
				));

		List<UsuarioRelatorioDTO> dadosPrincipais = usuarios.stream()
				.map(u -> new UsuarioRelatorioDTO(
						u.getCodigo(),
						u.getNome(),
						u.getNomeUsuario(),
						u.getEmail(),
						emprestimosPorUsuario.getOrDefault(u.getCodigo(), List.of())
				))
				.sorted((a, b) -> a.getNome().compareToIgnoreCase(b.getNome()))
				.collect(Collectors.toList());

		JasperReport jasperPrincipal = compilarRelatorio("reports/relatorio_usuarios.jrxml");
		JasperReport jasperSub = compilarRelatorio("reports/sub_emprestimos.jrxml");

		Map<String, Object> parametros = new HashMap<>();
		parametros.put("SUB_REPORT", jasperSub);

		JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(dadosPrincipais);

		JasperPrint jasperPrint = JasperFillManager.fillReport(jasperPrincipal, parametros, dataSource);

		return JasperExportManager.exportReportToPdf(jasperPrint);
	}

	private EmprestimoDTO toEmprestimoDTO(Emprestimo e) {
		return new EmprestimoDTO(
				e.getCodigo(),
				e.getDataEmprestimo(),
				e.getDataDevolucao(),
				e.getStatus().getDescricao(),
				e.getExemplar().getCodigo(),
				e.getExemplar().getLivro().getTitulo(),
				e.getExemplar().getLivro().getAutor(),
				e.getExemplar().getLivro().getCategoria()
		);
	}

	private JasperReport compilarRelatorio(String caminho) throws JRException {
		try {
			InputStream is = new ClassPathResource(caminho).getInputStream();
			return JasperCompileManager.compileReport(is);
		} catch (Exception e) {
			throw new JRException("Erro ao compilar relatório: " + caminho, e);
		}
	}
}
