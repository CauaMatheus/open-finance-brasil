package net.openid.conformance.openbanking_brasil.testmodules.logging.pii;

import java.nio.file.Files;
import java.nio.file.Path;

/**
 * The directory holding the deployment's PII configuration, {@code fintechlabs.yacs.pii.config-dir}:
 * the census skips and the registry seeds. Managed in Terraform and mounted from a ConfigMap.
 */
public final class PiiConfig {

	private final Path dir;

	public PiiConfig(Path dir) {
		if (!Files.isDirectory(dir)) {
			throw new IllegalStateException("PII config directory " + dir.toAbsolutePath() + " does not exist");
		}
		this.dir = dir;
	}

	/** Directory of the seed files, applied in filename order. */
	Path getSeeds() {
		return dir.resolve("pii-registry-seeds");
	}

	/** The census skips file; required. */
	Path getCensusSkips() {
		return dir.resolve("pii-census-skips.json");
	}
}
