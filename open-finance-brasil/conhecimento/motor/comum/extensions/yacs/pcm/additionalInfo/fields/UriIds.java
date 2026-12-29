package net.openid.conformance.extensions.yacs.pcm.additionalInfo.fields;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.Optional;
import java.util.regex.Pattern;

/** URI path scanners shared by the additionalInfo domain field classes. */
final class UriIds {

	private static final Logger LOG = LoggerFactory.getLogger(UriIds.class);
	private static final Pattern URN_PATTERN = Pattern.compile(
		"^urn:[A-Za-z0-9][A-Za-z0-9\\-]{0,31}:[A-Za-z0-9()+,\\-.:=@;$_!*'%/?#]+$"
	);

	private UriIds() {
	}

	static Optional<String> urnSegment(String requestUri) {
		try {
			String[] segments = new URI(requestUri).getPath().split("/");
			for (String seg : segments) {
				if (URN_PATTERN.matcher(seg).matches()) {
					return Optional.of(seg);
				}
			}
		} catch (URISyntaxException e) {
			LOG.error("UriIds: invalid URI {}", requestUri);
		}
		return Optional.empty();
	}

	static Optional<String> lastPathSegment(String requestUri) {
		try {
			String[] segments = new URI(requestUri).getPath().split("/");
			for (int i = segments.length - 1; i >= 0; i--) {
				if (!segments[i].isEmpty()) {
					return Optional.of(segments[i]);
				}
			}
		} catch (URISyntaxException e) {
			LOG.error("UriIds: invalid URI {}", requestUri);
		}
		return Optional.empty();
	}

	static Optional<String> segmentAfterRecurringPayments(String requestUri) {
		try {
			String[] segments = new URI(requestUri).getPath().split("/");
			for (int i = 0; i < segments.length; i++) {
				if (i > 0 && segments[i - 1].equals("recurring-payments")) {
					return Optional.of(segments[i]);
				}
			}
		} catch (URISyntaxException e) {
			LOG.error("UriIds: invalid URI {}", requestUri);
		}
		return Optional.empty();
	}

	static Optional<String> queryParam(String requestUri, String name) {
		try {
			String query = new URI(requestUri).getQuery();
			if (query == null) {
				return Optional.empty();
			}
			for (String pair : query.split("&")) {
				String[] parts = pair.split("=", 2);
				if (parts.length == 2 && parts[0].equals(name) && !parts[1].isEmpty()) {
					return Optional.of(parts[1]);
				}
			}
		} catch (URISyntaxException e) {
			LOG.error("UriIds: invalid URI {}", requestUri);
		}
		return Optional.empty();
	}
}
