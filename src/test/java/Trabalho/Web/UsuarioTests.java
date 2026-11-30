package Trabalho.Web;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.flash;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.request;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class UsuarioTests {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private UsuarioRepository usuarios;

	@Test
	void formulariosDeLoginECadastroApontamParaAsRotasReais() throws Exception {
		mockMvc.perform(get("/login"))
				.andExpect(status().isOk())
				.andExpect(view().name("login"))
				.andExpect(content().string(containsString("action=\"/login\"")))
				.andExpect(content().string(not(containsString("action=\"#\""))));

		mockMvc.perform(get("/cadastro"))
				.andExpect(status().isOk())
				.andExpect(view().name("cadastro"))
				.andExpect(content().string(containsString("action=\"/cadastro\"")))
				.andExpect(content().string(not(containsString("action=\"#\""))));
	}

	@Test
	void cadastraUsuarioNoBancoERedirecionaParaLogin() throws Exception {
		mockMvc.perform(post("/cadastro")
				.param("username", "Escalador")
				.param("email", "escalador@peak.com")
				.param("password", "senha1234")
				.param("passwordConfirm", "senha1234")
				.param("terms", "true"))
				.andExpect(status().is3xxRedirection())
				.andExpect(redirectedUrl("/login"))
				.andExpect(flash().attributeExists("cadastroSucesso"));

		assertEquals(1, usuarios.count());
		Usuario salvo = usuarios.findByEmailIgnoreCase("escalador@peak.com").orElseThrow();
		assertEquals("Escalador", salvo.getNome());
		assertNotEquals("senha1234", salvo.getSenha());
	}

	@Test
	void recusaCadastroComEmailDuplicadoOuSenhasDiferentes() throws Exception {
		usuarios.save(new Usuario("Existente", "existente@peak.com", "hash"));

		mockMvc.perform(post("/cadastro")
				.param("username", "Outro")
				.param("email", "existente@peak.com")
				.param("password", "senha1234")
				.param("passwordConfirm", "senha1234")
				.param("terms", "true"))
				.andExpect(status().isOk())
				.andExpect(view().name("cadastro"))
				.andExpect(content().string(containsString("Já existe uma conta cadastrada com este e-mail.")));

		mockMvc.perform(post("/cadastro")
				.param("username", "Novo")
				.param("email", "novo@peak.com")
				.param("password", "senha1234")
				.param("passwordConfirm", "diferente")
				.param("terms", "true"))
				.andExpect(status().isOk())
				.andExpect(view().name("cadastro"))
				.andExpect(content().string(containsString("As senhas não são iguais.")));

		assertEquals(1, usuarios.count());
	}

	@Test
	void autenticaUsuarioValidoERecusaCredenciaisInvalidas() throws Exception {
		mockMvc.perform(post("/cadastro")
				.param("username", "Maria")
				.param("email", "maria@peak.com")
				.param("password", "segredo123")
				.param("passwordConfirm", "segredo123")
				.param("terms", "true"))
				.andExpect(status().is3xxRedirection());

		Usuario maria = usuarios.findByEmailIgnoreCase("maria@peak.com").orElseThrow();

		mockMvc.perform(post("/login")
				.param("email", "maria@peak.com")
				.param("password", "errada"))
				.andExpect(status().isOk())
				.andExpect(view().name("login"))
				.andExpect(content().string(containsString("E-mail ou senha inválidos.")));

		mockMvc.perform(post("/login")
				.param("email", "maria@peak.com")
				.param("password", "segredo123"))
				.andExpect(status().is3xxRedirection())
				.andExpect(redirectedUrl("/"))
				.andExpect(request().sessionAttribute("usuarioLogadoId", maria.getId()))
				.andExpect(request().sessionAttribute("usuarioLogadoNome", "Maria"));

		assertTrue(usuarios.existsByEmailIgnoreCase("MARIA@PEAK.COM"));
	}

	@Test
	void loginRetornaAoFormularioDePostagemSolicitado() throws Exception {
		mockMvc.perform(post("/cadastro")
				.param("username", "Maria")
				.param("email", "maria@peak.com")
				.param("password", "segredo123")
				.param("passwordConfirm", "segredo123")
				.param("terms", "true"))
				.andExpect(status().is3xxRedirection());

		mockMvc.perform(get("/login").param("redirectTo", "/comunidade/nova-postagem"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString(
						"name=\"redirectTo\" value=\"/comunidade/nova-postagem\"")));

		mockMvc.perform(post("/login")
				.param("email", "maria@peak.com")
				.param("password", "segredo123")
				.param("redirectTo", "/comunidade/nova-postagem"))
				.andExpect(status().is3xxRedirection())
				.andExpect(redirectedUrl("/comunidade/nova-postagem"));
	}

	@Test
	void loginNaoRedirecionaParaDestinoExterno() throws Exception {
		mockMvc.perform(post("/cadastro")
				.param("username", "Maria")
				.param("email", "maria@peak.com")
				.param("password", "segredo123")
				.param("passwordConfirm", "segredo123")
				.param("terms", "true"))
				.andExpect(status().is3xxRedirection());

		mockMvc.perform(post("/login")
				.param("email", "maria@peak.com")
				.param("password", "segredo123")
				.param("redirectTo", "//example.com"))
				.andExpect(status().is3xxRedirection())
				.andExpect(redirectedUrl("/"));
	}
}
