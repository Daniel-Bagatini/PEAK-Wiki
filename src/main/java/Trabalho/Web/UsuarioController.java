package Trabalho.Web;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.Locale;
import java.util.Optional;
import java.util.regex.Pattern;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpSession;

/** Controlador responsável pelas rotas de login e cadastro de usuários. */
@Controller
public class UsuarioController {

	private static final Pattern EMAIL_SIMPLES = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");
	private static final String DESTINO_NOVA_POSTAGEM = "/comunidade/nova-postagem";

	private final UsuarioRepository usuarios;

	public UsuarioController(UsuarioRepository usuarios) {
		this.usuarios = usuarios;
	}

	@GetMapping("/login")
	public String login(@RequestParam(defaultValue = "/") String redirectTo, Model model) {
		model.addAttribute("redirectTo", destinoSeguro(redirectTo));
		return "login";
	}

	@PostMapping("/login")
	public String autenticar(
			@RequestParam(defaultValue = "") String email,
			@RequestParam(defaultValue = "") String password,
			@RequestParam(defaultValue = "/") String redirectTo,
			HttpSession session,
			Model model) {
		String destino = destinoSeguro(redirectTo);
		String emailLimpo = email.strip().toLowerCase(Locale.ROOT);
		Optional<Usuario> encontrado = emailLimpo.isEmpty()
				? Optional.empty()
				: usuarios.findByEmailIgnoreCase(emailLimpo);

		if (encontrado.isEmpty() || password.isEmpty() || !encontrado.get().getSenha().equals(hashSenha(password))) {
			model.addAttribute("erro", "E-mail ou senha inválidos.");
			model.addAttribute("email", emailLimpo);
			model.addAttribute("redirectTo", destino);
			return "login";
		}

		Usuario usuario = encontrado.get();
		session.setAttribute("usuarioLogadoId", usuario.getId());
		session.setAttribute("usuarioLogadoNome", usuario.getNome());
		return "redirect:" + destino;
	}

	@GetMapping({ "/cadastro", "/cadastrar" })
	public String cadastro() {
		return "cadastro";
	}

	@PostMapping("/cadastro")
	public String cadastrar(
			@RequestParam(defaultValue = "") String username,
			@RequestParam(defaultValue = "") String email,
			@RequestParam(defaultValue = "") String password,
			@RequestParam(defaultValue = "") String passwordConfirm,
			@RequestParam(defaultValue = "false") boolean terms,
			Model model,
			RedirectAttributes redirect) {
		String nomeLimpo = username.strip();
		String emailLimpo = email.strip().toLowerCase(Locale.ROOT);

		String erro = validarCadastro(nomeLimpo, emailLimpo, password, passwordConfirm, terms);
		if (erro != null) {
			model.addAttribute("erro", erro);
			model.addAttribute("username", nomeLimpo);
			model.addAttribute("email", emailLimpo);
			return "cadastro";
		}

		usuarios.save(new Usuario(nomeLimpo, emailLimpo, hashSenha(password)));
		redirect.addFlashAttribute("cadastroSucesso", "Conta criada com sucesso! Faça login para continuar.");
		return "redirect:/login";
	}

	private String validarCadastro(String nome, String email, String senha, String confirmacao, boolean termos) {
		if (nome.isEmpty() || email.isEmpty() || senha.isEmpty()) {
			return "Preencha nome de usuário, e-mail e senha para continuar.";
		}
		if (nome.length() < Usuario.NOME_MIN || nome.length() > Usuario.NOME_MAX) {
			return "O nome de usuário precisa ter entre " + Usuario.NOME_MIN + " e " + Usuario.NOME_MAX + " caracteres.";
		}
		if (email.length() > Usuario.EMAIL_MAX || !EMAIL_SIMPLES.matcher(email).matches()) {
			return "Digite um e-mail válido, como seu@email.com.";
		}
		if (senha.length() < Usuario.SENHA_MIN) {
			return "A senha precisa ter pelo menos " + Usuario.SENHA_MIN + " caracteres.";
		}
		if (!senha.equals(confirmacao)) {
			return "As senhas não são iguais. Digite a mesma senha nos dois campos.";
		}
		if (!termos) {
			return "Aceite os termos de uso para criar sua conta.";
		}
		if (usuarios.existsByEmailIgnoreCase(email)) {
			return "Já existe uma conta cadastrada com este e-mail.";
		}
		return null;
	}

	private static String destinoSeguro(String destino) {
		return DESTINO_NOVA_POSTAGEM.equals(destino) ? DESTINO_NOVA_POSTAGEM : "/";
	}

	private static String hashSenha(String senha) {
		try {
			MessageDigest digest = MessageDigest.getInstance("SHA-256");
			byte[] hash = digest.digest(senha.getBytes(StandardCharsets.UTF_8));
			return HexFormat.of().formatHex(hash);
		} catch (NoSuchAlgorithmException e) {
			throw new IllegalStateException("Algoritmo SHA-256 indisponível.", e);
		}
	}
}
