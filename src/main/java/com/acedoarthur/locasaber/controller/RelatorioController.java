package com.acedoarthur.locasaber.controller;

import com.acedoarthur.locasaber.service.RelatorioService;
import org.springframework.http.*;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/relatorios")
public class RelatorioController {

	private final RelatorioService relatorioService;

	public RelatorioController(RelatorioService relatorioService) {
		this.relatorioService = relatorioService;
	}

	@GetMapping("/emprestimos-por-usuario")
	public ResponseEntity<byte[]> relatorioEmprestimosPorUsuario(
			@RequestParam(defaultValue = "false") boolean inline
	) {
		try {
			byte[] pdf = relatorioService.gerarRelatorioEmprestimosPorUsuario();

			ContentDisposition contentDisposition = inline
					? ContentDisposition.inline().filename("relatorio_emprestimos.pdf").build()
					: ContentDisposition.attachment().filename("relatorio_emprestimos.pdf").build();

			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_PDF);
			headers.setContentDisposition(contentDisposition);
			headers.setContentLength(pdf.length);

			return new ResponseEntity<>(pdf, headers, HttpStatus.OK);

		} catch (Exception e) {
			StringBuilder msg = new StringBuilder("Erro ao gerar relatório:\n");
			Throwable t = e;
			while (t != null) {
				msg.append("  [").append(t.getClass().getSimpleName()).append("] ")
				   .append(t.getMessage()).append("\n");
				t = t.getCause();
			}
			return ResponseEntity
					.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(msg.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8));
		}
	}
}
