package controller;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;

public class DistroController {

	public DistroController() {
		super();
	}

	private String os() {
		String osName = System.getProperty("os.name");
		return osName;
	}

	public void exibeDistro() {
		String osName = os();

		if (osName.contains("Windows")) {
			System.out.println("O sistema operacional não é linux.");
		} else {
			String proc = "cat /etc/os-release";
			String[] procVet = proc.split(" ");
			try {
				// retornar a cadeia de caracteres que sai no terminal
				Process p = Runtime.getRuntime().exec(procVet);
				InputStream resposta = p.getInputStream();
				InputStreamReader leitor = new InputStreamReader(resposta);
				BufferedReader buffer = new BufferedReader(leitor);
				String linha = buffer.readLine();
				// apresentando apenas a linha do nome e da versão
				while (linha != null) {
					if (linha.contains("NAME") || linha.contains("VERSION")) {
						System.out.println(linha);
					}
					linha = buffer.readLine();
				}
				buffer.close();
				resposta.close();
				leitor.close();
			} catch (Exception e) {
				System.err.println(e.getMessage());
			}
		}
	}

}
