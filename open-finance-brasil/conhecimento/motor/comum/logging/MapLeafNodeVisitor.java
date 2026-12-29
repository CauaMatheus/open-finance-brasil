package net.openid.conformance.logging;

@SuppressWarnings("PMD.ImplicitFunctionalInterface")
public interface MapLeafNodeVisitor {

	void accept(MapSanitiser.LeafNode leafNode);

}
