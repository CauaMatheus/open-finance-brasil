package net.openid.conformance.openbanking_brasil.specLoader;

import java.util.ArrayList;
import java.util.List;

// Dot-syntax <-> JSON Pointer (RFC 6901) helpers.
//
// Accepted dot-syntax forms:
//   data.payment.type            -> /data/payment/type
//   data.items[0].field          -> /data/items/0/field
//   data.items[*].field          -> /data/items/*/field   (wildcard, applies to every item)
//
// Inputs that already look like a JSON Pointer (start with '/') are validated and returned unchanged.
public final class DotPath {

	public enum SegmentKind { OBJECT_KEY, ARRAY_INDEX, ARRAY_WILDCARD }

	public static final class Segment {
		public final SegmentKind kind;
		public final String key;
		public final int index;

		private Segment(SegmentKind kind, String key, int index) {
			this.kind = kind;
			this.key = key;
			this.index = index;
		}

		public static Segment objectKey(String key) {
			return new Segment(SegmentKind.OBJECT_KEY, key, -1);
		}

		public static Segment arrayIndex(int idx) {
			return new Segment(SegmentKind.ARRAY_INDEX, null, idx);
		}

		public static Segment wildcard() {
			return new Segment(SegmentKind.ARRAY_WILDCARD, null, -1);
		}
	}

	private DotPath() {}

	public static List<Segment> parse(String input) {
		if (input == null) {
			throw new IllegalArgumentException("path is null");
		}
		String trimmed = input.trim();
		if (trimmed.isEmpty()) {
			throw new IllegalArgumentException("path is empty");
		}
		if (trimmed.startsWith("/")) {
			return parsePointer(trimmed);
		}
		return parseDot(trimmed);
	}

	public static String toPointer(String input) {
		StringBuilder sb = new StringBuilder();
		for (Segment s : parse(input)) {
			sb.append('/');
			switch (s.kind) {
				case OBJECT_KEY:
					sb.append(escapePointerSegment(s.key));
					break;
				case ARRAY_INDEX:
					sb.append(s.index);
					break;
				case ARRAY_WILDCARD:
					sb.append('*');
					break;
			}
		}
		return sb.toString();
	}

	public static String toPointer(List<Segment> segments) {
		StringBuilder sb = new StringBuilder();
		for (Segment s : segments) {
			sb.append('/');
			switch (s.kind) {
				case OBJECT_KEY:
					sb.append(escapePointerSegment(s.key));
					break;
				case ARRAY_INDEX:
					sb.append(s.index);
					break;
				case ARRAY_WILDCARD:
					sb.append('*');
					break;
			}
		}
		return sb.toString();
	}

	private static List<Segment> parseDot(String input) {
		List<Segment> out = new ArrayList<>();
		StringBuilder current = new StringBuilder();
		int i = 0;
		while (i < input.length()) {
			char c = input.charAt(i);
			if (c == '.') {
				flushObjectKey(current, out);
				i++;
				continue;
			}
			if (c == '[') {
				flushObjectKey(current, out);
				int close = input.indexOf(']', i);
				if (close < 0) {
					throw new IllegalArgumentException("unclosed '[' in path: " + input);
				}
				String inside = input.substring(i + 1, close).trim();
				if (inside.isEmpty()) {
					throw new IllegalArgumentException("empty '[]' in path: " + input);
				}
				if ("*".equals(inside)) {
					out.add(Segment.wildcard());
				} else {
					int idx;
					try {
						idx = Integer.parseInt(inside);
					} catch (NumberFormatException e) {
						throw new IllegalArgumentException("non-integer array index in path: " + input, e);
					}
					if (idx < 0) {
						throw new IllegalArgumentException("negative array index in path: " + input);
					}
					out.add(Segment.arrayIndex(idx));
				}
				i = close + 1;
				continue;
			}
			current.append(c);
			i++;
		}
		flushObjectKey(current, out);
		if (out.isEmpty()) {
			throw new IllegalArgumentException("path has no segments: " + input);
		}
		return out;
	}

	private static void flushObjectKey(StringBuilder current, List<Segment> out) {
		if (current.length() == 0) {
			return;
		}
		out.add(Segment.objectKey(current.toString()));
		current.setLength(0);
	}

	private static List<Segment> parsePointer(String pointer) {
		List<Segment> out = new ArrayList<>();
		String[] raw = pointer.substring(1).split("/", -1);
		for (String seg : raw) {
			String unescaped = seg.replace("~1", "/").replace("~0", "~");
			if ("*".equals(unescaped)) {
				out.add(Segment.wildcard());
				continue;
			}
			if (!unescaped.isEmpty() && unescaped.chars().allMatch(Character::isDigit)) {
				out.add(Segment.arrayIndex(Integer.parseInt(unescaped)));
				continue;
			}
			out.add(Segment.objectKey(unescaped));
		}
		if (out.isEmpty()) {
			throw new IllegalArgumentException("pointer has no segments: " + pointer);
		}
		return out;
	}

	private static String escapePointerSegment(String key) {
		return key.replace("~", "~0").replace("/", "~1");
	}
}
