package br.com.caelum.stella;

import org.junit.Assert;
import org.junit.Test;

import br.com.caelum.stella.validation.CNPJValidator;
import br.com.caelum.stella.validation.CPFValidator;

public class DigitoGeneratorTest {

	private static final int AMOSTRAS = 20000;

	@Test
	public void geraApenasDigitosNaQuantidadePedida() {
		DigitoGenerator generator = new DigitoGenerator();
		for (int i = 0; i < 1000; i++) {
			Assert.assertTrue(generator.generate(12).matches("\\d{12}"));
		}
	}

	@Test
	public void geraTodosOsDigitosDeZeroANoveEmCadaPosicao() {
		DigitoGenerator generator = new DigitoGenerator();
		int posicoes = 12;
		boolean[][] vistos = new boolean[posicoes][10];
		for (int i = 0; i < AMOSTRAS; i++) {
			String digitos = generator.generate(posicoes);
			for (int p = 0; p < posicoes; p++) {
				vistos[p][digitos.charAt(p) - '0'] = true;
			}
		}
		for (int p = 0; p < posicoes; p++) {
			for (int d = 0; d < 10; d++) {
				Assert.assertTrue("digito " + d + " nunca gerado na posicao " + p, vistos[p][d]);
			}
		}
	}

	@Test
	public void cpfAleatorioPodeComecarComZeroEContinuaValido() {
		CPFValidator validator = new CPFValidator(false);
		boolean comecouComZero = false;
		for (int i = 0; i < AMOSTRAS; i++) {
			String cpf = validator.generateRandomValid();
			validator.assertValid(cpf);
			comecouComZero |= cpf.startsWith("0");
		}
		Assert.assertTrue("nenhum CPF gerado comecou com zero", comecouComZero);
	}

	@Test
	public void cnpjAleatorioPodeComecarComZeroEContinuaValido() {
		CNPJValidator validator = new CNPJValidator(false);
		boolean comecouComZero = false;
		for (int i = 0; i < AMOSTRAS; i++) {
			String cnpj = validator.generateRandomValid();
			validator.assertValid(cnpj);
			comecouComZero |= cnpj.startsWith("0");
		}
		Assert.assertTrue("nenhum CNPJ gerado comecou com zero", comecouComZero);
	}
}
