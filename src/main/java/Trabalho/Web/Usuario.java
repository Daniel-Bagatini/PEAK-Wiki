package Trabalho.Web;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** Usuário cadastrado no sistema, salvo no banco de dados via JPA. */
@Entity
@Table(name = "usuarios")
public class Usuario {

	public static final int NOME_MIN = 3;
	public static final int NOME_MAX = 50;
	public static final int EMAIL_MAX = 120;
	public static final int SENHA_MIN = 8;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank
	@Size(min = NOME_MIN, max = NOME_MAX)
	@Column(nullable = false, length = NOME_MAX)
	private String nome;

	@NotBlank
	@Email
	@Size(max = EMAIL_MAX)
	@Column(nullable = false, unique = true, length = EMAIL_MAX)
	private String email;

	@NotBlank
	@Column(nullable = false, length = 120)
	private String senha;

	@Column(nullable = false)
	private Instant criadoEm;

	protected Usuario() {
	}

	public Usuario(String nome, String email, String senha) {
		this.nome = nome;
		this.email = email;
		this.senha = senha;
		this.criadoEm = Instant.now();
	}

	public Long getId() {
		return id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getSenha() {
		return senha;
	}

	public void setSenha(String senha) {
		this.senha = senha;
	}

	public Instant getCriadoEm() {
		return criadoEm;
	}

	public void setCriadoEm(Instant criadoEm) {
		this.criadoEm = criadoEm;
	}
}
