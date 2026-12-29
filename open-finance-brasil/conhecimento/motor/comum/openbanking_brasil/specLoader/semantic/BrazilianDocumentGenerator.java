package net.openid.conformance.openbanking_brasil.specLoader.semantic;

// Generates check-digit-valid Brazilian documents for semantic defaults, so a synthesised value is
// accepted by a real institution rather than a placeholder like 11111111111 (repeated digits fail
// the mod-11 check). Deterministic: fixed base + computed check digits.
public final class BrazilianDocumentGenerator {

	// Fixed 9-digit CPF base and 12-digit CNPJ base; check digits are computed below.
	private static final int[] CPF_BASE = {1, 1, 1, 4, 4, 4, 7, 7, 7};
	private static final int[] CNPJ_BASE = {1, 1, 2, 2, 2, 3, 3, 3, 0, 0, 0, 1};

	private BrazilianDocumentGenerator() {}

	// A valid 11-digit CPF (matches ^\d{11}$).
	public static String cpf() {
		int[] d = new int[11];
		System.arraycopy(CPF_BASE, 0, d, 0, 9);
		d[9] = mod11CheckDigit(d, 9, 10);   // weights 10..2 over first 9
		d[10] = mod11CheckDigit(d, 10, 11);  // weights 11..2 over first 10
		return digits(d);
	}

	// A valid 14-digit numeric CNPJ (matches the numeric branch of the cpfCnpj alternation).
	public static String cnpj() {
		int[] d = new int[14];
		System.arraycopy(CNPJ_BASE, 0, d, 0, 12);
		d[12] = cnpjCheckDigit(d, 12);   // weights start at 5 (cycling 9..2)
		d[13] = cnpjCheckDigit(d, 13);   // weights start at 6 (cycling 9..2)
		return digits(d);
	}

	// CPF check digit: sum(d[i] * (startWeight - i)) mod 11; remainder < 2 -> 0, else 11 - remainder.
	private static int mod11CheckDigit(int[] d, int count, int startWeight) {
		int sum = 0;
		for (int i = 0; i < count; i++) {
			sum += d[i] * (startWeight - i);
		}
		int r = sum % 11;
		return r < 2 ? 0 : 11 - r;
	}

	// CNPJ check digit: weights descend from `first` down to 2, wrapping 2 -> 9.
	private static int cnpjCheckDigit(int[] d, int count) {
		int weight = (count == 12) ? 5 : 6;
		int sum = 0;
		for (int i = 0; i < count; i++) {
			sum += d[i] * weight;
			weight = (weight == 2) ? 9 : weight - 1;
		}
		int r = sum % 11;
		return r < 2 ? 0 : 11 - r;
	}

	private static String digits(int... d) {
		StringBuilder sb = new StringBuilder(d.length);
		for (int x : d) {
			sb.append((char) ('0' + x));
		}
		return sb.toString();
	}
}
