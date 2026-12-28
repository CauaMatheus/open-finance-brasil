package net.openid.conformance.openbanking_brasil.testmodules.support.schedules;

import java.time.LocalDate;

public enum BrazilianHolidays {
	FINADOS_2025(LocalDate.of(2025, 11, 2), "Finados"),
	PROCLAMACAO_REPUBLICA_2025(LocalDate.of(2025, 11, 15), "Proclamação da República"),
	CONSCIENCIA_NEGRA_2025(LocalDate.of(2025, 11, 20), "Consciência Negra"),
	NATAL_2025(LocalDate.of(2025, 12, 25), "Natal"),
	CONFRATERNIZACAO_UNIVERSAL_2026(LocalDate.of(2026, 1, 1), "Confraternização Universal"),
	CARNAVAL_2026(LocalDate.of(2026, 2, 17), "Carnaval"),
	PASSION_CRISTO_2026(LocalDate.of(2026, 4, 3), "Paixão de Cristo"),
	TIRADENTES_2026(LocalDate.of(2026, 4, 21), "Tiradentes"),
	DIA_TRABALHO_2026(LocalDate.of(2026, 5, 1), "Dia do Trabalho"),
	CORPUS_CHRISTI_2026(LocalDate.of(2026, 6, 4), "Corpus Christi"),
	INDEPENDENCIA_BRASIL_2026(LocalDate.of(2026, 9, 7), "Independência do Brasil"),
	NOSSA_SENHORA_APARECIDA_2026(LocalDate.of(2026, 10, 12), "Nossa Senhora Aparecida"),
	FINADOS_2026(LocalDate.of(2026, 11, 2), "Finados"),
	PROCLAMACAO_REPUBLICA_2026(LocalDate.of(2026, 11, 15), "Proclamação da República"),
	CONSCIENCIA_NEGRA_2026(LocalDate.of(2026, 11, 20), "Consciência Negra"),
	NATAL_2026(LocalDate.of(2026, 12, 25), "Natal"),
	CONFRATERNIZACAO_UNIVERSAL_2027(LocalDate.of(2027, 1, 1), "Confraternização Universal"),
	CARNAVAL_2027(LocalDate.of(2027, 2, 9), "Carnaval"),
	PASSION_CRISTO_2027(LocalDate.of(2027, 3, 26), "Paixão de Cristo"),
	TIRADENTES_2027(LocalDate.of(2027, 4, 21), "Tiradentes"),
	DIA_TRABALHO_2027(LocalDate.of(2027, 5, 1), "Dia do Trabalho"),
	CORPUS_CHRISTI_2027(LocalDate.of(2027, 5, 27), "Corpus Christi"),
	INDEPENDENCIA_BRASIL_2027(LocalDate.of(2027, 9, 7), "Independência do Brasil"),
	NOSSA_SENHORA_APARECIDA_2027(LocalDate.of(2027, 10, 12), "Nossa Senhora Aparecida"),
	FINADOS_2027(LocalDate.of(2027, 11, 2), "Finados"),
	PROCLAMACAO_REPUBLICA_2027(LocalDate.of(2027, 11, 15), "Proclamação da República"),
	CONSCIENCIA_NEGRA_2027(LocalDate.of(2027, 11, 20), "Consciência Negra"),
	NATAL_2027(LocalDate.of(2027, 12, 25), "Natal");

	private final LocalDate date;
	private final String name;

	BrazilianHolidays(LocalDate date, String name) {
		this.date = date;
		this.name = name;
	}

	public LocalDate getDate() {
		return date;
	}

	public String getName() {
		return name;
	}
}

