package net.openid.conformance.logging;

@SuppressWarnings("PMD.ImplicitFunctionalInterface")
public interface JsonLeafNodeVisitor {
	void accept(JsonObjectSanitiser.LeafNode leafNode);
}
